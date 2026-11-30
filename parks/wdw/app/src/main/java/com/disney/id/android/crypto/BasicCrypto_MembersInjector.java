package com.disney.id.android.crypto;

import com.disney.id.android.logging.Logger;
import im0.b;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes32.dex */
public final class BasicCrypto_MembersInjector implements b<BasicCrypto> {
    private final Provider<Logger> loggerProvider;

    public BasicCrypto_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static b<BasicCrypto> create(Provider<Logger> provider) {
        return new BasicCrypto_MembersInjector(provider);
    }

    public static void injectLogger(BasicCrypto basicCrypto, Logger logger) {
        basicCrypto.logger = logger;
    }

    public void injectMembers(BasicCrypto basicCrypto) {
        injectLogger(basicCrypto, (Logger) this.loggerProvider.get());
    }
}
