package com.disney.id.android;

import com.disney.id.android.logging.Logger;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes32.dex */
public final class PasswordScore_MembersInjector implements im0.b<PasswordScore> {
    private final Provider<Logger> loggerProvider;

    public PasswordScore_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static im0.b<PasswordScore> create(Provider<Logger> provider) {
        return new PasswordScore_MembersInjector(provider);
    }

    public static void injectLogger(PasswordScore passwordScore, Logger logger) {
        passwordScore.logger = logger;
    }

    public void injectMembers(PasswordScore passwordScore) {
        injectLogger(passwordScore, (Logger) this.loggerProvider.get());
    }
}
