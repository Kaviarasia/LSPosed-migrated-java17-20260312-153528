package com.google.android.material.appbar;

/**
 * Migrated to Java 17 by Java Migration Accelerator
 * Original location: IContentProvider.java
 * Package: com.google.android.material.appbar
 */


import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;

import androidx.annotation.RequiresApi;

public interface IContentProvider extends IInterface {
    Bundle call(String callingPkg, String method,
                String arg, Bundle extras) throws RemoteException;

    @RequiresApi(29)
    Bundle call(String callingPkg, String authority, String method,
                String arg, Bundle extras) throws RemoteException;

    @RequiresApi(30)
    Bundle call(String callingPkg, String attributionTag, String authority,
                String method, String arg, Bundle extras) throws RemoteException;

    @RequiresApi(31)
    Bundle call(AttributionSource attributionSource, String authority,
                String method, String arg, Bundle extras) throws RemoteException;
}
