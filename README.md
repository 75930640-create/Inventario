# 📦 Sistema de Inventario

Sistema de gestión de inventario, productos y ventas con desglose automático de **IGV (18%)**.

## 🏗️ Estructura del proyecto

```
inventario-repo/
├── src/
│   ├── main/java/com/inventario/
│   │   ├── ventas/          # Módulo de ventas + IGV
│   │   ├── productos/       # CRUD de inventario
│   │   ├── clientes/        # Gestión de clientes
│   │   ├── reportes/        # Reportes y estadísticas
│   │   └── utils/           # Utilidades comunes
│   └── test/java/com/inventario/
│       ├── ventas/          # Tests de ventas
│       └── productos/       # Tests de inventario
├── docs/                    # Documentación técnica
├── pom.xml                  # Configuración Maven
└── .gitignore
```

## 🌿 Modelo de ramas (GitFlow)

| Rama | Propósito |
|------|-----------|
| `main` | Código en **producción**, solo releases estables |
| `develop` | Integración continua de features |
| `feature/modulo-ventas` | Módulo Venta + DetalleVenta + IGV |
| `feature/modulo-inventario` | Producto + InventarioService |
| `feature/modulo-clientes` | Gestión de clientes (próximamente) |
| `feature/modulo-reportes` | Reportes y estadísticas (próximamente) |
| `release/v1.0.0` | Preparación del primer release |
| `hotfix/validacion-precio` | Corrección crítica en producción |

### Flujo GitFlow

```
main ──────────────────────────────────────── v1.0.0 tag
        ↑                                      ↑
        │         release/v1.0.0 ─────────────┤
        │         ↑              └─ merge ────┘
develop ├─────────┤─────────────────────────────
        │         ↑
        ├─ feature/modulo-ventas ──┘
        └─ feature/modulo-inventario ──┘
```

## 🚀 Inicio rápido

```bash
# Clonar el repositorio
git clone https://github.com/TU_USUARIO/inventario-repo.git
cd inventario-repo

# Cambiar a develop para nuevas features
git checkout develop

# Compilar y ejecutar tests
mvn clean test
```

## ✅ Features implementadas (v1.0.0)

- [x] Entidad `Producto` con validaciones
- [x] `InventarioService` CRUD + alerta stock bajo
- [x] `Venta` + `DetalleVenta` con desglose IGV 18%
- [x] `VentaService` integrado con inventario
- [x] Tests unitarios con JUnit 5

## 📋 Tecnologías

- Java 17
- Maven 3.x
- JUnit Jupiter 5.10

## 🤝 Contribuir

1. Crear rama desde `develop`: `git checkout -b feature/mi-feature develop`
2. Desarrollar y hacer commits descriptivos
3. Abrir Pull Request hacia `develop`
4. Code review y merge
