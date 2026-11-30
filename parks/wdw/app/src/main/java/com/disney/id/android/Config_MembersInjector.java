package com.disney.id.android;

import com.disney.id.android.logging.Logger;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes32.dex */
public final class Config_MembersInjector implements im0.b<Config> {
    private final Provider<Logger> loggerProvider;

    public Config_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static im0.b<Config> create(Provider<Logger> provider) {
        return new Config_MembersInjector(provider);
    }

    public static void injectLogger(Config config, Logger logger) {
        config.logger = logger;
    }

    public void injectMembers(Config config) {
        injectLogger(config, (Logger) this.loggerProvider.get());
    }
}
