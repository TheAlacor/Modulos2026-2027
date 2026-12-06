## Investigación: Habilitar HTTPS en Apache

### 1. ¿Qué es HTTPS y qué aporta frente a HTTP?

**HTTPS** (*HyperText Transfer Protocol Secure*) es el protocolo HTTP tradicional cifrado mediante **TLS/SSL** (*Transport Layer Security* / *Secure Sockets Layer*). A diferencia de HTTP, donde los datos viajan en texto plano, HTTPS cifra la comunicación entre el navegador del cliente y el servidor web, protege la integridad de los datos frente a modificaciones y permite verificar la identidad del servidor.

### 2. ¿Qué se requiere para habilitar HTTPS en Apache?

* **Módulo SSL activo (`mod_ssl`) y puerto TCP 443:** Apache debe tener cargado el módulo SSL y escuchar conexiones seguras en el puerto **443** (habitualmente manteniendo el puerto **80** para redirigir o responder en HTTP según convenga).
* **Certificado digital y clave privada:** Apache necesita un certificado público (`.crt` o `.pem`) y su clave privada asociada (`.key`). En entornos con dominio público accesible desde Internet se suele usar una autoridad certificadora como **Let's Encrypt**; en entornos locales o de red privada/máquina virtual (como una IP local `192.168.56.101`), lo habitual es generar un certificado autofirmado con **OpenSSL** (el navegador mostrará un aviso de seguridad por no estar firmado por una CA pública, pero la conexión irá cifrada por `https://`).
* **VirtualHost configurado para SSL:** Un bloque `<VirtualHost *:443>` con la directiva `SSLEngine on`, las rutas a `SSLCertificateFile` y `SSLCertificateKeyFile`, y el `DocumentRoot` correspondiente al sitio web.
* **Conectividad y cortafuegos:** El puerto **443/tcp** debe estar accesible desde el equipo cliente (sin bloqueo por `ufw` u otro cortafuegos).

![Captura de pantalla mostrando https://192.168.56.101 en el navegador](capturas/captura.png)

Enlace github:
https://github.com/TheAlacor/Modulos2026-2027/tree/main/despliegueAW/Actividades/Practical%20Assignment%202.5