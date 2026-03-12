package com.google.android.material.appbar;

/**
 * Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
 * Original location: XTypedArraySuperClass.java
 * Package: com.google.android.material.appbar
 */


import android.content.res.Resources;
import android.content.res.TypedArray;

/**
 * This class is used as super class of XResources.XTypedArray.
 *
 * This implementation isn't included in the .dex file. Instead, it's created on the device.
 * Usually, it will extend TypedArray, but some ROMs use their own TypedArray subclass.
 * In that case, XTypedArraySuperClass will extend the ROM's subclass in an attempt to increase
 * compatibility.
 */
public class XTypedArraySuperClass extends TypedArray {
	/** Dummy, will never be called (objects are transferred to this class only). */
	protected XTypedArraySuperClass(Resources resources) {
		super(resources);
		throw new UnsupportedOperationException();
	}
}
