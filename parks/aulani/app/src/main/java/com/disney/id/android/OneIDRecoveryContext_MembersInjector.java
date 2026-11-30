package com.disney.id.android;

import com.disney.id.android.localdata.LocalStorage;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OneIDRecoveryContext_MembersInjector implements MembersInjector<OneIDRecoveryContext> {
    private final Provider<LocalStorage> storageProvider;

    public OneIDRecoveryContext_MembersInjector(Provider<LocalStorage> provider) {
        this.storageProvider = provider;
    }

    public static MembersInjector<OneIDRecoveryContext> create(Provider<LocalStorage> provider) {
        return new OneIDRecoveryContext_MembersInjector(provider);
    }

    public void injectMembers(OneIDRecoveryContext oneIDRecoveryContext) {
        injectStorage(oneIDRecoveryContext, (LocalStorage) this.storageProvider.get());
    }

    public static void injectStorage(OneIDRecoveryContext oneIDRecoveryContext, LocalStorage localStorage) {
        oneIDRecoveryContext.storage = localStorage;
    }
}
