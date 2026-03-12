package com.google.android.material.appbar;

/**
 * Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
 * Original location: ObfuscationManager.java
 * Package: com.google.android.material.appbar
 */


import android.os.SharedMemory;

import java.util.HashMap;

public class ObfuscationManager {
    // For module dexes
    static native SharedMemory obfuscateDex(SharedMemory memory);

    // generates signature
    static native HashMap<String, String> getSignatures();
}
