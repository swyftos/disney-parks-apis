package com.disney.id.android.tracker;

import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.LogGoService;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class LogGoSender_MembersInjector implements MembersInjector<LogGoSender> {
    private final Provider<LogGoService> logGoServiceProvider;
    private final Provider<Logger> loggerProvider;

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

    public static void injectLogger(LogGoSender logGoSender, Logger logger) {
        logGoSender.logger = logger;
    }

    public static void injectLogGoService(LogGoSender logGoSender, LogGoService logGoService) {
        logGoSender.logGoService = logGoService;
    }
}
