package com.disney.id.android;

import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class Config_MembersInjector implements MembersInjector<Config> {
    private final Provider<Logger> loggerProvider;

    public Config_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static MembersInjector<Config> create(Provider<Logger> provider) {
        return new Config_MembersInjector(provider);
    }

    public void injectMembers(Config config) {
        injectLogger(config, (Logger) this.loggerProvider.get());
    }

    public static void injectLogger(Config config, Logger logger) {
        config.logger = logger;
    }
}
