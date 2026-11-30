package com.disney.id.android;

import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OptionalConfigs_MembersInjector implements MembersInjector<OptionalConfigs> {
    private final Provider<Logger> loggerProvider;

    public OptionalConfigs_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static MembersInjector<OptionalConfigs> create(Provider<Logger> provider) {
        return new OptionalConfigs_MembersInjector(provider);
    }

    public void injectMembers(OptionalConfigs optionalConfigs) {
        injectLogger(optionalConfigs, (Logger) this.loggerProvider.get());
    }

    public static void injectLogger(OptionalConfigs optionalConfigs, Logger logger) {
        optionalConfigs.logger = logger;
    }
}
