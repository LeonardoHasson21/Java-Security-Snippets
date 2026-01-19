# 🛡️ Java Security Snippets: Hashing & Protection

Este repositorio es una colección de implementaciones prácticas enfocadas en el **Desarrollo Seguro (Secure Coding)** utilizando Java y el ecosistema de Spring Boot.

---

### 🚀 Tecnologías Utilizadas

![Java](https://img.shields.io/badge/Java_21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=for-the-badge&logo=spring-security&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)

---

## 🔐 Implementación: BCrypt Password Hashing

La primera entrega de este toolbox se enfoca en la gestión segura de credenciales. A diferencia de algoritmos como MD5 o SHA-1, **BCrypt** está diseñado específicamente para proteger contraseñas.

### ✨ ¿Por qué BCrypt?
* **Salting Automático:** Genera un "salt" aleatorio por cada hash, lo que previene ataques de *Rainbow Tables*.
* **Factor de Costo Adaptable:** Permite aumentar la complejidad del hash a medida que el hardware se vuelve más potente, resistiendo ataques de fuerza bruta.
* **Seguridad por Diseño:** Es el estándar recomendado por la industria para el almacenamiento de secretos.

---

### 💻 Ejemplo de Ejecución

El código implementado utiliza `BCryptPasswordEncoder` para transformar una contraseña en texto plano en un hash irreversible:

```java
BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
String hashedPassword = encoder.encode(rawPassword);
