# Práctica NGINX: Investigación y Configuración en el Puerto 8080

Documentación de investigación teórica sobre **NGINX** y configuración práctica en **Ubuntu Server** (`192.168.56.101`) para servir contenido web en el puerto **8080** sin interferir con Apache (en el puerto 443).

---

## Parte 1: Investigación sobre NGINX

### 1. ¿Qué es NGINX?

NGINX es un servidor web gratuito y de código abierto de alto rendimiento que también se utiliza como proxy inverso, balanceador de carga, proxy de correo y caché HTTP. Destaca por su arquitectura asíncrona y basada en eventos (*event-driven*), que permite gestionar miles de conexiones simultáneas de forma no bloqueante consumiendo muy poca memoria RAM.

### 2. ¿Qué diferencias hay entre Apache y NGINX?

| Aspecto | Apache HTTP Server | NGINX |
| :--- | :--- | :--- |
| **Arquitectura** | Basada en procesos e hilos por conexión (según el módulo MPM). | Asíncrona y basada en eventos (unos pocos procesos *worker* atienden miles de conexiones). |
| **Contenido estático** | Buen rendimiento general, con mayor consumo de memoria bajo alta concurrencia. | Muy rápido y eficiente sirviendo archivos estáticos (HTML, CSS, JS, imágenes). |
| **Contenido dinámico** | Puede procesar lenguajes como PHP de forma nativa mediante módulos internos (por ejemplo, `mod_php`). | No procesa código dinámico de forma nativa; delega en servicios externos como PHP-FPM mediante FastCGI. |
| **Configuración** | Permite reglas por carpeta mediante archivos `.htaccess`. | No utiliza `.htaccess`; toda la configuración se centraliza en `/etc/nginx/`, evitando búsquedas en disco por cada petición. |

### 3. ¿Qué es un Reverse Proxy y cómo puede implementarse con NGINX?

Un **proxy inverso** es un servidor intermediario situado delante de uno o varios servidores internos (*backends*). Recibe las peticiones de los clientes, las reenvía al servidor interno correspondiente y devuelve la respuesta al cliente como si procediera directamente del proxy. Esto permite ocultar la infraestructura interna, repartir carga entre servidores, aplicar caché o centralizar certificados SSL/TLS.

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
```

## Parte 2: Configuración de NGINX en el Puerto 8080 (Ubuntu Server)

Configuración de **NGINX** en **Ubuntu Server** (`192.168.56.101`) para servir contenido web en el puerto **8080** sin interferir con Apache (en el puerto 443).

### 1. Pasos seguidos

1. **Limpieza del archivo de configuración de NGINX:**
   - Se revisó `/etc/nginx/sites-available/default` y se limpiaron las líneas con caracteres no válidos (`0=##`) y bloques `server` desordenados.
   - Se dejó un bloque `server` limpio escuchando en el puerto `8080` (`IPv4` e `IPv6`), con `root /var/www/nginx-test;`, `index index.html...` y `server_name _;`.
2. **Creación del directorio y página de prueba:**
   - Se creó el directorio `/var/www/nginx-test`.
   - Se generó el archivo `/var/www/nginx-test/index.html` con el mensaje de prueba.
3. **Validación y puesta en marcha del servicio:**
   - Se comprobó la sintaxis con `sudo nginx -t` (`syntax is ok` / `test is successful`).
   - Se arrancó el servicio con `sudo systemctl start nginx` y se aplicaron cambios con `sudo systemctl reload nginx`.
4. **Prueba desde el navegador en Windows:**
   - Se abrió `http://192.168.56.101:8080` en Chrome.

### 2. Complicaciones y cómo se resolvieron

* **`"listen" directive is not allowed here` al ejecutar `sudo nginx -t`:**
  - *Causa:* La directiva `listen 8080` quedaba fuera de un bloque `server { ... }` válido tras editar o borrar líneas del archivo.
  - *Solución:* Se reemplazó `/etc/nginx/sites-available/default` por un bloque `server { ... }` completo y limpio.
* **`unknown directive "cat"` al ejecutar `sudo nginx -t`:**
  - *Causa:* Al copiar y pegar, la orden `cat << 'EOF'...` se quedó escrita dentro del archivo de configuración en vez de ejecutarse como comando en la terminal.
  - *Solución:* Se sobrescribió el archivo dejando únicamente la configuración válida de NGINX y se verificó con `sudo nginx -t`.
* **Error al crear `/var/www/nginx-test/index.html`:**
  - *Causa:* No existía previamente el directorio de destino `/var/www/nginx-test`.
  - *Solución:* Se creó la carpeta con `sudo mkdir -p /var/www/nginx-test` y después se escribió `index.html`.
* **`nginx.service is not active cannot reload`:**
  - *Causa:* El servicio NGINX estaba detenido cuando se intentó recargar con `reload`.
  - *Solución:* Se inició el servicio con `sudo systemctl start nginx`.
* **Error `404 Not Found` en `http://192.168.56.101:8080`:**
  - *Causa:* NGINX ya respondía en el puerto `8080`, pero faltaba el archivo `index.html` en la ruta configurada o no estaba enlazado/aplicado correctamente.
  - *Solución:* Se creó `/var/www/nginx-test/index.html` con contenido HTML y se recargó NGINX.

### 3. Qué hace falta por hacer

1. **Asegurar el enlace simbólico en `sites-enabled` y recargar NGINX:**

   ```bash
   sudo ln -sf /etc/nginx/sites-available/default /etc/nginx/sites-enabled/default
   sudo nginx -t && sudo systemctl reload nginx
```

### Capturas


![Captura 1 NGINX encendido y disponible](capturas/cap1.png)



![Captura 2 archivos y directorios creados](capturas/gem.png)



![Captura 3 Web funcionando pero no accede al index.html](capturas/cap2.png) 

