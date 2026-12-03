rootProject.name = "morphe-mytvsuper-patches"

pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/MorpheApp/registry")
            credentials {
                username = providers.gradleProperty("gpr.user").orNull ?: System.getenv("GITHUB_ACTOR")
                password = providers.gradleProperty("gpr.key").orNull ?: System.getenv("GITHUB_TOKEN")
            }
        }
        maven { url = uri("https://jitpack.io") }
    }
}

plugins {
    id("app.morphe.patches") version "2.1.0"
}

// Expose the settings build-script classpath (which contains the app.morphe.patches plugin JAR)
// to subprojects via rootProject extra properties.  JavaExec tasks (like generatePatchesList)
// need this to reach app.morphe.util.PatchListGeneratorKt at runtime.
val morphePluginJars = files(buildscript.configurations.getByName("classpath").files)
gradle.rootProject {
    extensions.extraProperties["morphePluginJars"] = morphePluginJars
}
