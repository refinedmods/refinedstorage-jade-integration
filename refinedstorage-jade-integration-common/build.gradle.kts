plugins {
    id("com.refinedmods.refinedarchitect.common")
}

repositories {
    maven {
        name = "Refined Storage"
        url = uri("https://maven.creeperhost.net")
        content {
            includeGroup("com.refinedmods.refinedstorage")
        }
    }
    maven {
        name = "Modrinth"
        url = uri("https://api.modrinth.com/maven")
        content {
            includeGroup("maven.modrinth")
        }
    }
}

refinedarchitect {
    common()
    publishing {
        maven = true
    }
}

base {
    archivesName.set("refinedstorage-jade-integration-common")
}

val refinedstorageVersion = providers.gradleProperty("refinedstorageVersion").get()
val jadeVersion = providers.gradleProperty("jadeVersion").get()

dependencies {
    api("com.refinedmods.refinedstorage:refinedstorage-common:${refinedstorageVersion}")
    // Jade doesn't publish a common artifact. Minecraft 26.1 is unobfuscated, so we compile against the API
    // classes in the Fabric artifact. Only use classes from the snownee.jade.api package!
    compileOnlyApi("maven.modrinth:jade:${jadeVersion}+fabric")
}
