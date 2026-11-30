package com.disney.id.android;

import com.disney.id.android.logging.Logger;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class OptionalConfigs_OptionalConfigsBuilder_MembersInjector implements bl0.b<OptionalConfigs.OptionalConfigsBuilder> {
    private final Provider<Logger> loggerProvider;

    public OptionalConfigs_OptionalConfigsBuilder_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static bl0.b<OptionalConfigs.OptionalConfigsBuilder> create(Provider<Logger> provider) {
        return new OptionalConfigs_OptionalConfigsBuilder_MembersInjector(provider);
    }

    public static void injectLogger(OptionalConfigs.OptionalConfigsBuilder optionalConfigsBuilder, Logger logger) {
        optionalConfigsBuilder.logger = logger;
    }

    public void injectMembers(OptionalConfigs.OptionalConfigsBuilder optionalConfigsBuilder) {
        injectLogger(optionalConfigsBuilder, (Logger) this.loggerProvider.get());
    }
}
