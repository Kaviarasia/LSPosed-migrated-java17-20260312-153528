package com.google.android.material.appbar;

/**
 * Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
 * Original location: AttachHooker.java
 * Package: com.google.android.material.appbar
 */


import android.app.ActivityThread;

import de.robv.android.xposed.XposedInit;
import io.github.libxposed.api.XposedInterface;

public class AttachHooker implements XposedInterface.Hooker {

    public static void after(XposedInterface.AfterHookCallback callback) {
        XposedInit.loadModules((ActivityThread) callback.getThisObject());
    }
}
