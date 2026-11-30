package com.apptentive.android.sdk.encryption.resolvers;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class KeyResolverFactory {
    @SuppressLint({"NewApi"})
    public static KeyResolver createKeyResolver(int i) {
        if (i == 26) {
            return new KeyResolver26();
        }
        if (i >= 23) {
            return new KeyResolver23();
        }
        return i >= 18 ? new KeyResolver18() : new KeyResolverNoOp();
    }
}
