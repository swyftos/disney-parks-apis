package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
final class zzdl {
    private static final zzdj zzmf = zzce();
    private static final zzdj zzmg = new zzdk();

    static zzdj zzcc() {
        return zzmf;
    }

    static zzdj zzcd() {
        return zzmg;
    }

    private static zzdj zzce() {
        try {
            return (zzdj) Class.forName("com.google.protobuf.e1").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
