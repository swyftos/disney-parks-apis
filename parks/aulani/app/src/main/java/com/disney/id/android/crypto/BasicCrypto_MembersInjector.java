package com.disney.id.android.crypto;

import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class BasicCrypto_MembersInjector implements MembersInjector<BasicCrypto> {
    private final Provider<Logger> loggerProvider;

    public BasicCrypto_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static MembersInjector<BasicCrypto> create(Provider<Logger> provider) {
        return new BasicCrypto_MembersInjector(provider);
    }

    public void injectMembers(BasicCrypto basicCrypto) {
        injectLogger(basicCrypto, (Logger) this.loggerProvider.get());
    }

    public static void injectLogger(BasicCrypto basicCrypto, Logger logger) {
        basicCrypto.logger = logger;
    }
}
