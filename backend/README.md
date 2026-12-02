# Backend Induztek Protocolos (Spring Boot + MySQL)

API REST para la app Android. Estructura: `model` → `repository` → `service` → `controller` (+ `exception`, `dto`).

## Requisitos
- JDK 21
- MySQL en `localhost:3306` (la BD `induztek_db` se crea sola)

## Ejecutar
```bash
cd backend
# usuario/clave de MySQL (por defecto root / vacía)
export DB_USER=root DB_PASSWORD=tu_clave      # Windows PowerShell: $env:DB_USER="root"; $env:DB_PASSWORD="tu_clave"
./mvnw spring-boot:run                         # Windows: mvnw.cmd spring-boot:run
```
Al iniciar se cargan (`data.sql`) los usuarios `admin@induztek.cl / Admin123` y `tecnico@induztek.cl / Tecnico123`
y los 4 tipos de equipo, igual que la base local de la app.

## Dónde corre (misma app, distinta base de datos)

### A) Laragon (tu PC)
1. Abre Laragon → **Start All** (levanta MySQL, normalmente `root` sin clave, puerto 3306).
2. `./mvnw spring-boot:run`. No necesitas configurar nada: crea la BD `induztek_db` sola.
3. Si tu MySQL de Laragon tiene clave: `DB_PASSWORD=tu_clave`. Si usa otro puerto: `DB_PORT=3307`.
4. Para verla, abre HeidiSQL desde Laragon (*Database*).

### B) Railway (recomendado: trae MySQL)
1. Sube el repo a GitHub. En railway.app: **New Project → Deploy from GitHub repo** → elige tu repo.
2. En el servicio: **Settings → Root Directory = `backend`** (así usa el `Dockerfile`).
3. En el mismo proyecto: **New → Database → MySQL**.
4. En el servicio del backend → **Variables**: agrega referencias a las del MySQL:
   `MYSQLHOST`=`${{MySQL.MYSQLHOST}}`, `MYSQLPORT`=`${{MySQL.MYSQLPORT}}`, `MYSQLUSER`=`${{MySQL.MYSQLUSER}}`,
   `MYSQLPASSWORD`=`${{MySQL.MYSQLPASSWORD}}`, `MYSQLDATABASE`=`${{MySQL.MYSQLDATABASE}}`
   (el nombre `MySQL` debe coincidir con el de tu servicio de base de datos).
5. **Settings → Networking → Generate Domain**. Esa URL (`https://xxxx.up.railway.app/`) va en `RetrofitClient.kt`.

### C) Render
Render no ofrece MySQL propio, solo PostgreSQL, y este backend usa MySQL. Opciones: usar la **MySQL de Railway** (o Aiven/otra) desde Render.
1. **New → Web Service** → tu repo → **Root Directory = `backend`**, **Runtime = Docker**.
2. **Environment**: `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD` con los datos **públicos** de esa MySQL (en Railway: pestaña *Connect → Public Network*), y `DB_SSL=true` si el proveedor lo exige.
3. En el plan gratuito el servicio se duerme tras un rato sin uso: la primera petición tarda.

## URL desde la app
- Emulador de Android Studio: `http://10.0.2.2:8080/` (ya configurada en `RetrofitClient.kt`)
- Celular real: la IP de tu PC en la misma WiFi, p. ej. `http://192.168.1.50:8080/`
  (cambia `BASE_URL` en `RetrofitClient.kt` y permite el puerto 8080 en el firewall de Windows)

## Endpoints
| Método | Ruta | Descripción |
|---|---|---|
| POST | `/api/usuarios/login` | `{ "email": "...", "password": "..." }` → 200 o 401 |
| GET/POST | `/api/usuarios` | Listar / crear (la clave se guarda como SHA-256, nunca se devuelve) |
| PUT/DELETE | `/api/usuarios/{id}` | Actualizar / eliminar |
| GET/POST | `/api/tipos-equipo` | Listar / crear |
| PUT/DELETE | `/api/tipos-equipo/{id}` | Actualizar / eliminar |
| GET/POST | `/api/equipos` | Listar / crear (409 si el código existe) |
| GET/PUT/DELETE | `/api/equipos/{codigo}` | Ver / actualizar / eliminar (borra sus pruebas) |
| GET | `/api/equipos/{codigo}/pruebas` | Pruebas de un equipo |
| GET/POST | `/api/pruebas` | Listar / crear (404 si el equipo no existe) |
| GET/PUT/DELETE | `/api/pruebas/{id}` | Ver / actualizar / eliminar |

## Probar sin la app
```bash
curl -X POST http://localhost:8080/api/usuarios/login -H "Content-Type: application/json" \
     -d '{"email":"admin@induztek.cl","password":"Admin123"}'
```

> Proyecto académico: SHA-256 sin sal y sin autenticación por token. En producción usar BCrypt + Spring Security/JWT y HTTPS.
