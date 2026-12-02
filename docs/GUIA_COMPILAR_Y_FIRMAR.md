# Compilar y firmar la app (APK / AAB)

## 0. Conceptos
- **Debug**: Android Studio lo firma solo con una clave de pruebas. Sirve para probar, **no** para publicar.
- **Release**: lo firmas **tú** con tu propia clave (*keystore*). Esa firma identifica al autor: las actualizaciones futuras deben ir con la **misma** clave.
- **APK**: se instala directo en un celular. **AAB**: formato que pide Google Play.
- ⚠️ El archivo `.jks` es tu identidad. **Respáldalo** (pendrive/nube privada) y **nunca lo subas a GitHub** (ya quedó en `.gitignore`).

## 1. Crear el keystore (una sola vez)
Desde la terminal (el `keytool` viene con el JDK de Android Studio):
```bash
keytool -genkeypair -v -keystore induztek-release.jks -alias induztek \
        -keyalg RSA -keysize 2048 -validity 10000
```
Te pedirá una clave del keystore, tus datos y la clave del alias. **Anótalas.**
Guarda el archivo **fuera** del repo (por ejemplo `C:\Users\jairo\keys\induztek-release.jks`).

## 2A. Forma gráfica (la más simple)
1. `Build > Generate Signed App Bundle / APK…`
2. Elige **APK** (o *Android App Bundle* para Play Store) → *Next*.
3. *Choose existing…* y selecciona el `.jks`; escribe claves y alias → *Next*.
4. Variante **release** → *Create*.
5. Resultado: `app/release/app-release.apk` (o `.aab` en `app/release/`).

## 2B. Forma por línea de comandos (repetible)
1. Crea `keystore.properties` en la raíz del proyecto (está en `.gitignore`):
```properties
storeFile=C:/Users/jairo/keys/induztek-release.jks
storePassword=TU_CLAVE_KEYSTORE
keyAlias=induztek
keyPassword=TU_CLAVE_ALIAS
```
2. En `app/build.gradle.kts` agrega arriba del bloque `android { }`:
```kotlin
import java.util.Properties

val keystoreProps = Properties().apply {
    val f = rootProject.file("keystore.properties")
    if (f.exists()) f.inputStream().use { load(it) }
}
```
   y dentro de `android { }`:
```kotlin
signingConfigs {
    create("release") {
        if (keystoreProps.isNotEmpty()) {
            storeFile = file(keystoreProps["storeFile"] as String)
            storePassword = keystoreProps["storePassword"] as String
            keyAlias = keystoreProps["keyAlias"] as String
            keyPassword = keystoreProps["keyPassword"] as String
        }
    }
}
buildTypes {
    release {
        signingConfig = signingConfigs.getByName("release")
        // (deja tal cual el bloque optimization que ya tienes)
    }
}
```
3. Compila:
```bash
./gradlew assembleRelease     # APK  → app/build/outputs/apk/release/app-release.apk
./gradlew bundleRelease       # AAB  → app/build/outputs/bundle/release/app-release.aab
```
(En Windows: `gradlew.bat assembleRelease`.)

## 3. Verificar la firma
```bash
# apksigner está en  <Android SDK>/build-tools/<versión>/
apksigner verify --verbose --print-certs app/build/outputs/apk/release/app-release.apk
```
Debe decir `Verifies` y mostrar tu certificado. Con `minSdk = 21` Gradle activa solo la firma v1 (necesaria en Android 5–6) además de v2/v3, no tienes que configurar nada.

## 4. Instalar en un celular
```bash
adb install -r app/build/outputs/apk/release/app-release.apk
```
O pasa el `.apk` al celular y ábrelo (activa *instalar apps desconocidas*).

## 5. Firma manual (solo si tienes un APK sin firmar)
```bash
zipalign -v -p 4 app-release-unsigned.apk app-aligned.apk
apksigner sign --ks induztek-release.jks --out app-release-signed.apk app-aligned.apk
```
Primero `zipalign`, **después** `apksigner` (al revés se invalida la firma).

## 6. Antes de publicar
- Sube `versionCode` (entero, siempre mayor) y `versionName` en `defaultConfig` en cada versión.
- En Play Store, activa **Play App Signing**: Google guarda la clave final y tu `.jks` pasa a ser clave de subida (se puede reponer si la pierdes).
- Si el backend va a internet, cambia `BASE_URL` a `https://…` y quita `usesCleartextTraffic` del manifiesto.
