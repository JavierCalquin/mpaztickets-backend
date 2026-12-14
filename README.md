# MPAZ Ticket - Backend

Microservicios en Spring Boot para la app MPAZ Ticket (DSY1105, Duoc UC).
App Android: https://github.com/JavierCalquin/mpaztickets

## Microservicios

| Microservicio | Puerto | Base de datos |
|---|---|---|
| ms-usuarios | 8081 | mpaz_usuarios |
| ms-tickets | 8082 | mpaz_tickets |

## Endpoints ms-usuarios (`/usuarios`)

| Método | Ruta | Descripción |
|---|---|---|
| POST | /usuarios/registro | Registrar usuario |
| POST | /usuarios/login | Iniciar sesión |
| PUT | /usuarios/recuperar | Recuperar contraseña |
| GET | /usuarios | Listar usuarios |
| GET | /usuarios/rol/{rol} | Usuarios por rol |
| GET | /usuarios/{id} | Buscar por id |
| PUT | /usuarios/{id} | Modificar perfil |
| GET | /usuarios/buscar | Buscar usuario |
| DELETE | /usuarios/{id} | Eliminar usuario |

## Endpoints ms-tickets (`/tickets`)

| Método | Ruta | Descripción |
|---|---|---|
| POST | /tickets | Crear ticket |
| GET | /tickets | Listar tickets |
| GET | /tickets/{id} | Buscar por id |
| PUT | /tickets/{id} | Modificar ticket |
| PUT | /tickets/{id}/asignar | Asignar responsable |
| PUT | /tickets/{id}/estado | Cambiar estado |
| DELETE | /tickets/{id} | Eliminar ticket |

## Cómo ejecutar

1. Iniciar MySQL desde XAMPP (usuario `root`, sin contraseña). Las bases se crean solas.
2. Abrir `ms-usuarios` y ejecutar `MpazApplication`.
3. Abrir `ms-tickets` y ejecutar `TicketsApplication`.
4. Probar en el navegador: `http://localhost:8081/usuarios` y `http://localhost:8082/tickets`.
