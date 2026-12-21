package com.disney.id.android;

import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class OptionalConfigs_OptionalConfigsBuilder_MembersInjector implements MembersInjector<OptionalConfigs.OptionalConfigsBuilder> {
    private final Provider loggerProvider;

    public OptionalConfigs_OptionalConfigsBuilder_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static MembersInjector<OptionalConfigs.OptionalConfigsBuilder> create(Provider<Logger> provider) {
        return new OptionalConfigs_OptionalConfigsBuilder_MembersInjector(provider);
    }

    public void injectMembers(OptionalConfigs.OptionalConfigsBuilder optionalConfigsBuilder) {
        injectLogger(optionalConfigsBuilder, (Logger) this.loggerProvider.get());
    }

    @InjectedFieldSignature("com.disney.id.android.OptionalConfigs.OptionalConfigsBuilder.logger")
    public static void injectLogger(OptionalConfigs.OptionalConfigsBuilder optionalConfigsBuilder, Logger logger) {
        optionalConfigsBuilder.logger = logger;
    }
}
