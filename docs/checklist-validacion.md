# Checklist de validación antes de publicar

## Android (Google Play)

- [ ] El paquete es un AAB firmado con la clave de subida
- [ ] targetSdk cumple el nivel mínimo que exige Google Play
- [ ] La app abre sin cierres en al menos dos tamaños de pantalla
- [ ] No usa APIs obsoletas ni permisos que no necesita
- [ ] Política de privacidad publicada y enlazada
- [ ] Formulario de seguridad de datos y de permisos de ubicación llenos
- [ ] Capturas, ícono y descripción cargados
- [ ] Prueba cerrada con testers antes de pasar a producción

## iOS (App Store)

- [ ] El IPA se genera con el perfil de aprovisionamiento correcto
- [ ] Textos de uso de ubicación en Info.plist
- [ ] Sección App Privacy completa en App Store Connect
- [ ] Pruebas en TestFlight sin errores
- [ ] Capturas por tamaño de pantalla requerido
- [ ] Cuenta de demostración para el revisor, si la app la necesita

## Comunes

- [ ] Diseño adaptable a distintos tamaños de pantalla
- [ ] Rendimiento aceptable al abrir y consultar una guía
- [ ] Datos en tránsito por HTTPS
- [ ] Accesibilidad básica: tamaños de texto, contraste y descripciones de contenido
- [ ] Versión y número de compilación actualizados
