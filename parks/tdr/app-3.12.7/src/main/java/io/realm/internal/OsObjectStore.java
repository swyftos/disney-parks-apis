package io.realm.internal;

import io.realm.U;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class OsObjectStore {
    public static boolean a(U u10, Runnable runnable) {
        return nativeCallWithLock(u10.k(), runnable);
    }

    public static boolean b(OsSharedRealm osSharedRealm, String str) {
        return nativeDeleteTableForObject(osSharedRealm.getNativePtr(), str);
    }

    public static String c(OsSharedRealm osSharedRealm, String str) {
        return nativeGetPrimaryKeyForObject(osSharedRealm.getNativePtr(), Util.d() + str);
    }

    public static long d(OsSharedRealm osSharedRealm) {
        return nativeGetSchemaVersion(osSharedRealm.getNativePtr());
    }

    public static void e(OsSharedRealm osSharedRealm, String str, String str2) {
        try {
            nativeSetPrimaryKeyForObject(osSharedRealm.getNativePtr(), Util.d() + str, str2);
        } catch (IllegalStateException e10) {
            throw new IllegalArgumentException(e10.getMessage());
        }
    }

    public static void f(OsSharedRealm osSharedRealm, long j10) {
        nativeSetSchemaVersion(osSharedRealm.getNativePtr(), j10);
    }

    private static native boolean nativeCallWithLock(String str, Runnable runnable);

    private static native boolean nativeDeleteTableForObject(long j10, String str);

    private static native String nativeGetPrimaryKeyForObject(long j10, String str);

    private static native long nativeGetSchemaVersion(long j10);

    private static native void nativeSetPrimaryKeyForObject(long j10, String str, String str2);

    private static native void nativeSetSchemaVersion(long j10, long j11);
}
