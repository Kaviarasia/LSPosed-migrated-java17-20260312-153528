package com.google.android.material.appbar;

/**
 * Migrated to Java 17 by Java Migration Accelerator
 * Original location: ApplicationInfo.java
 * Package: com.google.android.material.appbar
 */


import androidx.annotation.RequiresApi;

public class ApplicationInfo {
    public String credentialProtectedDataDir;

    public String[] resourceDirs;

    @RequiresApi(31)
    public String[] overlayPaths;
}
