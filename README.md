# 🎄 El hilo que nos une · I Concurso Jersey Navideño

Web del I Concurso Jersey Navideño de **Victoria FP** (Victoria Institute of Technology, Sanlúcar de Barrameda), con el apoyo de **La Rondeña**.

---

## El proyecto

«El hilo que nos une» es un concurso de fotografía de jerséis navideños abierto al alumnado de Victoria FP y a cualquier persona de fuera del centro, siempre que sea mayor de edad. Cada participante sube una foto de su jersey por delante y, si quiere, otra por detrás. Después vota el público y un jurado elige al resto de ganadores.

Hay cuatro categorías:

- **El más navideño**, **El más creativo u original** y **El más extravagante**, que elige el jurado.
- **El favorito del público**, que sale de la votación.

Primero se decide el favorito del público y después el jurado elige a los otros tres entre el resto de candidaturas, así que nadie puede ganar dos categorías. Cada ganador se lleva un lote de polvorones de La Rondeña. El día de la entrega se sortea un quinto lote entre los asistentes que lleven un jersey navideño.

### Calendario

Diciembre de 2026, en horario peninsular español:

| Fase | Fecha |
| --- | --- |
| Inscripción | Del 6 al 10 de diciembre a las 12:00 |
| Votación popular | Del 10 al 13 de diciembre a las 12:00 |
| Decisión del jurado | Del 13 al 14 de diciembre a las 12:00 |
| Aviso a las personas seleccionadas | 14 de diciembre, desde las 12:00 |
| Entrega de premios y sorteo | Miércoles 16 de diciembre, 11:30, en Victoria FP |

### Qué se puede hacer en la web

- **Sin cuenta:** ver toda la información del concurso, los premios, las fechas y las bases y, desde que empieza la votación, la galería de jerséis.
- **Con cuenta:** presentar un jersey (uno por persona), votar a un favorito (un voto por persona) y gestionar la cuenta. La cuenta se crea con email y contraseña, o con «Continuar con Google».
- **Administración:** fijar las fechas del concurso, retirar jerséis que no cumplan las bases, revisar los votos sospechosos y marcar los ganadores que decide el jurado.

El concurso cambia de fase solo, según las fechas que pone el administrador. Al empezar y cerrarse la votación, y al publicarse los resultados, la web avisa por correo a todas las cuentas verificadas.

### Cómo está hecho

| Parte | Carpeta | Tecnología |
| --- | --- | --- |
| Front | [`frontend/`](frontend) | HTML, CSS y JavaScript, sin frameworks. Adaptado a móvil |
| Back | [`backend/`](backend) | API JSON con Java 21, Spring Boot, Spring Security y JWT |
| Base de datos | [`backend/src/main/resources/db/migration/`](backend/src/main/resources/db/migration) | MySQL 8, con el esquema versionado con Flyway |

El front llama a la API con `fetch`, y todas las reglas del concurso se comprueban en el back. Además:

- Las contraseñas se guardan cifradas con bcrypt y las IP, como hash.
- El registro lleva CAPTCHA (Cloudflare Turnstile) y verificación del correo.
- Entrar, registrarse y recuperar la contraseña tienen un límite de intentos por IP, para frenar los ataques automáticos.
- Las fotos se analizan con OpenCV: se rechazan las que tienen caras o contenido inapropiado, y se les quitan los metadatos (como la ubicación).

---

## Estructura del repositorio

```
├── frontend/        Páginas, estilos, scripts, imágenes y bases legales en PDF
├── backend/         API, migraciones de la base de datos, tests y Dockerfile
├── documentacion/   Manuales de usuario, de administración y de la base de datos
├── render.yaml      Despliegue del back en Render
├── netlify.toml     Despliegue del front en Netlify
└── .github/         Tests automáticos en GitHub
```

---

## Documentación

| Documento | Para quién | Contenido |
| --- | --- | --- |
| [Manual de usuario](documentacion/manual-de-usuario.pdf) | Participantes y votantes | Requisitos, calendario, crear la cuenta, presentar el jersey, votar, premios y preguntas frecuentes |
| [Manual de administración](documentacion/manual-de-administracion.pdf) | Organización | Panel de administración: fechas, jerséis, ganadores, votos sospechosos y cuentas |
| [Manual de la base de datos](documentacion/manual-base-de-datos.pdf) | Equipo técnico | Modelo entidad-relación, diccionario de datos, consultas habituales, seguridad, copias y errores frecuentes |
| [README del front](frontend/README.md) | Equipo técnico | Páginas, diseño, estructura y conexión con la API |
| [Guía del back](backend/GUIA.md) | Equipo técnico | Arquitectura, API, seguridad, tests y despliegue |
| [Probar la API con Swagger](backend/SWAGGER.md) | Equipo técnico | Arrancar el back y probar cada petición |

---

## Arrancarlo en tu ordenador

Necesitas **Java 21 o superior**, **Docker Desktop** y **Visual Studio Code** con la extensión **Live Server**. Sin Docker también se puede, instalando MySQL 8: [GUIA, sección 7](backend/GUIA.md#7-arrancar-el-backend-en-tu-ordenador).

**1. Base de datos y back.** En una terminal de PowerShell, desde la raíz del repositorio:

```powershell
cd backend
docker compose up -d
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"
```

Está listo cuando aparece `Started JerseysBackendApplication`. Compruébalo en <http://localhost:8080/api/fase>.

**2. Front.** Abre en VS Code la carpeta **`frontend/`** (no la raíz del repositorio), pulsa **Go Live** y entra en <http://localhost:5500/templates/index.html>. Usa `localhost`, no `127.0.0.1`: es la dirección autorizada en Google.

**3. Abre el concurso.** Entra en la web con la cuenta de administración de desarrollo (`admin@jerseys.local` / `admin12345`, solo existe en tu ordenador) y pon las 6 fechas en el panel. Hasta entonces no se pueden subir jerséis.

En desarrollo los correos no se envían: el enlace para activar cada cuenta aparece en la consola del back.

---

## Tests

Con Docker Desktop encendido:

```powershell
cd backend
.\mvnw.cmd test
```

GitHub también los ejecuta en cada Pull Request y cada vez que se sube algo a `main` ([tests.yml](.github/workflows/tests.yml)).

---

## Despliegue

- **Back en Render y front en Netlify:** [`render.yaml`](render.yaml) crea la base de datos y el back; [`netlify.toml`](netlify.toml) publica el front. Pasos en la [GUIA, sección 12](backend/GUIA.md#12-despliegue-en-render).
- **Prueba gratis:** [`render-gratis.yaml`](render-gratis.yaml) pone el back en el plan gratuito de Render, con la base de datos gratis en TiDB Cloud (compatible con MySQL). Sin disco ni correo: solo para probar (límites en el propio archivo).
- **En un servidor propio:** [GUIA, sección 11](backend/GUIA.md#11-despliegue-en-el-vps-para-asir).

Las contraseñas y claves **nunca** van en el repositorio: se ponen como variables de entorno ([`.env.example`](backend/.env.example)).

---

## Equipo

Proyecto del alumnado de Victoria FP. Los autores de cada parte están en el [historial de cambios](../../commits/main).

Proyectos originales: [El-hilo-que-nos-une](https://github.com/Adrian-0708/El-hilo-que-nos-une) (front) y [BackEnd-Jerseis-Navidad](https://github.com/AbrahamReyesNunez/BackEnd-Jerseis-Navidad) (back).
