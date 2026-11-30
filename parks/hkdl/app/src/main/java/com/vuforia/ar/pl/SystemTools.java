package com.vuforia.ar.pl;

import android.app.Activity;
import android.os.Build;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class SystemTools {
    public static final int AR_ERROR_INVALID_ENUM = 3;
    public static final int AR_ERROR_INVALID_HANDLE = 4;
    public static final int AR_ERROR_INVALID_OPERATION = 5;
    public static final int AR_ERROR_INVALID_VALUE = 2;
    public static final int AR_ERROR_NONE = 0;
    public static final int AR_ERROR_OPERATION_CANCELED = 7;
    public static final int AR_ERROR_OPERATION_FAILED = 6;
    public static final int AR_ERROR_OPERATION_TIMEOUT = 8;
    public static final int AR_ERROR_UNKNOWN = 1;
    private static final String MODULENAME = "SystemTools";

    public static boolean checkMinimumApiLevel(int i) {
        return Build.VERSION.SDK_INT >= i;
    }

    public static native Activity getActivityFromNative();

    public static native void logSystemError(String str);

    public static native void setSystemErrorCode(int i);
}
