package com.disney.id.android;

import com.disney.id.android.logging.Logger;
import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class PasswordScore_MembersInjector implements sk0.b<PasswordScore> {
    private final Provider<Logger> loggerProvider;

    public PasswordScore_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static sk0.b<PasswordScore> create(Provider<Logger> provider) {
        return new PasswordScore_MembersInjector(provider);
    }

    public static void injectLogger(PasswordScore passwordScore, Logger logger) {
        passwordScore.logger = logger;
    }

    public void injectMembers(PasswordScore passwordScore) {
        injectLogger(passwordScore, (Logger) this.loggerProvider.get());
    }
}
