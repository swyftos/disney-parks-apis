package com.google.android.gms.internal.gtm;

import com.google.protobuf.ExtensionRegistry;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzqo {
    private static final Class<?> zzaxg = zzom();

    private static Class<?> zzom() {
        try {
            int i = ExtensionRegistry.$r8$clinit;
            return ExtensionRegistry.class;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static zzqp zzon() {
        if (zzaxg != null) {
            try {
                return zzdc("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return zzqp.zzaxk;
    }

    static zzqp zzoo() {
        zzqp zzqpVarZzdc;
        if (zzaxg != null) {
            try {
                zzqpVarZzdc = zzdc("loadGeneratedRegistry");
            } catch (Exception unused) {
                zzqpVarZzdc = null;
            }
        } else {
            zzqpVarZzdc = null;
        }
        if (zzqpVarZzdc == null) {
            zzqpVarZzdc = zzqp.zzoo();
        }
        return zzqpVarZzdc == null ? zzon() : zzqpVarZzdc;
    }

    private static final zzqp zzdc(String str) throws Exception {
        return (zzqp) zzaxg.getDeclaredMethod(str, null).invoke(null, null);
    }
}
