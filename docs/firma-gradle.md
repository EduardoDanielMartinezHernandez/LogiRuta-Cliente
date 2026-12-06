# Configuración de firma en Gradle

Agregar dentro del bloque `android` de `app/build.gradle.kts`:

```kotlin
signingConfigs {
    create("release") {
        storeFile = file("logiruta-keystore.jks")
        storePassword = System.getenv("KEYSTORE_PASSWORD")
        keyAlias = System.getenv("KEY_ALIAS")
        keyPassword = System.getenv("KEY_PASSWORD")
    }
}

buildTypes {
    release {
        signingConfig = signingConfigs.getByName("release")
    }
}
```

Las contraseñas no van en el código. Se leen de variables de entorno, que en GitHub Actions vienen de los secrets del repositorio.
