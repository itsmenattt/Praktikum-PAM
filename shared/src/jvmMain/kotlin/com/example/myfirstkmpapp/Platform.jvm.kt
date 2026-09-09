package com.example.myfirstkmpapp

class JVMPlatform: Platform {
    override val name: String = "Desktop JVM (Java ${System.getProperty("java.version")})"
}

actual fun getPlatform(): Platform = JVMPlatform()