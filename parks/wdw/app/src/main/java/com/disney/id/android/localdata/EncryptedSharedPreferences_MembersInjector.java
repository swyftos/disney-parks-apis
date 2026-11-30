package com.disney.id.android.localdata;

import com.disney.id.android.logging.Logger;
import im0.b;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes32.dex */
public final class EncryptedSharedPreferences_MembersInjector implements b<EncryptedSharedPreferences> {
    private final Provider<Logger> loggerProvider;

    public EncryptedSharedPreferences_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static b<EncryptedSharedPreferences> create(Provider<Logger> provider) {
        return new EncryptedSharedPreferences_MembersInjector(provider);
    }

    public static void injectLogger(EncryptedSharedPreferences encryptedSharedPreferences, Logger logger) {
        encryptedSharedPreferences.logger = logger;
    }

    public void injectMembers(EncryptedSharedPreferences encryptedSharedPreferences) {
        injectLogger(encryptedSharedPreferences, (Logger) this.loggerProvider.get());
    }
}
