package com.disney.id.android;

import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OptionalConfigs_OptionalConfigsBuilder_MembersInjector implements MembersInjector<OptionalConfigs.OptionalConfigsBuilder> {
    private final Provider<Logger> loggerProvider;

    public OptionalConfigs_OptionalConfigsBuilder_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static MembersInjector<OptionalConfigs.OptionalConfigsBuilder> create(Provider<Logger> provider) {
        return new OptionalConfigs_OptionalConfigsBuilder_MembersInjector(provider);
    }

    public void injectMembers(OptionalConfigs.OptionalConfigsBuilder optionalConfigsBuilder) {
        injectLogger(optionalConfigsBuilder, (Logger) this.loggerProvider.get());
    }

    public static void injectLogger(OptionalConfigs.OptionalConfigsBuilder optionalConfigsBuilder, Logger logger) {
        optionalConfigsBuilder.logger = logger;
    }
}
