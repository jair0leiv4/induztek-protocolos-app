INSERT IGNORE INTO usuarios (nombre, email, password, rol) VALUES
 ('Administrador', 'admin@induztek.cl', '3b612c75a7b5048a435fb6ec81e52ff92d6d795a8b5a9c17070f6a63c97a53b2', 'ADMIN'),
 ('Técnico de terreno', 'tecnico@induztek.cl', '9aa3c98ffbadb9247e2be2182ed6cabd991ad32053fc1d154d8c542a444e03a7', 'TECNICO');

INSERT IGNORE INTO tipos_equipo (nombre) VALUES
 ('Transformador'), ('Relé de protección'), ('Celda de media tensión'), ('Cable');
