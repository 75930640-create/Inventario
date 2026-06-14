# 🌿 Guía GitFlow — Sistema de Inventario

## ¿Qué es GitFlow?

GitFlow es un modelo de ramificación que define roles claros para cada rama y cuándo interactúan.

---

## Ramas principales (permanentes)

### `main`
- Contiene **solo código de producción** listo para release
- Nunca se hace push directo
- Cada merge desde `release/*` o `hotfix/*` se etiqueta con versión (`v1.0.0`)

### `develop`
- Rama de **integración**: acumula los features terminados
- Base para crear ramas `feature/*`
- Se mergea hacia `release/*` cuando hay suficientes features para un release

---

## Ramas de soporte (temporales)

### `feature/*`
```bash
# Crear desde develop
git checkout develop
git checkout -b feature/nombre-descriptivo

# Al terminar → merge hacia develop (PR)
git checkout develop
git merge --no-ff feature/nombre-descriptivo
git branch -d feature/nombre-descriptivo
```

### `release/*`
```bash
# Crear desde develop cuando se prepara un release
git checkout develop
git checkout -b release/v1.0.0

# Solo bug fixes y ajustes de versión aquí
# Al terminar → merge a main Y a develop
git checkout main
git merge --no-ff release/v1.0.0
git tag -a v1.0.0 -m "Release versión 1.0.0"
git checkout develop
git merge --no-ff release/v1.0.0
git branch -d release/v1.0.0
```

### `hotfix/*`
```bash
# Crear desde main cuando hay un bug crítico en producción
git checkout main
git checkout -b hotfix/descripcion-del-bug

# Al corregir → merge a main Y a develop
git checkout main
git merge --no-ff hotfix/descripcion-del-bug
git tag -a v1.0.1 -m "Hotfix: descripcion-del-bug"
git checkout develop
git merge --no-ff hotfix/descripcion-del-bug
git branch -d hotfix/descripcion-del-bug
```

---

## Diagrama de flujo

```
main        ●───────────────────────────────────── ● v1.0.0
             \                                    /
hotfix        ●──────────────────────────────────
              \
release        ●─────────────────────────────────
               \                                  \
develop   ●────●────────────────────●─────────────●
               \                  /
feature/A       ●────●────●──────●
feature/B             ●────●────●
```

---

## Ramas en este repositorio

| Rama | Tipo | Estado |
|------|------|--------|
| `main` | Principal | ✅ Producción |
| `develop` | Principal | ✅ Integración |
| `feature/modulo-ventas` | Feature | ✅ Mergeada |
| `feature/modulo-inventario` | Feature | ✅ Mergeada |
| `feature/modulo-clientes` | Feature | 🔄 En progreso |
| `feature/modulo-reportes` | Feature | 📋 Planificada |
| `release/v1.0.0` | Release | ✅ Mergeada a main |
| `hotfix/validacion-precio` | Hotfix | ✅ Aplicada |

---

## Convenciones de commits

```
feat:     Nueva funcionalidad
fix:      Corrección de bug
docs:     Cambios en documentación
test:     Añadir o corregir tests
refactor: Refactorización sin cambio de comportamiento
chore:    Tareas de mantenimiento (build, deps)
```

Ejemplos:
```
feat(ventas): agregar desglose de IGV en comprobante
fix(inventario): corregir validación de precio negativo
test(ventas): añadir test para detalle inmutable
docs: actualizar README con guía de ramas
```

---

## Changelog v1.0.0

- feat: módulo de inventario con Producto e InventarioService
- feat: módulo de ventas con desglose IGV 18%
- feat: VentaService integrado con stock
- test: suite JUnit 5 para módulo de ventas
