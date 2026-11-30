package com.google.android.gms.internal.vision;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class zzeq {
    static Object zza(Object obj, int i) {
        if (obj != null) {
            return obj;
        }
        StringBuilder sb = new StringBuilder(20);
        sb.append("at index ");
        sb.append(i);
        throw new NullPointerException(sb.toString());
    }
}
