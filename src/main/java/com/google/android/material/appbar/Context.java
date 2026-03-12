package com.google.android.material.appbar;

/**
 * Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
 * Original location: Context.java
 * Package: com.google.android.material.appbar
 */


import android.os.Handler;
import android.os.IBinder;
import android.os.UserHandle;

public class Context {
    public IBinder getActivityToken() {
        throw new UnsupportedOperationException("STUB");
    }
    public Intent registerReceiverAsUser(BroadcastReceiver receiver, UserHandle user,
                                         IntentFilter filter, String broadcastPermission, Handler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler cannot be null");
        Objects.requireNonNull(broadcastPermission, "broadcastPermission cannot be null");
        Objects.requireNonNull(filter, "filter cannot be null");
        Objects.requireNonNull(user, "user cannot be null");
        Objects.requireNonNull(receiver, "receiver cannot be null");
        throw new UnsupportedOperationException("STUB");
    }
}
