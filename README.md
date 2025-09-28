# Ejemplo de Arquitectura Hexagonal con Spring Boot

Este proyecto es un ejemplo básico de cómo implementar la arquitectura hexagonal (también conocida como puertos y adaptadores) en una aplicación Spring Boot.

## Estructura del Proyecto

La estructura del proyecto sigue los principios de la arquitectura hexagonal:

```
src/main/java/com/example/hexagonaldemo/
├── domain/                          # Capa de dominio (núcleo de la aplicación)
│   ├── model/                       # Entidades y objetos de valor del dominio
│   │   └── Product.java
│   ├── ports/                       # Interfaces que definen los contratos
│   │   ├── primary/                 # Puertos primarios (casos de uso)
│   │   │   └── ProductService.java
│   │   └── secondary/               # Puertos secundarios (repositorios)
│   │       └── ProductRepository.java
│   └── service/                     # Implementación de los casos de uso
│       └── ProductServiceImpl.java
├── infrastructure/                  # Capa de infraestructura
│   └── adapters/                    # Adaptadores que implementan los puertos
│       ├── primary/                 # Adaptadores primarios (controladores REST)
│       │   └── rest/
│       │       ├── dto/
│       │       │   └── ProductDto.java
│       │       ├── mapper/
│       │       │   └── ProductDtoMapper.java
│       │       └── ProductController.java
│       └── secondary/               # Adaptadores secundarios (persistencia)
│           └── persistence/
│               ├── entity/
│               │   └── ProductEntity.java
│               ├── mapper/
│               │   └── ProductMapper.java
│               ├── repository/
│               │   └── JpaProductRepository.java
│               └── ProductRepositoryAdapter.java
└── HexagonalDemoApplication.java    # Clase principal de Spring Boot
```

## Arquitectura Hexagonal

La arquitectura hexagonal se basa en los siguientes principios:

1. **Separación de Responsabilidades**: El código se organiza en capas concéntricas, con el dominio en el centro.

2. **Independencia del Dominio**: La lógica de negocio (dominio) no depende de frameworks, bases de datos o interfaces de usuario.

3. **Puertos y Adaptadores**:
   - **Puertos**: Interfaces que definen cómo el dominio interactúa con el exterior.
   - **Adaptadores**: Implementaciones concretas de los puertos que conectan con tecnologías específicas.

4. **Inversión de Dependencias**: Las dependencias apuntan hacia el centro (dominio).

## Componentes Principales

### Dominio

- **Modelo**: Entidades y objetos de valor que representan los conceptos del negocio.
- **Puertos Primarios**: Definen los casos de uso que la aplicación ofrece.
- **Puertos Secundarios**: Definen las interfaces que el dominio necesita para interactuar con recursos externos.
- **Servicios de Dominio**: Implementan la lógica de negocio y los casos de uso.

### Infraestructura

- **Adaptadores Primarios**: Implementan los puertos primarios y exponen la funcionalidad al exterior (API REST).
- **Adaptadores Secundarios**: Implementan los puertos secundarios y conectan con recursos externos (base de datos).

## Beneficios de la Arquitectura Hexagonal

1. **Testabilidad**: Facilita las pruebas unitarias al permitir reemplazar adaptadores con mocks.
2. **Mantenibilidad**: Cambios en la infraestructura no afectan al dominio.
3. **Flexibilidad**: Permite cambiar tecnologías externas sin modificar la lógica de negocio.
4. **Claridad**: Estructura clara y organizada que facilita entender el sistema.

### Flujo de Datos
1. 
   Las solicitudes externas llegan a los adaptadores primarios
2.
   Estos llaman a los puertos primarios (interfaces de servicio)
3.
   Los servicios del dominio procesan la lógica de negocio
4.
   Si necesitan datos externos, usan los puertos secundarios
5.
   Los adaptadores secundarios implementan estos puertos conectando con bases de datos, APIs, etc.