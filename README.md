# 🎄 El hilo que nos une · I Concurso Jersey Navideño

Web del concurso de jerséis navideños de **Victoria FP**, con el apoyo de **La Rondeña**. Cada participante sube la foto de su jersey, el público vota y un jurado elige al resto de ganadores.

Este repositorio reúne el front y el back, con el historial de los dos proyectos originales.

| Carpeta | Qué es | Tecnología | Documentación |
| --- | --- | --- | --- |
| [`frontend/`](frontend) | Las páginas de la web | HTML, CSS y JavaScript, sin frameworks | [README](frontend/README.md) |
| [`backend/`](backend) | API JSON: cuentas, fotos, votos, fases y administración | Java 21, Spring Boot, MySQL 8, Flyway | [GUIA](backend/GUIA.md) · [Probar la API con Swagger](backend/SWAGGER.md) |

---

## Qué hace

- **Cuentas:** registro con verificación por correo, «Continuar con Google» y recuperación de la contraseña. Solo para mayores de 18 años.
- **Jerséis:** uno por persona, con foto de delante y, si se quiere, de detrás. El backend rechaza las fotos en las que se ve una cara o con contenido inapropiado, y les quita los metadatos (como la ubicación).
- **Votación:** galería anónima y un voto por persona.
- **Fases automáticas:** subida, votación, decisión del jurado y resultados, según las fechas que pone el administrador.
- **Administración:** fechas, retirada de jerséis, votos sospechosos y ganadores. El jurado decide en persona y el administrador lo marca en la web.

---

## Arrancarlo en tu ordenador

Necesitas **Java 21 o superior**, **Docker Desktop** y **Visual Studio Code** con la extensión **Live Server**. Sin Docker también se puede, instalando MySQL 8: [GUIA, sección 7](backend/GUIA.md#7-arrancar-el-backend-en-tu-ordenador).

**1. Base de datos y backend.** En una terminal de PowerShell, desde la raíz del repositorio:

```powershell
cd backend
docker compose up -d
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"
```

Está listo cuando aparece `Started JerseysBackendApplication`. Compruébalo en <http://localhost:8080/api/fase>.

**2. Front.** Abre en VS Code la carpeta **`frontend/`** (no la raíz del repositorio), pulsa **Go Live** y entra en <http://localhost:5500/templates/index.html>. Usa `localhost`, no `127.0.0.1`: es la dirección autorizada en Google.

**3. Abre el concurso.** Entra en la web con la cuenta de administración de desarrollo (`admin@jerseys.local` / `admin12345`, solo existe en tu ordenador) y pon las 6 fechas en el panel. Hasta entonces no se pueden subir jerséis.

En desarrollo los correos no se envían: el enlace para activar cada cuenta aparece en la consola del backend.

---

## Tests

Con Docker Desktop encendido:

```powershell
cd backend
.\mvnw.cmd test
```

GitHub también los ejecuta en cada Pull Request y cada vez que se sube algo a `main` ([tests.yml](.github/workflows/tests.yml)).

---

## Publicarlo

[`render.yaml`](render.yaml) crea en **Render** la base de datos, el backend y el front. Cuesta unos 33,50 $ al mes (precios de diciembre de 2026). Los pasos, las variables que pide y las comprobaciones están en la [GUIA, sección 12](backend/GUIA.md#12-despliegue-en-render). Para un servidor propio, la [sección 11](backend/GUIA.md#11-despliegue-en-el-vps-para-asir).

Las contraseñas y claves **nunca** van en el repositorio: se ponen como variables de entorno ([`.env.example`](backend/.env.example)).

---

## Pendiente

- [ ] Desplegarlo en Render: la configuración está probada en Docker, pero todavía no en Render.
- [ ] Traspasar los datos de la web publicada antes de apuntar `elhiloquenosune.es` a Render.
- [ ] Rehacer `frontend/static/docs/bases-concurso.pdf`: todavía pide el teléfono, y la web ya no.
- [ ] Decidir la hora de apertura: el flyer dice el 6 de diciembre a las 10:00 y la web, a las 12:00.

---

## Equipo

Proyecto del alumnado de Victoria FP. Los autores de cada parte están en el [historial de cambios](../../commits/main).

Proyectos originales: [El-hilo-que-nos-une](https://github.com/Adrian-0708/El-hilo-que-nos-une) (front) y [BackEnd-Jerseis-Navidad](https://github.com/AbrahamReyesNunez/BackEnd-Jerseis-Navidad) (back).
