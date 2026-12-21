package com.disney.id.android.localdata;

import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class EncryptedSharedPreferences_MembersInjector implements MembersInjector<EncryptedSharedPreferences> {
    private final Provider loggerProvider;

    public EncryptedSharedPreferences_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static MembersInjector<EncryptedSharedPreferences> create(Provider<Logger> provider) {
        return new EncryptedSharedPreferences_MembersInjector(provider);
    }

    public void injectMembers(EncryptedSharedPreferences encryptedSharedPreferences) {
        injectLogger(encryptedSharedPreferences, (Logger) this.loggerProvider.get());
    }

    @InjectedFieldSignature("com.disney.id.android.localdata.EncryptedSharedPreferences.logger")
    public static void injectLogger(EncryptedSharedPreferences encryptedSharedPreferences, Logger logger) {
        encryptedSharedPreferences.logger = logger;
    }
}
