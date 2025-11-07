plugins {
       id("com.android.application") version "8.13.0" apply false
       id("org.jetbrains.kotlin.android") version "2.1.10" apply false
}
val constraitlayoutVersion by extra("2.1.4")

tasks.register("clean" , Delete::class)
