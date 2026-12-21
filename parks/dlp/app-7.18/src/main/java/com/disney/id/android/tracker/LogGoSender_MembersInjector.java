package com.disney.id.android.tracker;

import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.LogGoService;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class LogGoSender_MembersInjector implements MembersInjector<LogGoSender> {
    private final Provider logGoServiceProvider;
    private final Provider loggerProvider;

    public LogGoSender_MembersInjector(Provider<Logger> provider, Provider<LogGoService> provider2) {
        this.loggerProvider = provider;
        this.logGoServiceProvider = provider2;
    }

    public static MembersInjector<LogGoSender> create(Provider<Logger> provider, Provider<LogGoService> provider2) {
        return new LogGoSender_MembersInjector(provider, provider2);
    }

    public void injectMembers(LogGoSender logGoSender) {
        injectLogger(logGoSender, (Logger) this.loggerProvider.get());
        injectLogGoService(logGoSender, (LogGoService) this.logGoServiceProvider.get());
    }

    @InjectedFieldSignature("com.disney.id.android.tracker.LogGoSender.logger")
    public static void injectLogger(LogGoSender logGoSender, Logger logger) {
        logGoSender.logger = logger;
    }

    @InjectedFieldSignature("com.disney.id.android.tracker.LogGoSender.logGoService")
    public static void injectLogGoService(LogGoSender logGoSender, LogGoService logGoService) {
        logGoSender.logGoService = logGoService;
    }
}
