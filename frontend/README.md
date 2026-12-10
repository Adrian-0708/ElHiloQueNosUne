# 🎄 El hilo que nos une · I Concurso Jersey Navideño

Web del concurso de fotografía de jerséis navideños organizado por **Victoria FP** (Victoria Institute of Technology), con el dulce apoyo de **La Rondeña**.

Cada participante sube una foto de su jersey por delante y, si quiere, otra por detrás. Después vota el público y un jurado elige al resto de ganadores. Hay cuatro categorías y cada ganador se lleva un lote de polvorones de La Rondeña. El día de la entrega, además, se sortea un quinto lote entre los asistentes que lleven jersey navideño.

> **Estado:** el **frontend** está terminado, adaptado a móvil y conectado con la API del **backend en Spring Boot**, que está en la carpeta [`backend/`](../backend) (ver [Integración con Spring Boot](#integración-con-spring-boot)).

---

## Índice

- [Cómo funciona el concurso](#cómo-funciona-el-concurso)
- [Páginas](#páginas)
- [Diseño](#diseño)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Probar el diseño sin servidor](#probar-el-diseño-sin-servidor)
- [Integración con Spring Boot](#integración-con-spring-boot)
- [Personalización](#personalización)
- [Pendiente](#pendiente)

---

## Cómo funciona el concurso

Todas las fechas son de diciembre de 2026, en horario peninsular español.

| Fase | Fecha | Qué pasa |
|------|-------|----------|
| **Inscripción** | Del 6 al 10 de diciembre (12:00 h) | Se suben las fotos del jersey. |
| **Votación popular** | Del 10 (12:00 h) al 13 de diciembre (12:00 h) | El público vota: un voto por persona. |
| **Jurado** | Del 13 al 14 de diciembre (12:00 h) | El jurado elige a los otros tres ganadores. |
| **Aviso** | 14 de diciembre, desde las 12:00 h | Se avisa en privado a las cuatro personas seleccionadas. |
| **Entrega** | Miércoles 16 de diciembre, 11:30 h | Entrega de premios, anuncio de las categorías y sorteo presencial en Victoria FP. |

**Categorías:** El más navideño, El más creativo u original y El más extravagante (jurado), y El favorito del público (votación). Primero se decide el favorito del público y después el jurado elige a los otros tres entre las candidaturas restantes: cada participante solo puede ganar una categoría.

**Requisitos para participar:**

- **Solo mayores de 18 años.** Al crear la cuenta hay que marcar «Soy mayor de 18 años». Marcarla equivale a declarar que se tienen y la organización lo da por cierto; si se descubre que un menor la ha marcado, se le retira la participación. Además, la organización puede retirar cualquier foto en la que, a su juicio, aparezca un menor.
- **Seguir las dos cuentas de Victoria FP:** [Instagram @victoriainstitutefp](https://www.instagram.com/victoriainstitutefp/) y [TikTok @victoria_fp_institute](https://www.tiktok.com/@victoria_fp_institute). La organización lo comprueba y, si no se siguen ambas, la candidatura queda descalificada.
- Para **presentar un jersey** o **votar** hay que tener cuenta. El resto de la web se puede ver sin sesión.

**Sorteo presencial:** durante la entrega se sortea un quinto lote de polvorones, igual al de los ganadores. Puede participar gratis cualquier asistente que lleve puesto un jersey navideño; la inscripción se hace en el propio acto con una papeleta numerada, y la persona premiada debe estar presente.

Las bases completas están en `templates/bases.html` y en `static/docs/bases-concurso.pdf`.

---

## Páginas

| Plantilla | Ruta | Descripción |
|-----------|------|-------------|
| `index.html` | `/` | Portada: «¿Tienes el jersey más navideño?», botones Participar y Votar, cuenta atrás, flyer del concurso (al pulsarlo se descarga), cómo funciona, categorías y patrocinio. |
| `participar.html` | `/participar.html` | Normas, requisitos y formulario de candidatura: foto delantera y trasera (opcional), aceptación de las bases y confirmación de la foto. |
| `votar.html` | `/votar.html` | Galería **anónima** de jerséis (solo se ve el nº de cada jersey) y botón de votar. |
| `premios.html` | `/premios.html` | El premio, las cuatro categorías, cómo se eligen, la recogida presencial y el sorteo. |
| `fechas.html` | `/fechas.html` | Cuenta atrás y línea de tiempo con las fases del concurso. |
| `bases.html` | `/bases.html` | Bases legales completas, con índice y descarga en PDF. |
| `privacidad.html` | `/privacidad.html` | Política de privacidad, con descarga en PDF. |
| `verificacion.html` | `/verificacion.html?resultado=…` | Adonde redirige el backend tras abrir el enlace del correo (`ok`, `caducado` o `invalido`): «¡Cuenta verificada!» o, si el enlace no vale, un campo para pedir otro correo. |
| `recuperar.html` | `/recuperar.html` | «¿Has olvidado la contraseña?»: pide el correo y muestra «Revisa tu correo». |
| `restablecer-password.html` | `/restablecer-password.html?token=…` | Enlace del correo de recuperación (1 hora, un solo uso): contraseña nueva y «¡Contraseña cambiada!», o «Este enlace no vale» con el botón para pedir otro. |
| `cuenta.html` | `/cuenta.html` | Mi cuenta: cambiar la contraseña y borrar la cuenta (con sesión). |
| `admin.html` | `/admin.html` | Panel de administración: fechas del concurso, jerséis (buscador y retirar con motivo) y ganadores. Sin página de acceso propia: se entra con «Entrar» y la cuenta de admin va directa al panel. La cuenta de admin no participa (ni sube jersey, ni vota, ni se puede borrar). |

Todas las páginas públicas comparten la cabecera con el menú y el botón **Entrar**, la ventana de iniciar sesión / crear cuenta, el menú de usuario, las guirnaldas de los márgenes y el pie con el contacto de Victoria FP, sus redes y el patrocinador. Las dos páginas de administración tienen su propia cabecera.

---

## Diseño

- **Colores:** fondo `#FFF6E5`, verde `#004724` y rojo `#990000` (variables en `:root` de `static/css/styles.css`).
- **Tipografía:** [Lilita One](https://fonts.google.com/specimen/Lilita+One) en títulos y números (la más parecida a la del logo) y [Montserrat](https://fonts.google.com/specimen/Montserrat) en el texto (la del subtítulo del logo). Ambas de Google Fonts.
- **Motivo:** el *hilo*. Tarjetas con borde cosido, un hilo rojo que se dibuja al hacer scroll y guirnaldas de abeto que caen por los márgenes al cargar la página.
- **Adaptada a móvil:**
  - En la portada, el flyer aparece justo antes de los botones Participar y Votar.
  - En la banda del patrocinador, la foto de la caja del premio va encima del logo de La Rondeña.
  - El hilo separador mantiene sus proporciones en pantallas estrechas (sin aplastar el lazo) y engorda el trazo para que se vea igual de grueso.
  - En las bases (hasta 640 px), el calendario pasa a ser una línea de tiempo con un hilo rojo cosido, las fases numeradas y la fecha en una etiqueta; la tabla de categorías se convierte en tarjetas con borde cosido.
- **Sin frameworks:** HTML con Thymeleaf, CSS propio y JavaScript puro, sin dependencias.
- **Accesibilidad:** se respeta `prefers-reduced-motion`, ventanas con `<dialog>`, pestañas y menús con atributos ARIA, y cierre con `Esc`.

---

## Estructura del proyecto

```
frontend/
├── static/
│   ├── css/
│   │   └── styles.css                  # Todos los estilos (incluida la versión móvil)
│   ├── js/
│   │   └── main.js                     # Interacciones de la interfaz
│   ├── docs/
│   │   └── bases-concurso.pdf          # Bases legales en PDF
│   └── img/
│       ├── logo.png                    # Logo del concurso a color (cabecera, ventana de entrar)
│       ├── logo-icono.png              # Solo el icono (cabeceras de página, galería vacía)
│       ├── logo-blanco.png             # Versión blanca, para fondos oscuros (aún sin uso)
│       ├── logo-negro.png              # Versión negra (aún sin uso)
│       ├── favicon.png
│       ├── logo-victoria.png           # Logo de Victoria FP (pie)
│       ├── guirnalda.svg               # Guirnalda de los márgenes
│       ├── flyer.jpg                   # Flyer del concurso (portada, se descarga al pulsarlo)
│       ├── logo-horizontal.png         # Logo anterior (sin uso)
│       ├── logo-vertical.png           # Logo anterior (sin uso)
│       ├── arbol.png                   # Árbol del logo anterior (sin uso)
│       └── patrocinadores/
│           ├── la-rondena.png
│           └── surtido-la-rondena.jpg  # Caja del premio
├── templates/
│   ├── index.html
│   ├── participar.html
│   ├── votar.html
│   ├── premios.html
│   ├── fechas.html
│   ├── bases.html
│   ├── privacidad.html
│   ├── verificacion.html
│   ├── recuperar.html
│   ├── restablecer-password.html
│   ├── cuenta.html
│   └── admin.html
└── README.md
```

Al publicar la web, los HTML de `templates/` van en la raíz y `static/` en `/static/` (ver [Integración con Spring Boot](#integración-con-spring-boot)).

---

## Probar el diseño sin servidor

No hace falta Spring para ver el diseño: basta con **abrir cualquier HTML de `templates/` en el navegador** o usar Live Server.

Sin el backend arrancado se ve el diseño, pero no se puede entrar, presentar un jersey ni votar. Para probarlo todo, abrid con Live Server la carpeta `frontend/`, no la raíz del repositorio (`http://localhost:5500/templates/index.html`) y arrancad el backend con el perfil `dev`: los enlaces de sus correos llevan a `http://localhost:5500/templates`.

Para ver la versión móvil, abrir las herramientas de desarrollo del navegador (`F12`) y activar la vista de dispositivo (`Ctrl + Shift + M`).

> Las rutas a CSS, JS e imágenes usan `th:href` y `th:src`, y también llevan `href` y `src` relativos para que funcionen al abrir los archivos sin servidor.

---

## Integración con Spring Boot

El backend está en la carpeta [`backend/`](../backend) y es una API JSON: **no** usa estas plantillas. Las páginas son HTML estático y `main.js` pide los datos con `fetch`. Los atributos `th:*` son del diseño original con Thymeleaf y hoy no hacen nada.

La documentación completa de la API es la `GUIA.md` del backend y su Swagger (`http://localhost:8080/swagger-ui.html`).

### Dónde va cada cosa

- **Publicado en Render:** front y API en dominios distintos. El `render.yaml` de la raíz crea el sitio y `render-build.sh` prepara `publico/` y escribe en `main.js` la dirección del backend (variable `API_URL`). Pasos en [`backend/GUIA.md`](../backend/GUIA.md), sección 12.
- **Publicado en un servidor propio:** front y API en el mismo dominio. Los HTML de `templates/` van en la raíz (`/index.html`, `/verificacion.html`…), `static/` en `/static/`, y `/api/*` e `/imagenes/*` van al backend y a las fotos.
- **En local:** el front en `http://localhost:5500` (Live Server) y el backend en `http://localhost:8080` con el perfil `dev`.

### Rutas que usa `main.js`

| Método | Ruta | Uso |
|--------|------|-----|
| `GET` | `/api/fase` | Fase actual, fechas y hora del servidor |
| `POST` | `/api/auth/login` | Entrar: devuelve el JWT |
| `POST` | `/api/auth/registro` | Crear cuenta |
| `POST` | `/api/auth/google` | «Continuar con Google» |
| `GET` | `/api/auth/yo` | Comprobar que la sesión sigue valiendo |
| `POST` | `/api/auth/reenviar-verificacion` | Pedir otro correo de activación |
| `POST` | `/api/auth/olvide-password` | Pedir el enlace para cambiar la contraseña |
| `POST` | `/api/auth/restablecer-password` | Poner la contraseña nueva con el `token` del enlace |
| `POST` | `/api/cuenta/cambiar-password` | Cambiar la contraseña (devuelve un JWT nuevo) |
| `POST` | `/api/cuenta/borrar` | Borrar la cuenta |
| `POST` | `/api/jerseys` | Presentar un jersey (`multipart/form-data`) |
| `GET` | `/api/jerseys/mios` | Tu candidatura |
| `GET` | `/api/jerseys` | Galería anónima, desde que empieza la votación |
| `GET` | `/api/votos/pendientes`, `/api/votos/mios` | Si te queda voto, y tu voto |
| `POST` | `/api/votos` | Votar |
| `GET` | `/api/resultados` | Ganadores, cuando se publican |
| `GET` / `PUT` | `/api/admin/configuracion` | Ver y cambiar las fechas |
| `GET` | `/api/admin/jerseys`, `/api/admin/votos`, `/api/admin/sospechosos`, `/api/admin/usuarios`, `/api/admin/resultados`, `/api/ranking` | Datos del panel |
| `POST` | `/api/admin/jerseys/{id}/eliminar` | Retirar un jersey (solo antes de la votación) |
| `PATCH` | `/api/admin/votos/{id}/anular` | Anular un voto (solo durante la votación) |
| `PATCH` | `/api/admin/usuarios/{id}/activo` | Bloquear o desbloquear una cuenta |
| `PUT` / `DELETE` | `/api/jurado/ganadores/{categoria}` | Marcar o quitar un ganador (solo en la decisión del jurado) |

El enlace del correo de activación (`GET /api/auth/verificar?token=…`) lo abre el navegador: el backend activa la cuenta y redirige a `verificacion.html?resultado=…`. Cerrar sesión no llama al backend: `main.js` borra el JWT.

### Campos que se envían

- **Login:** `email`, `password`
- **Registro:** `nombre`, `email`, `password` (de 8 a 32 caracteres), `mayorDe18`, `aceptaPrivacidad`, `aceptaConsentimiento`, `captchaToken`. El backend rechaza el alta si falta alguna de las tres casillas
- **Candidatura:** `foto` (delante, obligatoria) y `fotoTrasera` (detrás, opcional), JPG o PNG de hasta 10 MB. Los datos del participante salen de su cuenta
- **Voto:** `{ "votos": [{ "jerseyId": 12, "puntos": 1 }] }`
- **Contraseña nueva:** `token`, `password`
- **Retirar un jersey:** `motivo`
- **Ganador:** `jerseyId`. Las categorías son `NAVIDENO`, `ORIGINAL`, `EXTRAVAGANTE` y `POPULAR` (esta, solo si hay empate)

Los errores llegan siempre como `{ codigo, mensaje, campos }`, y `mensaje` se puede enseñar tal cual.

### Detalles de la integración

- Las peticiones con sesión llevan `Authorization: Bearer <token>`. `<body data-logged="...">` lo pone `main.js` según haya sesión o no.
- Sin sesión, al tocar una foto del formulario de candidatura, soltar una foto o pulsar «Votar», se abre la ventana de iniciar sesión / crear cuenta (`data-requires-auth="mensaje"`).
- El enlace «¿Has olvidado la contraseña?» de la ventana de entrar lleva a `recuperar.html`.
- `admin.html` no tiene acceso propio: sin sesión vuelve a la portada con la ventana de entrar abierta (`index.html?entrar`). Lo que protege los datos es el backend, que exige el rol `ADMIN`.
- Las fechas salen de `GET /api/fase` (las pone el admin). Las de `calendario` en `main.js` solo se usan si la API no contesta.
- **CAPTCHA:** `TURNSTILE_SITEKEY` en `main.js`. Con Live Server (puerto 5500) no se pinta, porque el backend lo tiene desactivado en el perfil `dev`.

### Continuar con Google

La ventana de entrar / crear cuenta tiene un botón **«Continuar con Google»**, que sirve para entrar y para crear cuenta. Este botón ya habla con la API del backend (`POST /api/auth/google`, ver la sección 2 de la `GUIA.md` del backend):

1. Google le da al navegador un *ID token* y `main.js` se lo manda al backend.
2. Si la cuenta ya existe, el backend devuelve su JWT. `main.js` lo guarda en `sessionStorage` (`token`, `rol` y `usuario`) y pone el nombre en el menú del usuario.
3. Si la cuenta es nueva, el backend responde `REGISTRO_GOOGLE_INCOMPLETO`. Entonces se ve `#panel-google`: la persona **elige su nombre de usuario** (no se usa el de su cuenta de Google) y marca las casillas (mayor de 18, bases y privacidad, consentimiento). Después se vuelve a mandar el mismo token con el nombre y las casillas. Si el nombre no vale (`NOMBRE_NO_VALIDO`: de 2 a 60 caracteres), el aviso aparece en ese mismo paso.
4. «Cerrar sesión» borra el token.

Para activarlo hay que poner el **ID de cliente** de Google Cloud en `GOOGLE_CLIENT_ID`, al principio de la sección «Continuar con Google» de `main.js`. Es público y tiene que ser el mismo que `GOOGLE_CLIENT_ID` del backend. Cómo crearlo: `GUIA.md` del backend. Mientras esté vacío, el botón no se ve. Con Live Server, abrid la web con `http://localhost:5500` (no `127.0.0.1`), que es el origen autorizado en Google. Así `main.js` llama al backend en `http://localhost:8080`.

---

## Personalización

- **Flyer de la portada:** para cambiarlo, sustituir `static/img/flyer.jpg` por la imagen nueva con el mismo nombre. Está pensado para A4 vertical; si tiene otra proporción, cambiar `aspect-ratio` en `.hero__flyer`. Al pulsarlo se descarga como `flyer-el-hilo-que-nos-une.jpg` (atributo `download` en `index.html`).
- **Fechas:** las cambia el admin en su panel. Las de reserva, por si la API no contesta, están en `calendario` (`main.js`) y en los `data-date` de `fechas.html`. Los textos fijos (bases, votar, participar…) hay que cambiarlos a mano.
- **Añadir un patrocinador:** copiar el bloque `<a class="sponsor">` del pie de cada plantilla, con su web, y guardar el logo en `static/img/patrocinadores/`.
- **Colores y estilos:** en `static/css/styles.css`. Los ajustes para móvil están en los bloques `@media (max-width: …)` de cada sección.
- **Inicio de sesión con Google:** `GOOGLE_CLIENT_ID` en `main.js` (ver [Continuar con Google](#continuar-con-google)).

---

## Pendiente

- [ ] Rehacer `static/docs/bases-concurso.pdf`: todavía pide el teléfono, y `bases.html` ya no

---

## Organiza

**Victoria FP** · Victoria Institute of Technology · [victoriafp.com](https://victoriafp.com) · [Instagram](https://www.instagram.com/victoriainstitutefp/) · [TikTok](https://www.tiktok.com/@victoria_fp_institute)

Con el dulce apoyo de **La Rondeña**
