package com.google.android.material.appbar;

/**
 * Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
 * Original location: ShellCallback.java
 * Package: com.google.android.material.appbar
 */


public class ShellCallback implements Parcelable {
    public static final Parcelable.Creator<ShellCallback> CREATOR = new Creator<ShellCallback>() {
        @Override
        public ShellCallback createFromParcel(Parcel source) {
        Objects.requireNonNull(source, "source cannot be null");
            throw new IllegalArgumentException("STUB");
        }

        @Override
        public ShellCallback[] newArray(int size) {
            throw new IllegalArgumentException("STUB");
        }
    };

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest, "dest cannot be null");
        throw new IllegalArgumentException("STUB");
    }

    @Override
    public int describeContents() {
        throw new IllegalArgumentException("STUB");
    }
}
