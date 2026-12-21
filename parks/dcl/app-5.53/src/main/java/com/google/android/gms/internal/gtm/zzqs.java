package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzqs {
    private static final zzqq<?> zzaxm = new zzqr();
    private static final zzqq<?> zzaxn = zzos();

    private static zzqq<?> zzos() {
        try {
            return (zzqq) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    static zzqq<?> zzot() {
        return zzaxm;
    }

    static zzqq<?> zzou() {
        zzqq<?> zzqqVar = zzaxn;
        if (zzqqVar != null) {
            return zzqqVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
