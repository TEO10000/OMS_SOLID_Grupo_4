# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo: 4
- Integrantes:
  - Mateo Ortega
  - Mateo Santos
  - Mateo Herrera

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante los cinco principios SOLID, conservando su comportamiento funcional e incorporando el descuento VIP del 20 %.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP | OrderService procesaba, generaba facturas y preparaba notificaciones. | InvoiceGenerator y OrderConfirmation encapsulan las responsabilidades respectivas. | Mayor cohesión y cambios independientes. |
| OCP | DiscountCalculator dependía de condicionales por tipo de cliente. | DiscountPolicy y políticas RegularDiscount, PremiumDiscount y VipDiscount; lista configurable por constructor. | Nuevos descuentos sin cambiar el algoritmo de cálculo. |
| LSP | DeferredPayment incumplía el contrato de cobro completo y exigía instanceof. | Payment define el importe cobrado ahora, entre cero y el total; se invoca pay uniformemente. | Sustitución de modalidades sin tratamientos por tipo. |
| ISP | NotificationService obligaba a implementar SMS y push no soportados. | La interfaz conserva únicamente sendEmail, que es la capacidad requerida. | Se eliminan operaciones no soportadas y dependencias innecesarias. |
| DIP | OrderService creaba directamente MemoryOrderRepository. | OrderRepository define save y find; se inyectan MemoryOrderRepository o ListOrderRepository desde el exterior. | Desacoplamiento y facilidad de pruebas. |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| Ocho pruebas de regresión originales | PASS (8/8) |
| Descuento VIP del 20 % | PASS (10000 → 8000) |
| Pago inmediato y diferido | PASS |
| Generación de facturas y notificaciones | PASS |
| Funcionamiento con un repositorio alternativo | PASS |

Verificación ejecutada con JDK 21 y compilación compatible con Java 8. Se conservaron las ocho comprobaciones originales; únicamente se adaptó la construcción de OrderService. SolidTest agrega 16 comprobaciones reproducibles, incluyendo extensión de políticas, salida exacta, pagos, consultas inexistentes y reemplazo de pedidos en ambos repositorios.

## 5. Conclusión grupal

La mejora más significativa es la inversión de dependencias, porque permite sustituir el almacenamiento sin modificar el procesamiento de pedidos. La separación de responsabilidades facilita el mantenimiento y las políticas de descuento permiten ampliar las reglas de negocio sin alterar el cálculo central. El contrato de pago y la interfaz de correo eliminan tratamientos especiales y operaciones no soportadas. Las pruebas verifican que las mejoras mantienen el comportamiento original e incorporan correctamente el descuento VIP.

## 6. Instrucciones de ejecución

Consultar GUIA_EJECUCION.md. Ejecutar OrderManagementTest y SolidTest para verificar los resultados.
