package com.go.disney.disneycruise.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.security.KeyStore;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideKeyStoreFactory implements Factory<KeyStore> {
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideKeyStoreFactory(DclCommonsModule dclCommonsModule) {
        this.module = dclCommonsModule;
    }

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
