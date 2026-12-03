# Práctica: Configuración de Virtual Hosts en Apache

## 1. Investigación: ¿Qué es un Virtual Host y qué ventajas ofrece?

### ¿Qué es un Virtual Host?
Un **Virtual Host** (host virtual) es una funcionalidad de los servidores web como Apache que permite alojar y servir **múltiples sitios web o dominios distintos desde un mismo servidor físico o máquina virtual**.

Existen dos formas principales de configurarlos:
1. **Basados en nombre (*Name-based*):** Varios dominios comparten la misma dirección IP y el servidor distingue qué web entregar leyendo la cabecera `Host` de la petición HTTP (por ejemplo, `sitio1.local` y `sitio2.local`). Es el método más utilizado.
2. **Basados en IP (*IP-based*):** Cada sitio web dispone de una dirección IP diferente asociada a una interfaz de red del servidor.

### Ventajas principales
* **Ahorro de costes e infraestructura:** Permite aprovechar la capacidad de CPU, RAM y almacenamiento de un único servidor para alojar varias webs sin necesidad de mantener máquinas independientes para cada proyecto.
* **Aislamiento de configuración y directorios:** Cada sitio tiene su propio directorio raíz (`DocumentRoot`), sus propias reglas de acceso y sus propios archivos de registro (`access.log` y `error.log`), lo que facilita depurar fallos de un sitio sin afectar a los demás.
* **Escalabilidad y flexibilidad:** Añadir un nuevo proyecto web solo requiere crear su carpeta, añadir un archivo `.conf` en `/etc/apache2/sites-available/` y habilitarlo con `a2ensite`, sin interrumpir el servicio de los sitios que ya están funcionando.
* **Gestión centralizada:** Facilita tareas de administración, actualizaciones de seguridad y copias de seguridad desde un único punto.

---

## 2. Paso a paso: Creación de dos Virtual Hosts en Apache (Ubuntu Server)

### Paso 1: Creación de estructura de directorios y páginas de prueba
Se crearon dos directorios independientes dentro de `/var/www/` para alojar el contenido de `sitio1.local` y `sitio2.local`, junto con sus archivos `index.html` y permisos de lectura para el usuario `www-data`:

```bash
sudo mkdir -p /var/www/sitio1.local/public_html
sudo mkdir -p /var/www/sitio2.local/public_html
sudo chown -R www-data:www-data /var/www/sitio1.local /var/www/sitio2.local
sudo chmod -R 755 /var/www


<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Sitio 1 - Virtual Host</title>
</head>
<body>
    <h1>Bienvenido al Virtual Host 1 (sitio1.local)</h1>
    <p>Servidor Apache en Ubuntu Server - Práctica DAW</p>
</body>
</html>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Sitio 2 - Virtual Host</title>
</head>
<body>
    <h1>Bienvenido al Virtual Host 2 (sitio2.local)</h1>
    <p>Segundo sitio alojado en el mismo servidor Apache</p>
</body>
</html>

![Creación de directorios y archivos index.html](imagenes/captura1.png)
![Creación de directorios y archivos index.html](imagenes/captura2.png)

### Paso 2: Creación de los archivos de configuración en Apache
Dentro de `/etc/apache2/sites-available/` se crearon los ficheros `sitio1.local.conf` y `sitio2.local.conf` especificando el `ServerName`, el `DocumentRoot` y logs independientes para cada sitio:

**Archivo `/etc/apache2/sites-available/sitio1.local.conf`:**
```apache
<VirtualHost *:80>
    ServerName sitio1.local
    ServerAlias www.sitio1.local
    DocumentRoot /var/www/sitio1.local/public_html

    ErrorLog ${APACHE_LOG_DIR}/sitio1_error.log
    CustomLog ${APACHE_LOG_DIR}/sitio1_access.log combined
</VirtualHost>

Archivo /etc/apache2/sites-available/sitio2.local.conf:

<VirtualHost *:80>
    ServerName sitio2.local
    ServerAlias www.sitio2.local
    DocumentRoot /var/www/sitio2.local/public_html

    ErrorLog ${APACHE_LOG_DIR}/sitio2_error.log
    CustomLog ${APACHE_LOG_DIR}/sitio2_access.log combined
</VirtualHost>

![Captura 2: Contenido de los archivos de configuración .conf](imagenes/captura3.png)


### Paso 3: Habilitación de los sitios y comprobación de sintaxis
Se activaron ambos sitios mediante `a2ensite`, se validó la sintaxis de Apache con `apache2ctl configtest` (`Syntax OK`) y se recargó el servicio:

```bash
sudo a2ensite sitio1.local.conf
sudo a2ensite sitio2.local.conf
sudo apache2ctl configtest
sudo systemctl reload apache2
```

![Captura 3: Activación con a2ensite, salida Syntax OK y recarga de Apache](imagenes/captura4.png)

---

### Paso 4: Resolución de nombres en el equipo cliente (archivo `hosts`)
Para poder resolver los dominios locales hacia la IP Host-only del servidor (`192.168.56.101`) desde Windows, se editaron las entradas del archivo `C:\Windows\System32\drivers\etc\hosts`:

```text
192.168.56.101 sitio1.local www.sitio1.local
192.168.56.101 sitio2.local www.sitio2.local
```

![Captura 4: Edición del archivo hosts en Windows](imagenes/captura5.png)

---

### Paso 5: Verificación desde el navegador web
Finalmente, se comprobó desde el navegador en Windows que Apache sirve el contenido correspondiente a cada dominio de forma independiente:

* Acceso a `http://sitio1.local`:

![Captura 5: Navegador mostrando sitio1.local](imagenes/captura6.png)

* Acceso a `http://sitio2.local`:

![Captura 6: Navegador mostrando sitio2.local](imagenes/captura7.png)