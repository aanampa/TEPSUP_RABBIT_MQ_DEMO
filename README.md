# TEPSUP RABBIT MQ DEMO
Demostración de uso de RABIIT MQ

## Instalación

```bash
# Clonar el repositorio
git clone https://github.com/aanampa/TEPSUP_RABBIT_MQ_DEMO.git

# Navegar al directorio del repositorio
cd TEPSUP_RABBIT_MQ_DEMO

# Compilar API
mvn clean package -DskipTests

# Iniciar servicios
docker-compose up --build -d

# Verificar servicios
docker-compose ps

```
## Ejemplo de Uso
```
# Registrar estudiantes
curl -X POST http://localhost:8081/api/v1/estudiantes \
  -H "Content-Type: application/json" \
  -d '{
  "nombre": "Juan2",
  "apellido": "Pérez2",
  "dni": "12345671A",
  "email": "antonio.anampaA@gmail.com",
  "telefono": "987654322",
  "fechaNacimiento": "2000-05-15",
  "direccion": "Calle Falsa 123"
}'

```
## Verificar en RABBIT MQ
### Abrir la siguente ruta en el navgador
- Accede a http://localhost:15673
- Inicia sesión con guest/guest
- Ve a la pestaña "Queues"
- Busca estudiante.queue para ver mensajes procesados
