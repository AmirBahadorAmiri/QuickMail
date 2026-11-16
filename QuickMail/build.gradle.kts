group = "com.amirbahadoramiri"
version = "1.1.2"

plugins {
    alias(libs.plugins.android.library)
    id("maven-publish")
}

android {
    namespace = "com.amirbahadoramiri.quickmail"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        minSdk = 16

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

}

dependencies {
    api("com.sun.mail:android-mail:1.6.8")
    api("com.sun.mail:android-activation:1.6.8")
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                groupId = "com.github.AmirBahadorAmiri"
                artifactId = "QuickMail"
                version = "1.1.2"
                from(components["release"])
            }
        }
    }
}