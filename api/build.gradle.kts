import com.apollographql.apollo.annotations.ApolloExperimental
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
  alias(libs.plugins.kotlinMultiplatform)
  alias(libs.plugins.androidLibrary)
  id("com.apollographql.apollo").version("4.3.1")
}

kotlin {
  androidTarget {
    compilerOptions {
      jvmTarget.set(JvmTarget.JVM_11)
    }
  }

  jvm()

  sourceSets {
    commonMain.dependencies {
      api("com.apollographql.apollo:apollo-runtime")
      implementation("com.apollographql.cache:normalized-cache-sqlite:1.0.0-alpha.6")
      implementation("com.apollographql.apollo:apollo-debug-server")
      implementation("com.apollographql.apollo:apollo-testing-support")
    }
  }
}

android {
  namespace = "com.example.apollokotlincache.api"
  compileSdk = libs.versions.android.compileSdk.get().toInt()

  defaultConfig {
    minSdk = libs.versions.android.minSdk.get().toInt()
  }
}


apollo {
  service("main") {
    packageName.set("com.example.apollokotlincache.graphql")

    @OptIn(ApolloExperimental::class)
    plugin("com.apollographql.cache:normalized-cache-apollo-compiler-plugin:1.0.0-alpha.6") {
      argument("com.apollographql.cache.packageName", packageName.get())
    }
  }
}
