package com.google.android.material.appbar;

/**
 * Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
 * Original location: SELinux.java
 * Package: com.google.android.material.appbar
 */


public class SELinux {
    public static boolean checkSELinuxAccess(String scon, String tcon, String tclass, String perm) {
        throw new UnsupportedOperationException("Stub");
    }

    public static boolean setFileContext(String path, String context) {
        throw new UnsupportedOperationException("Stub");
    }

    public static String getFileContext(String path) {
        throw new UnsupportedOperationException("Stub");
    }

    public static boolean setFSCreateContext(String context){
        throw new UnsupportedOperationException("Stub");
    }
}
