# LogiRuta Cliente

App móvil sencilla para rastrear paquetes de LogiRuta. Se hizo como evidencia de la actividad AVS.04.02.01 Plataformas y canales de distribución (Desarrollo de aplicaciones móviles).

## Qué hace

El usuario escribe un número de guía y la app muestra el estado del paquete. Para la demostración se usan datos de prueba: LR1001, LR1002 y LR1003.

## Estructura del repositorio

- `app/` código de la app (Kotlin con Jetpack Compose)
- `.github/workflows/release.yml` compila, firma y publica el release
- `fastlane/Fastfile` lanes para compilar y distribuir pruebas por Firebase App Distribution
- `docs/` política de privacidad, permisos de ubicación, firma en Gradle y checklist de validación

## Cómo se publica una versión

1. Se hacen los cambios en una rama y se unen a `main` con un pull request.
2. Se crea una etiqueta con la versión: `git tag v1.0.0` y `git push origin v1.0.0`.
3. GitHub Actions compila el APK y el AAB firmados y los adjunta al release.
4. La versión queda disponible en la sección Releases del repositorio.

## Secrets necesarios en GitHub

`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS` y `KEY_PASSWORD`.
