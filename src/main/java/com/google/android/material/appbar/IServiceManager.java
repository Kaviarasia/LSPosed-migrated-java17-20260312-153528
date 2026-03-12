package com.google.android.material.appbar;

/**
 * Migrated to Java 17 by Java Migration Accelerator
 * Original location: IServiceManager.java
 * Package: com.google.android.material.appbar
 */


public interface IServiceManager extends IInterface {

    void tryUnregisterService(java.lang.String name, android.os.IBinder service);

    IBinder getService(String name);

    public void registerForNotifications(String name, IServiceCallback cb);

    abstract class Stub extends Binder implements IServiceManager {
        public static IServiceManager asInterface(IBinder obj) {
            throw new UnsupportedOperationException();
        }
    }
}
