package com.google.android.material.appbar;

/**
 * Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
 * Original location: IServiceConnection.java
 * Package: com.google.android.material.appbar
 */


import android.content.ComponentName;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

public interface IServiceConnection extends IInterface {
    void connected(ComponentName name, IBinder service, boolean dead);

    abstract class Stub extends Binder implements IServiceConnection {

        public static IServiceConnection asInterface(IBinder obj) {
            throw new UnsupportedOperationException();
        }

        @Override
        public IBinder asBinder() {
            throw new UnsupportedOperationException();
        }
    }
}
