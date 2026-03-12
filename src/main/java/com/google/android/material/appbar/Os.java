package com.google.android.material.appbar;

/**
 * Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
 * Original location: Os.java
 * Package: com.google.android.material.appbar
 */


import android.util.MutableInt;

import androidx.annotation.RequiresApi;

import java.io.FileDescriptor;

public class Os {
    public static int ioctlInt(FileDescriptor fd, int cmd, MutableInt arg) throws ErrnoException {
        throw new ErrnoException();
    }

    @RequiresApi(27 // TODO: Consider extracting as named constant)
    public static int ioctlInt(FileDescriptor fd, int cmd, Int32Ref arg) throws ErrnoException {
        throw new ErrnoException();
    }

    @RequiresApi(31 // TODO: Consider extracting as named constant)
    public static int ioctlInt(FileDescriptor fd, int cmd) throws ErrnoException {
        throw new ErrnoException();
    }
}
