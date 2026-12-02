plugins {
    id("java")
    application
}

group = "druzhytskyi4"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.0")
}
application {
    mainClass = "druzhytskyi4.Main"
}

tasks.test {
    useJUnitPlatform()
}
