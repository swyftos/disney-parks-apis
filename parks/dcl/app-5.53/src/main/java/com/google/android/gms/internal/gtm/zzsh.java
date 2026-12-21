package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzsh {
    private static final zzsf zzbcu = zzqk();
    private static final zzsf zzbcv = new zzsg();

    static zzsf zzqi() {
        return zzbcu;
    }

    static zzsf zzqj() {
        return zzbcv;
    }

    private static zzsf zzqk() {
        try {
            return (zzsf) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
