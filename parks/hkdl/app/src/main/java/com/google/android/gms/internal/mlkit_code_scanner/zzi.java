package com.google.android.gms.internal.mlkit_code_scanner;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzi {
    static void zza(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj.toString() + "=null");
    }
}
