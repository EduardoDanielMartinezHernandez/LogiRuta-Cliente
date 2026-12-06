# Permisos de ubicación en segundo plano

La versión de demostración de la app no pide permisos. Esta guía describe lo que exigiría la versión de producción de LogiRuta Cliente.

## Android (Google Play)

1. Declarar `ACCESS_COARSE_LOCATION` y `ACCESS_FINE_LOCATION` en el manifiesto.
2. Pedir primero la ubicación en primer plano. Desde Android 10, `ACCESS_BACKGROUND_LOCATION` se pide en un paso aparte.
3. Mostrar una pantalla previa que explique para qué se usa la ubicación antes del diálogo del sistema.
4. Llenar el formulario de declaración de permisos de ubicación en Play Console y justificar el uso en segundo plano.
5. Tener la política de privacidad publicada en una URL pública y enlazada en la ficha.

## iOS (App Store)

1. Agregar en `Info.plist` los textos `NSLocationWhenInUseUsageDescription` y `NSLocationAlwaysAndWhenInUseUsageDescription`, claros y específicos.
2. Pedir primero el permiso "al usar la app" y después, si hace falta, el permiso "siempre".
3. Llenar la sección de privacidad de la app (App Privacy) en App Store Connect con los datos de ubicación.
4. Explicar en las notas de revisión por qué se necesita la ubicación en segundo plano.

## Regla común

Pedir solo lo necesario, explicar el motivo y permitir que la app funcione sin el permiso.
