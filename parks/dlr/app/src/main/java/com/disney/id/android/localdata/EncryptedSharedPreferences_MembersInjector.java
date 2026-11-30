package com.disney.id.android.localdata;

import com.disney.id.android.logging.Logger;
import javax.inject.Provider;
import sk0.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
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
