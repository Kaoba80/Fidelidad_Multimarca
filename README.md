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
**Fidelidad Multimarca** es una solución digital diseñada para unificar la experiencia de recompensas en una red de locales exclusivos (El Rincón Guay, OneLove, Rebel Flame, Sauna Lavapiés, The Ring Private y FT). La app elimina la necesidad de tarjetas de puntos físicas, permitiendo a los clientes gestionar su fidelidad de forma rápida y moderna.

### Usos principales
* Acumulación de puntos mediante el escaneo de tickets de consumición.
* Consulta de saldo en tiempo real.
* Canjeo de puntos por productos exclusivos, bebidas o experiencias en los locales asociados.
* Comunicación directa con el equipo de soporte.

### Historia de usuario
> *"Como cliente habitual de El Rincón Guay, quiero una forma fácil de acumular puntos cada vez que consumo sin tener que llevar una tarjeta de cartón en la cartera, para poder conseguir mi camiseta exclusiva o una copa gratis simplemente enseñando mi móvil en la barra."*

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
| Firebase Authentication | Registro, inicio y cierre de sesión, y cambio de email y contraseña |
| ZXing | Generación del código QR personal del usuario |
| Material Components | Tarjetas, campos de texto, botones, pestañas y botón flotante |
| ConstraintLayout | Maquetación de las pantallas |
| Gradle (Kotlin DSL) | Compilación y gestión de dependencias |

### Funciones relevantes comentadas
* **Generar QR Personal:** Función encargada de cifrar el ID del usuario en un código QR dinámico. Es la herramienta de identificación esencial para que los establecimientos puedan validar los canjeos de forma segura.
* **Activar la Cámara:** Módulo que integra la API de la cámara del dispositivo para permitir el escaneo de códigos QR de tickets. Incluye funciones de autoenfoque para garantizar la lectura correcta en condiciones de poca luz (discotecas o bares).

### Plataforma y equipos
* **Dispositivos:** Pensada y optimizada para **teléfonos móviles estándar**.
* **Versión de Android:** Compilada con el SDK de **Android 36** y compatible desde **Android 7.0** (API 24).

### Requisitos mínimos del dispositivo
Para asegurar una experiencia de usuario fluida, el dispositivo debe cumplir con lo siguiente:
1.  **Cámara Trasera:** Requisito indispensable para la funcionalidad de escaneo de tickets.
2.  **Conexión a Internet:** Necesaria para la sincronización de puntos con el servidor en tiempo real.
3.  **Memoria:** Espacio mínimo de almacenamiento para la caché de imágenes de los locales y ofertas.
4.  **Sistema Operativo:** Dispositivo compatible con el SDK de Android especificado.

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

Bienvenido al manual de usuario oficial de tu aplicación de fidelidad. Esta guía está diseñada para ayudarte a navegar por todas las funciones de la app, desde la creación de tu cuenta hasta el escaneo de tickets y el canjeo de tus puntos por recompensas exclusivas en nuestros locales asociados (El Rincón Guay, OneLove, Rebel Flame, Sauna Lavapiés, The Ring Private y Sauna PT).

### 1. Primeros pasos: acceso y registro

Al abrir la aplicación por primera vez, te encontrarás con la pantalla de bienvenida, donde podrás gestionar tu acceso.

#### 1.1 Iniciar sesión
Si ya tienes una cuenta creada:
1. Introduce tu **E-Mail** en el primer campo.
2. Introduce tu **Contraseña** en el segundo campo (puedes pulsar el icono del "ojo" rojo para ver la contraseña que estás escribiendo y evitar errores).
3. Pulsa el botón rojo **"Iniciar Sesion"**.

#### 1.2 Crear una cuenta nueva
Si eres un usuario nuevo, pulsa en el texto inferior **"¿Todavía no estas registrado? Registrate Aqui"**:
1. Rellena el campo **Email** con tu correo electrónico.
2. Crea una **Contraseña** y repítela en el campo **Confirmar Contraseña**.
3. Marca la casilla para **"Leer y aceptar Términos y Condiciones"** (esto abrirá el documento legal que deberás leer y confirmar pulsando **"He leído y acepto"**).
4. Pulsa el botón rojo **"Registrarse"**.

#### 1.3 Recuperar la contraseña
Si no recuerdas tu clave, pulsa en **"Olvidé la Contraseña"** desde la pantalla de inicio de sesión:
1. Introduce el **Correo electrónico** asociado a tu cuenta.
2. Pulsa **"Enviar instrucciones"**. Recibirás un email con los pasos para restablecer tu acceso.

### 2. Navegación principal (pantalla de inicio)

Una vez dentro de la app, accederás a la pestaña **Principal**. Desde aquí puedes controlar toda tu actividad. La pantalla se divide en varias secciones:

#### 2.1 Barra de navegación inferior
En la parte inferior de la pantalla siempre tendrás tres botones principales:
* **Principal (icono de calendario/menú):** Te devuelve a la pantalla de inicio.
* **Botón Central de Cámara (círculo rojo):** Utiliza este botón para abrir la cámara de tu dispositivo y **escanear los códigos QR de los tickets** de tus consumiciones. Así es como sumarás puntos a tu cuenta.
* **Ajustes (icono de llave inglesa):** Te lleva a la configuración de tu perfil.

#### 2.2 Ofertas destacadas y normas
* **Ofertas Destacadas:** En la parte superior verás un carrusel con promociones especiales (por ejemplo, "Botella VIP Reserva anticipada").
* **Saldo de Puntos:** Arriba a la derecha, un botón te indica tus puntos actuales (ej. "💎 1.250 pts").
* **Normas de uso y puntos:** Un menú desplegable donde puedes consultar las reglas del programa (los puntos caducan a los 6 meses, no son acumulables con otras promociones y debes enseñar tu código QR en la barra antes de pagar).

### 3. Gestión de puntos y código QR personal

Para utilizar tus puntos en los establecimientos, necesitas identificarte.

#### 3.1 Consultar el detalle de tus puntos
Desde la pantalla "Principal", pulsa sobre el botón superior derecho que muestra tus puntos (ej. **"💎 1.250 pts"**). Esto te llevará a la sección detallada de tus puntos, donde podrás ver el saldo en grande.

#### 3.2 Generar tu código QR para pagar o acumular
En la pantalla de detalle de puntos, verás una instrucción clara: *"Pulsa nuestro logo central para abrir tu código QR"*.
1. Pulsa el **gran logo central** circular (El Rincón Guay / FT).
2. Se abrirá una ventana emergente llamada **"Tu Código QR"**.
3. **Muestra esta pantalla al personal en la caja** del establecimiento para que lo escaneen. Esto sirve tanto para identificarte, como para aplicar descuentos o confirmar tu identidad al gastar puntos.
4. Pulsa **"CERRAR"** cuando hayas terminado.

### 4. Canjeo de puntos por recompensas

Tus puntos acumulados se pueden cambiar por consumiciones, ropa o experiencias.

#### 4.1 Explorar ofertas por local
En la pantalla **Principal**, haz scroll hacia abajo hasta la sección **Ofertas**. Verás una cuadrícula con los logos de las distintas marcas asociadas (El Rincón Guay, OneLove, Rebel Flame, etc.).

#### 4.2 Seleccionar y canjear
1. Pulsa sobre el logo del local donde quieras gastar tus puntos (por ejemplo, *El Rincón Guay*).
2. Se abrirá un menú específico con el catálogo de recompensas de ese local. Verás diferentes opciones con su coste en puntos, por ejemplo:
    * 🌈 *Shot Arcoíris - 100 pts*
    * 🍹 *Cóctel Fantasía - 250 pts*
    * 🍻 *2x1 en Copas - 300 pts*
    * 👕 *Camiseta Exclusiva - 600 pts*
3. Pulsa el botón rojo **"Canjear"** debajo del artículo que desees adquirir. Asegúrate de tener los puntos suficientes y de estar en presencia del personal del local si la app requiere validación in situ.

### 5. Configuración y soporte

En la barra de navegación inferior, pulsa el botón **Ajustes** para acceder a las opciones de tu cuenta.

#### 5.1 Perfil de usuario
En la parte superior de la pantalla de *Configuración*, verás tu correo electrónico. Puedes pulsar en **"Editar Perfil"** (texto rojo) para modificar tus datos personales o tu nombre de usuario.

#### 5.2 Información legal
Dispones de un submenú para consultar la documentación de la app en cualquier momento:
* **Términos y Condiciones**
* **Aviso Legal**
* **Preguntas Frecuentes (FAQ):** Ideal para resolver dudas rápidas sobre el funcionamiento del sistema de fidelidad.

#### 5.3 Soporte técnico (chat con el administrador)
Si tienes algún problema con tus puntos o un error en la app, pulsa en el botón **"Chat con Administrador"** (icono del sobre).
* Se abrirá una ventana de **Soporte Técnico**.
* Funciona como una aplicación de mensajería: escribe tu duda en el cuadro inferior ("Escribe un mensaje...") y pulsa el icono rojo de enviar.
* Un administrador de Fidelidad Multimarca te responderá por este mismo canal (por ejemplo: *"Tengo una duda con los puntos de Sauna Lavapiés"*).

#### 5.4 Eliminar la cuenta
Si deseas darte de baja definitivamente del programa de fidelidad y borrar todos tus datos y puntos de los servidores, desplázate hasta el final de la pantalla de Configuración y pulsa el botón rojo **"ELIMINAR CUENTA"**. Ten en cuenta que esta acción es irreversible.

---

## 🧩 Casos de uso

### Caso 1: Escanear un ticket para acumular puntos
* **Situación:** El usuario acaba de consumir en un local y recibe un ticket con un código QR.
* **Acción:** Abre la app, pulsa el botón central de la cámara y escanea el código.
* **Resultado:** El sistema valida el ticket y los puntos se suman automáticamente al saldo del perfil.

### Caso 2: Canjear puntos por una recompensa física
* **Situación:** El usuario tiene puntos suficientes para un premio (ej. una camiseta).
* **Acción:** Selecciona el local en la sección de ofertas, elige el premio y pulsa "Canjear". Luego, genera su código QR personal pulsando el logo central en su perfil.
* **Resultado:** El personal del local escanea el QR del usuario para confirmar la transacción y entrega el premio.

---

## 👤 Autoría

**Programador principal:** Peter Tapia
