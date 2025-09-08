plugins {
    kotlin("jvm") version "2.2.0"
    application
}

group = "academy"
version = "unspecified"

repositories {
    mavenCentral()
}

application {
    mainClass.set("academy.MainKt")
    applicationDefaultJvmArgs = listOf(
        "-Dfile.encoding=UTF-8",
        "-Dsun.stdout.encoding=UTF-8",
        "-Dsun.stderr.encoding=UTF-8"
    )
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
    testLogging{
        events("passed", "skipped", "failed")
    }
}

kotlin {
    jvmToolchain(24)
}
