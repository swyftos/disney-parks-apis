package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
final class zzdy {
    private static final zzdw zzna = zzcl();
    private static final zzdw zznb = new zzdx();

    static zzdw zzcj() {
        return zzna;
    }

    static zzdw zzck() {
        return zznb;
    }

    private static zzdw zzcl() {
        try {
            return (zzdw) Class.forName("com.google.protobuf.t1").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
