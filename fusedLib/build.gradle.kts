plugins {
    alias(libs.plugins.android.fusedlibrary)
    //alias(libs.plugins.kotlin.android)
    id("maven-publish")
}

androidFusedLibrary{
    namespace = "com.example.fusedLib"
    minSdk = 24
}

dependencies {
    include(project(":core"))
    include(project(":mylibrary"))
}

publishing {
    repositories {
        maven {
            name = "myLocalRepo"
            url = uri(layout.buildDirectory.dir("myLocalRepo"))
        }
    }
}