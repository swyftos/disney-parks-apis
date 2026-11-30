package com.apptentive.android.sdk.encryption.resolvers;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes3.dex */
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
