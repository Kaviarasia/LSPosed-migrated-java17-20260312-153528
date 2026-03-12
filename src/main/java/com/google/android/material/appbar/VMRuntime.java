package com.google.android.material.appbar;

/**
 * Migrated to Java 17 by Java Migration Accelerator
 * Original location: VMRuntime.java
 * Package: com.google.android.material.appbar
 */


public class VMRuntime {

    public static VMRuntime getRuntime() {
        throw new RuntimeException("Stub!");
    }

    // Use `Process.is64Bit()` instead
    public native boolean is64Bit();

    public native String vmInstructionSet();

    public native boolean isJavaDebuggable();
}
