package com.google.android.gms.internal.clearcut;

import com.google.protobuf.x;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
final class zzbs {
    private static final Class<?> zzgl = zzak();

    private static Class<?> zzak() {
        try {
            int i = x.k;
            return x.class;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static zzbt zzal() {
        Class<?> cls = zzgl;
        if (cls != null) {
            try {
                return (zzbt) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
            } catch (Exception unused) {
            }
        }
        return zzbt.zzgo;
    }
}
