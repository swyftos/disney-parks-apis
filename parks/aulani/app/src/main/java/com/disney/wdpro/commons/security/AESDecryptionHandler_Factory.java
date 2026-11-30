package com.disney.wdpro.commons.security;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class AESDecryptionHandler_Factory implements Factory<AESDecryptionHandler> {
    private final Provider<Context> contextProvider;

    public AESDecryptionHandler_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AESDecryptionHandler m462get() {
        return provideInstance(this.contextProvider);
    }

    public static AESDecryptionHandler provideInstance(Provider<Context> provider) {
        return new AESDecryptionHandler((Context) provider.get());
    }

    public static AESDecryptionHandler_Factory create(Provider<Context> provider) {
        return new AESDecryptionHandler_Factory(provider);
    }

    public static AESDecryptionHandler newAESDecryptionHandler(Context context) {
        return new AESDecryptionHandler(context);
    }
}
