<div align="center">

<img src="app/src/main/res/drawable/logo.png" width="150" alt="Logotipo de El Rincón Guay & Asociados">

# Fidelidad Multimarca

**App Android de fidelización para la red de locales de El Rincón Guay & Asociados**

![Android](https://img.shields.io/badge/Android-7.0%2B-34A853?style=flat-square&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=flat-square&logo=kotlin&logoColor=white)
![Java](https://img.shields.io/badge/Java_11-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase_Auth-FFCA28?style=flat-square&logo=firebase&logoColor=black)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=flat-square&logo=gradle&logoColor=white)

</div>

## Índice

1. [Presentación](#-presentación)
2. [Aspectos técnicos](#-aspectos-técnicos)
3. [Manual de usuario](#-manual-de-usuario)
4. [Casos de uso](#-casos-de-uso)
5. [Autoría](#-autoría)

## 📱 Presentación

### Sobre la aplicación
**Fidelidad Multimarca** es una solución digital diseñada para unificar la experiencia de recompensas en una red de locales exclusivos (El Rincón Guay, One Love Madrid, Rebel Flame, Sauna Lavapiés, The Private Ring y Sauna Toledo). La app elimina la necesidad de tarjetas de puntos físicas, permitiendo a los clientes gestionar su fidelidad de forma rápida y moderna.

### Usos principales
* Acumulación de puntos con un **código QR personal** que el personal del local escanea en caja.
* Consulta del saldo y del historial de puntos.
* Canjeo de puntos por productos exclusivos, bebidas o experiencias en los locales asociados.
* Contacto con el equipo de atención al cliente.

### Historia de usuario
> *"Como cliente habitual de El Rincón Guay, quiero una forma fácil de acumular puntos cada vez que consumo sin tener que llevar una tarjeta de cartón en la cartera, para poder conseguir mi camiseta exclusiva o una copa gratis simplemente enseñando mi móvil en la barra."*

### Estado del desarrollo

**✅ Disponible**

* Registro, inicio y cierre de sesión con Firebase Authentication. La sesión se recuerda al volver a abrir la app.
* Cambio de contraseña y de correo (con un enlace de confirmación) desde Ajustes.
* Eliminación de la cuenta desde las Preguntas Frecuentes, confirmando el correo y la contraseña.
* Código QR personal, generado al momento.
* Carrusel de ofertas destacadas, normas del programa y catálogo de recompensas de los seis locales.
* Pantallas de puntos y de historial (con datos de ejemplo).
* Preguntas frecuentes y datos de atención al cliente.

**🚧 Pendiente**

* Leer los códigos QR de los tickets: el botón central ya abre la cámara, pero todavía no analiza la foto ni suma puntos.
* Guardar el saldo y el historial reales de cada cliente.
* Descontar los puntos al canjear desde la app (por ahora, el botón **"Canjear"** explica cómo canjear en el local y lleva a tu código QR).
* Envío real del correo para recuperar la contraseña.
* Chat con el administrador y textos legales definitivos (Términos y Condiciones y Aviso Legal).

---

## 🔧 Aspectos técnicos

Esta sección detalla las especificaciones de desarrollo y los requisitos del sistema para el correcto funcionamiento de la aplicación.

### Lenguajes de programación
La aplicación ha sido desarrollada utilizando una arquitectura híbrida y moderna empleando:
* **Java**
* **Kotlin**

### Tecnologías y librerías

| Tecnología | Uso en la app |
| --- | --- |
| Android SDK | Compilada con el SDK 36 (`compileSdk` y `targetSdk`) y compatible desde Android 7.0 (`minSdk` 24) |
| Firebase Authentication | Registro, inicio y cierre de sesión, cambio de email y contraseña, y eliminación de la cuenta |
| ZXing | Generación del código QR personal del usuario |
| Material Components | Tarjetas, campos de texto, botones, diálogos, botón flotante e indicador del carrusel |
| ViewPager2 y RecyclerView (AndroidX) | Carrusel de ofertas destacadas y cuadrícula de recompensas de cada local |
| ConstraintLayout | Maquetación de las pantallas |
| Gradle (Kotlin DSL) | Compilación y gestión de dependencias |

### Funciones relevantes comentadas
* **Generar QR Personal (`PuntosFragment`):** Crea con ZXing un código QR de 500 × 500 px con el texto `FIDELIDAD|UID:<id del usuario>|TIME:<marca de tiempo>`, a partir del identificador del usuario en Firebase. Como la marca de tiempo cambia, el código es distinto cada vez que se abre. Es la herramienta con la que el cliente se identifica en los establecimientos. El contenido no va cifrado.
* **Activar la Cámara (`MainActivity`):** El botón central abre la app de cámara del sistema con `MediaStore.ACTION_IMAGE_CAPTURE` y, si no puede, avisa con el mensaje *"No se pudo abrir la cámara"*. Analizar la foto para leer el QR del ticket está pendiente.
* **Sesión recordada (`LoginActivity`):** Al abrir la app comprueba si ya hay una sesión de Firebase iniciada y, si la hay, entra directamente en la pantalla principal.
* **Validación de contraseñas (`RegistroActivity` y `EditarPerfilActivity`):** Una expresión regular exige al menos 6 caracteres con una mayúscula, una minúscula, un número y un símbolo.
* **Reautenticación (`EditarPerfilActivity` y `FaqFragment`):** Antes de cambiar el correo o la contraseña, o de eliminar la cuenta, vuelve a comprobar la contraseña actual con Firebase, que lo exige para las operaciones sensibles.
* **Cambio de correo verificado (`EditarPerfilActivity`):** Usa `verifyBeforeUpdateEmail`, que envía un enlace al nuevo correo y solo lo cambia cuando el usuario lo abre.

### Plataforma y equipos
* **Dispositivos:** Pensada y optimizada para **teléfonos móviles estándar**.
* **Versión de Android:** Compilada con el SDK de **Android 36** y compatible desde **Android 7.0** (API 24).

### Requisitos mínimos del dispositivo
Para asegurar una experiencia de usuario fluida, el dispositivo debe cumplir con lo siguiente:
1.  **Sistema Operativo:** Android 7.0 (API 24) o superior.
2.  **Conexión a Internet:** Necesaria para registrarse, iniciar sesión y cambiar el correo o la contraseña (Firebase Authentication).
3.  **Cámara:** La usa el botón central; el resto de la app funciona sin ella.
4.  **Memoria:** Muy poco espacio, porque los logotipos e imágenes de los locales van incluidos en la propia app.

### Estructura del proyecto

```text
app/src/main/
├── java/com/example/fidelidadmultimarca/   → Pantallas (activities y fragments) en Java y Kotlin
├── res/layout/                             → Diseños XML de pantallas, ventanas emergentes y listas
├── res/drawable/                           → Logotipos de los locales, fondos degradados e iconos
├── res/values/ y res/values-night/         → Colores, textos y temas claro y oscuro
└── AndroidManifest.xml                     → Declaración de las pantallas de la app
```

### Cómo compilarla

1. Clona el repositorio:
   ```bash
   git clone https://github.com/Kaoba80/Fidelidad_Multimarca.git
   ```
2. Ábrelo con una versión reciente de **Android Studio** y espera a que Gradle sincronice el proyecto.
3. Ejecuta la app en un emulador o en un móvil con Android 7.0 o superior.

---

## 📖 Manual de usuario

Bienvenido al manual de usuario oficial de tu aplicación de fidelidad. Esta guía está diseñada para ayudarte a navegar por todas las funciones de la app, desde la creación de tu cuenta hasta tu código QR personal y el canjeo de tus puntos por recompensas exclusivas en nuestros locales asociados (El Rincón Guay, One Love Madrid, Rebel Flame, Sauna Lavapiés, The Private Ring y Sauna Toledo).

> 🚧 Algunas funciones todavía no están disponibles en la versión actual. Se señalan con este icono a lo largo del manual y tienes un resumen en [Estado del desarrollo](#estado-del-desarrollo).

### 1. Primeros pasos: acceso y registro

Al abrir la aplicación por primera vez, te encontrarás con la pantalla de bienvenida, donde podrás gestionar tu acceso. Si ya habías iniciado sesión antes, la app recuerda tu sesión y te lleva directamente a la pantalla principal.

#### 1.1 Iniciar sesión
Si ya tienes una cuenta creada:
1. Introduce tu **E-Mail** en el primer campo.
2. Introduce tu **Contraseña** en el segundo campo (puedes pulsar el icono del "ojo" rojo para ver la contraseña que estás escribiendo y evitar errores).
3. Pulsa el botón rojo **"Iniciar Sesion"**.

Si el correo o la contraseña no son correctos, la app te avisará con el mensaje *"Autenticación fallida. Revisa tus credenciales."*

#### 1.2 Crear una cuenta nueva
Si eres un usuario nuevo, pulsa en el texto inferior **"¿Todavía no estas registrado? Registrate Aqui"**:
1. Rellena el campo **Email** con tu correo electrónico.
2. Crea una **Contraseña** y repítela en el campo **Confirmar Contraseña**. Debe tener al menos 6 caracteres, sin espacios, con una mayúscula, una minúscula, un número y un símbolo (`. @ # $ % ^ & + = ! _ -`).
3. Pulsa en el texto **"Leer y aceptar Términos y Condiciones"** (esto abrirá el documento legal que deberás leer y confirmar pulsando **"He leído y acepto"**). Al volver, la casilla aparecerá marcada: no se puede marcar sin abrir antes las condiciones.
4. Pulsa el botón rojo **"Registrarse"**. Si todo es correcto, verás el mensaje *"Cuenta creada exitosamente"*; si falta algo, la app marcará el campo con un aviso (por ejemplo, *"Las contraseñas no coinciden"*).

#### 1.3 Recuperar la contraseña
Si no recuerdas tu clave, pulsa en **"Olvidé la Contraseña"** desde la pantalla de inicio de sesión:
1. Introduce el **Correo electrónico** asociado a tu cuenta.
2. Pulsa **"Enviar instrucciones"**. Verás el mensaje *"Instrucciones enviadas al correo"* y volverás a la pantalla de inicio de sesión.

> 🚧 **Pendiente:** Por ahora el envío es simulado y la app todavía no manda el correo para restablecer la contraseña.

### 2. Navegación principal (pantalla de inicio)

Una vez dentro de la app, accederás a la pestaña **Principal**. Desde aquí puedes controlar toda tu actividad. La pantalla se divide en varias secciones:

#### 2.1 Barra de navegación inferior
En la parte inferior de la pantalla siempre tendrás tres botones principales:
* **Principal (icono de calendario/menú):** Te devuelve a la pantalla de inicio.
* **Botón Central de Cámara (círculo rojo):** Abre la app de cámara de tu dispositivo.
* **Ajustes (icono de llave inglesa):** Te lleva a la configuración de tu perfil.

> 🚧 **Pendiente:** El escaneo de los códigos QR de los tickets. Por ahora la cámara se abre, pero la foto no se analiza ni suma puntos. Para acumularlos, enseña tu código QR personal en caja (apartado 3.2).

#### 2.2 Ofertas destacadas y normas
* **Ofertas Destacadas:** En la parte superior verás un carrusel con promociones especiales que cambia solo cada 3 segundos (por ejemplo, "¡2x1 en Copas! Todos los Jueves" o "Botella VIP Reserva anticipada").
* **Saldo de Puntos:** Arriba a la derecha, un botón te indica tus puntos actuales (ej. "💎 1.250 pts").
* **Normas de uso y puntos:** Un menú desplegable donde puedes consultar las reglas del programa (los puntos caducan 12 meses después de conseguirlos, no se pueden usar junto con otras promociones o descuentos en la misma compra y debes enseñar tu código QR en la barra antes de pagar para acumular o usar puntos). Para más información, consulta **Ajustes > Preguntas Frecuentes (FAQ)**.

### 3. Gestión de puntos y código QR personal

Para utilizar tus puntos en los establecimientos, necesitas identificarte.

#### 3.1 Consultar el detalle de tus puntos
Desde la pantalla "Principal", pulsa sobre el botón superior derecho que muestra tus puntos (ej. **"💎 1.250 pts"**). Esto te llevará a la sección detallada de tus puntos (**"TUS PUNTOS"**), donde podrás ver el saldo en grande y los logotipos de los locales asociados. La flecha de arriba a la izquierda te devuelve a la pantalla anterior.

#### 3.2 Generar tu código QR para pagar o acumular
En la pantalla de detalle de puntos, verás una instrucción clara: *"Pulsa nuestro logo central para abrir tu código QR"*.
1. Pulsa el **gran logo central** circular (el logotipo conjunto de los locales).
2. Se abrirá una ventana emergente titulada **"Fidelidad Multimarca"** con tu código QR y el texto *"Escanea este QR en caja"*. Cada vez que la abres se genera un código nuevo.
3. **Muestra esta pantalla al personal en la caja** del establecimiento para que lo escaneen. Esto sirve tanto para identificarte, como para aplicar descuentos o confirmar tu identidad al gastar puntos.
4. Pulsa **"Cerrar"** cuando hayas terminado.

#### 3.3 Consultar tu historial de puntos
En la pantalla de detalle de puntos, pulsa el **icono del reloj** (arriba a la derecha) para abrir el **Historial de Puntos**. Verás tus puntos totales y, de cada visita, el local, los puntos conseguidos, el gasto y el tiempo que queda para que caduquen.

> 🚧 **Pendiente:** Por ahora el saldo (1.250 puntos) y el historial muestran datos de ejemplo, porque la app todavía no guarda los puntos reales de cada cliente.

### 4. Canjeo de puntos por recompensas

Tus puntos acumulados se pueden cambiar por consumiciones, ropa o experiencias.

#### 4.1 Explorar ofertas por local
En la pantalla **Principal**, haz scroll hacia abajo hasta la sección **Ofertas**. Verás una cuadrícula con los logos de las distintas marcas asociadas (El Rincón Guay, One Love Madrid, Rebel Flame, etc.).

#### 4.2 Seleccionar y canjear
1. Pulsa sobre el logo del local donde quieras gastar tus puntos (por ejemplo, *El Rincón Guay*).
2. Se abrirá un menú específico con el catálogo de recompensas de ese local. Verás diferentes opciones con su coste en puntos, por ejemplo:
    * 🌈 *Shot Arcoíris - 100 pts*
    * 🍹 *Cóctel Fantasía - 250 pts*
    * 🍻 *2x1 en Copas - 300 pts*
    * 👕 *Camiseta Exclusiva - 600 pts*
3. Pulsa el botón **"Canjear"** debajo del artículo que quieras. La app te recordará su precio y cómo canjearlo: asegúrate de tener los puntos suficientes, avisa al personal del local antes de pagar y enseña tu código QR personal. Pulsa **"Ir a mi código QR"** para pasar a la pantalla de tus puntos y abrirlo (apartado 3.2).
4. Para cerrar el catálogo, pulsa la **X** de la parte superior derecha.

> 🚧 **Pendiente:** Por ahora el canje se confirma en el local y la app todavía no descuenta los puntos de tu saldo.

<details>
<summary>Ver el catálogo completo de los seis locales</summary>

| Local | Recompensas |
| --- | --- |
| El Rincón Guay | 🌈 Shot Arcoíris (100 pts) · 🍹 Cóctel Fantasía (250 pts) · 🍻 2x1 en Copas (300 pts) · 👕 Camiseta Exclusiva (600 pts) |
| One Love Madrid | 💛 Chupito Jäger (150 pts) · 🎟 Pulsera Fast-Pass (400 pts) · 🍾 Botella VIP (1000 pts) · 👑 Reservado VIP (2000 pts) |
| Rebel Flame | 🍺 Jarra de Cerveza (150 pts) · 🌮 Nachos Rebeldes (200 pts) · 🔥 Cóctel de Fuego (300 pts) · 💨 Shisha Premium (400 pts) |
| Sauna Lavapiés | 🥤 Bebida Energética (100 pts) · 🔐 Taquilla Gratis (150 pts) · 💆 Masaje 15 min (500 pts) · 🎟 Entrada 2x1 (800 pts) |
| The Private Ring | 🧥 Guardarropa (50 pts) · 🍸 Copa Gratis (300 pts) · 🥊 Pase Rápido Finde (400 pts) · 🖤 Reservado VIP (1500 pts) |
| Sauna Toledo | 🧖 Toalla Extra (50 pts) · 💦 Bebida Relax (100 pts) · 🍊 Zumo Natural (120 pts) · 🎫 Pase Mensual (3000 pts) |

</details>

### 5. Configuración y soporte

En la barra de navegación inferior, pulsa el botón **Ajustes** para acceder a las opciones de tu cuenta.

#### 5.1 Perfil de usuario
En la parte superior de la pantalla de *Configuración* verás tu nombre de usuario (la parte de tu correo anterior a la @) y tu correo electrónico. Pulsa en **"Editar Perfil"** (texto rojo) para cambiar tu correo o tu contraseña:
1. Escribe tu **Nuevo Correo Electrónico**, tu **Nueva Contraseña** o ambos. La nueva contraseña debe tener al menos 6 caracteres, con una mayúscula, una minúscula, un número y un símbolo.
2. Por seguridad, introduce también tu **Contraseña Actual**.
3. Pulsa **"Guardar Cambios"**. Si prefieres no cambiar nada, pulsa **"Cancelar"**.

La nueva contraseña se aplica al momento y verás el mensaje *"Perfil actualizado correctamente"*. El correo, en cambio, necesita confirmación: la app te enviará un enlace a la nueva dirección y tu correo no cambiará hasta que lo abras. A partir de entonces, inicia sesión con el nuevo.

#### 5.2 Información legal
Dispones de un submenú para consultar la documentación de la app en cualquier momento:
* **Términos y Condiciones:** Las condiciones de uso que aceptaste al registrarte.
* **Aviso Legal**
* **Preguntas Frecuentes (FAQ):** Ideal para resolver dudas rápidas sobre el funcionamiento del sistema de fidelidad: cómo acumular y canjear puntos, si caducan o se pueden transferir y cómo eliminar tu cuenta. Pulsa una pregunta para desplegar su respuesta.

> 🚧 **Pendiente:** Los textos legales definitivos. Por ahora las condiciones tienen un texto provisional y el Aviso Legal todavía no se abre.

#### 5.3 Atención al cliente
Si tienes algún problema con tus puntos o un error en la app, en la tarjeta **"Atención al Cliente"** de la pantalla de *Configuración* tienes el teléfono y el correo electrónico de soporte.

> 🚧 **Pendiente:** El chat con el administrador todavía no está disponible en la app.

#### 5.4 Cerrar sesión
Al final de la pantalla de *Configuración*, pulsa el botón **"Cerrar Sesión"**. Volverás a la pantalla de inicio de sesión y verás el mensaje *"Sesión cerrada correctamente"*.

#### 5.5 Eliminar la cuenta
Si deseas darte de baja definitivamente del programa de fidelidad y borrar todos tus datos y puntos de los servidores, entra en **Preguntas Frecuentes (FAQ)** y abre la pregunta **"¿Cómo eliminar mi cuenta definitivamente?"**:
1. Pulsa el botón **"Eliminar mi cuenta y mis datos"**.
2. Para confirmar que eres tú, escribe tu correo electrónico y tu contraseña, y pulsa **"ELIMINAR"** (o **"CANCELAR"** si cambias de idea).
3. La app borrará tu cuenta, cerrará la sesión y te llevará a la pantalla de inicio de sesión con el mensaje *"Cuenta eliminada correctamente"*.

Ten en cuenta que esta acción es irreversible.

---

## 🧩 Casos de uso

### Caso 1: Acumular puntos con el código QR personal
* **Situación:** El usuario va a pagar su consumición en uno de los locales asociados.
* **Acción:** Abre la app, entra en el detalle de sus puntos y pulsa el logo central para mostrar su código QR personal.
* **Resultado:** El personal escanea el código en caja para identificarle y sumar a su saldo los puntos de la compra.

> 🚧 **Pendiente:** Escanear los tickets con la cámara del móvil, la otra forma prevista de sumar puntos.

### Caso 2: Canjear puntos por una recompensa física
* **Situación:** El usuario tiene puntos suficientes para un premio (ej. una camiseta).
* **Acción:** Selecciona el local en la sección de ofertas, elige el premio y pulsa "Canjear". La app le recuerda que avise al personal antes de pagar y le lleva a la pantalla de puntos, donde genera su código QR personal pulsando el logo central.
* **Resultado:** El personal del local escanea el QR del usuario para confirmar la transacción y entrega el premio.

---

## 👤 Autoría

**Programador principal:** Peter Tapia
