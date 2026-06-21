plugins {
    java
    application
}

repositories {
    mavenCentral()
}

application {
    mainClass.set("com.example.Main")
}

tasks.jar {
    manifest {
        attributes["Main-Class"] = "com.example.Main"
    }
}