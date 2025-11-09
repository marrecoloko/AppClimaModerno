// Este é o gerenciador de plugins (não mexa)
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

// Este é o gerenciador de dependências (aqui está a correção)
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        // Esta linha é essencial para a biblioteca Zxing (QR Code)
        mavenCentral()
    }
}

// O resto do arquivo (não mexa)
rootProject.name = "AppClimaModerno"
include(":app")