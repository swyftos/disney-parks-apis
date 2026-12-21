package com.apptentive.android.sdk.encryption.resolvers;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class KeyResolverFactory {
    @SuppressLint({"NewApi"})
    public static KeyResolver createKeyResolver(int i) {
        if (i == 26) {
            return new KeyResolver26();
        }
        if (i >= 23) {
            return new KeyResolver23();
        }
        if (i >= 18) {
            return new KeyResolver18();
        }
        return new KeyResolverNoOp();
    }
}
