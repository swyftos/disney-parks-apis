package com.disney.id.android;

import com.disney.id.android.localdata.LocalStorage;
import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class OneIDRecoveryContext_MembersInjector implements sk0.b<OneIDRecoveryContext> {
    private final Provider<LocalStorage> storageProvider;

    public OneIDRecoveryContext_MembersInjector(Provider<LocalStorage> provider) {
        this.storageProvider = provider;
    }

    public static sk0.b<OneIDRecoveryContext> create(Provider<LocalStorage> provider) {
        return new OneIDRecoveryContext_MembersInjector(provider);
    }

    public static void injectStorage(OneIDRecoveryContext oneIDRecoveryContext, LocalStorage localStorage) {
        oneIDRecoveryContext.storage = localStorage;
    }

    public void injectMembers(OneIDRecoveryContext oneIDRecoveryContext) {
        injectStorage(oneIDRecoveryContext, (LocalStorage) this.storageProvider.get());
    }
}
