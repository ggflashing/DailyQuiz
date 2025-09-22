plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)

    id("kotlin-kapt")

}

android {
    namespace = "com.example.dailyquiz"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.dailyquiz"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
    implementation(libs.androidx.room.common.jvm)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)




    // Retrofit - Объект который приносит данные с Бэкендсервера и относит
    implementation (libs.retrofit)

    //Gson  - Формат данных, и конвертер в Json приходящих данных с Бэкенд-сервера
    implementation (libs.converter.gson)
    implementation(libs.gson)

// Interceptor  Okttp - для логирования запросов и ответов
    // (правила сколько стучаться на сервер и ждать данные нашему Retrofit)
    implementation(libs.logging.interceptor)
    implementation (libs.okhttp)

    //Delegates viewBinding
    // - один ViewBinding работает на все фрагменты,
    // умеет работать  в Не-главном потоке
    implementation (libs.viewbindingpropertydelegate)
    implementation (libs.viewbindingpropertydelegate.noreflection)

    // Room -Сохранение в локальной базе данных
    implementation(libs.room)
    implementation(libs.room.runtime)


    implementation ("androidx.room:room-ktx:2.4.3")  // для работы с корутинами
    implementation("androidx.room:room-runtime:2.4.2")

    implementation("com.google.dagger:dagger:2.40.5")

    implementation("androidx.room:room-runtime:2.5.0")  // Обнови на последнюю версию
    kapt("androidx.room:room-compiler:2.5.0")  // Обнови на последнюю версию


    implementation ("androidx.lifecycle:lifecycle-runtime-ktx:2.6.0")
    implementation ("androidx.room:room-ktx:2.6.1")

    implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.1")
    implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.1")


}