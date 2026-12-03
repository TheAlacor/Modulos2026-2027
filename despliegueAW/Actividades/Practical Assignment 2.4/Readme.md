## Investigación sobre NGINX

### 1. ¿Qué es NGINX?

NGINX es un servidor web gratuito y de código abierto de alto rendimiento que también se utiliza como proxy inverso, balanceador de carga, proxy de correo y caché HTTP. Destaca por su arquitectura asíncrona y basada en eventos (event-driven), que permite gestionar miles de conexiones simultáneas de forma no bloqueante consumiendo muy poca memoria RAM.

### 2. ¿Qué diferencias hay entre Apache y NGINX?

| Aspecto | Apache HTTP Server | NGINX |
| :--- | :--- | :--- |
| **Arquitectura** | Basada en procesos e hilos por conexión (según el módulo MPM). | Asíncrona y basada en eventos (unos pocos procesos worker atienden miles de conexiones). |
| **Contenido estático** | Buen rendimiento general, con mayor consumo de memoria bajo alta concurrencia. | Muy rápido y eficiente sirviendo archivos estáticos (HTML, CSS, JS, imágenes). |
| **Contenido dinámico** | Puede procesar lenguajes como PHP de forma nativa mediante módulos internos (por ejemplo, `mod_php`). | No procesa código dinámico de forma nativa; delega en servicios externos como PHP-FPM mediante FastCGI. |
| **Configuración** | Permite reglas por carpeta mediante archivos `.htaccess`. | No utiliza `.htaccess`; toda la configuración se centraliza en `/etc/nginx/`, evitando búsquedas en disco por cada petición. |

### 3. ¿Qué es un Reverse Proxy y cómo puede implementarse con NGINX?

Un **proxy inverso** es un servidor intermediario situado delante de uno o varios servidores internos (backends). Recibe las peticiones de los clientes, las reenvía al servidor interno correspondiente y devuelve la respuesta al cliente como si procediera directamente del proxy. Esto permite ocultar la infraestructura interna, repartir carga entre servidores, aplicar caché o centralizar certificados SSL/TLS.

Ejemplo de configuración de proxy inverso en NGINX usando `proxy_pass`:

```nginx
server {
    listen 80;
    server_name ejemplo.local;

    location / {
        proxy_pass [http://127.0.0.1:3000](http://127.0.0.1:3000);
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
    }
}