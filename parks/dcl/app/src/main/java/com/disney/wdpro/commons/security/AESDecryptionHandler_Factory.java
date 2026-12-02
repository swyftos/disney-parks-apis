package com.disney.wdpro.commons.security;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class AESDecryptionHandler_Factory implements Factory<AESDecryptionHandler> {
    private final Provider<Context> contextProvider;

    public AESDecryptionHandler_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public AESDecryptionHandler get() {
        return newInstance(this.contextProvider.get());
    }

    public static AESDecryptionHandler_Factory create(Provider<Context> provider) {
        return new AESDecryptionHandler_Factory(provider);
    }

    public static AESDecryptionHandler newInstance(Context context) {
        return new AESDecryptionHandler(context);
    }
}
