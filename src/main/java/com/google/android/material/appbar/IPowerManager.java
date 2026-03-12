package com.google.android.material.appbar;

/**
 * Migrated to Java 17 by Java Migration Accelerator
 * Original location: IPowerManager.java
 * Package: com.google.android.material.appbar
 */


public interface IPowerManager extends IInterface {
    void reboot(boolean confirm, String reason, boolean wait) throws RemoteException;

    abstract class Stub extends Binder implements IPowerManager {

        public static IPowerManager asInterface(IBinder obj) {
            throw new UnsupportedOperationException();
        }
    }
}
