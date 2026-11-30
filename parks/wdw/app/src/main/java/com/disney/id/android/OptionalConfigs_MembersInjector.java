package com.disney.id.android;

import com.disney.id.android.logging.Logger;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes32.dex */
public final class OptionalConfigs_MembersInjector implements im0.b<OptionalConfigs> {
    private final Provider<Logger> loggerProvider;

    public OptionalConfigs_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static im0.b<OptionalConfigs> create(Provider<Logger> provider) {
        return new OptionalConfigs_MembersInjector(provider);
    }

    public static void injectLogger(OptionalConfigs optionalConfigs, Logger logger) {
        optionalConfigs.logger = logger;
    }

    public void injectMembers(OptionalConfigs optionalConfigs) {
        injectLogger(optionalConfigs, (Logger) this.loggerProvider.get());
    }
}
