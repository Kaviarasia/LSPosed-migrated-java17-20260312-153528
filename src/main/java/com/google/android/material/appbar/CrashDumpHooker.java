package com.google.android.material.appbar;

/**
 * Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
 * Original location: CrashDumpHooker.java
 * Package: com.google.android.material.appbar
 */


import org.lsposed.lspd.impl.LSPosedBridge;
import org.lsposed.lspd.util.Utils.Log;

import io.github.libxposed.api.XposedInterface;

public class CrashDumpHooker implements XposedInterface.Hooker {

    public static void before(XposedInterface.BeforeHookCallback callback) {
        try {
            var e = (Throwable) callback.getArgs()[0];
            LSPosedBridge.log("Crash unexpectedly: " + Log.getStackTraceString(e));
        } catch (Throwable ignored) {
        }
    }
}
