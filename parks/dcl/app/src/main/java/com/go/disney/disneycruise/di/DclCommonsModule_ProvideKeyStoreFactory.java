package com.go.disney.disneycruise.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.security.KeyStore;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideKeyStoreFactory implements Factory<KeyStore> {
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideKeyStoreFactory(DclCommonsModule dclCommonsModule) {
        this.module = dclCommonsModule;
    }

    @Override // javax.inject.Provider
    public KeyStore get() {
        return provideKeyStore(this.module);
    }

    public static DclCommonsModule_ProvideKeyStoreFactory create(DclCommonsModule dclCommonsModule) {
        return new DclCommonsModule_ProvideKeyStoreFactory(dclCommonsModule);
    }

    public static KeyStore provideKeyStore(DclCommonsModule dclCommonsModule) {
        return (KeyStore) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideKeyStore());
    }
}
