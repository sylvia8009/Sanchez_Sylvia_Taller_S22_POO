---
name: excepciones-negocio-java
description: Convenciones para manejo de excepciones de negocio, validaciones defensivas y control centralizado en Java.
---
# Reglas de Excepciones de Negocio en Java
1. Excepciones de dominio con codigoError (ej. STOCK_INSUFICIENTE). Prohibido throw new Exception(...).
2. Validaciones defensivas tempranas lanzando DatosPedidoInvalidosException con el campo invalido y luego validar reglas de negocio como StockInsuficienteException.
3. Control centralizado en ControladorErroresCentral sin exponer stack traces internos, capturando primero excepciones especificas antes que generales.
4. Prohibicion estricta de bloques catch vacios y de capturar Throwable o Error.
