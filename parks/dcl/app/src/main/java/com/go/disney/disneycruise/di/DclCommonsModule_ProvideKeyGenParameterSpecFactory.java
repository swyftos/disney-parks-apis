package com.go.disney.disneycruise.di;

import android.security.keystore.KeyGenParameterSpec;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideKeyGenParameterSpecFactory implements Factory<KeyGenParameterSpec> {
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideKeyGenParameterSpecFactory(DclCommonsModule dclCommonsModule) {
        this.module = dclCommonsModule;
    }

    @Override // javax.inject.Provider
    public KeyGenParameterSpec get() {
        return provideKeyGenParameterSpec(this.module);
    }

    public static DclCommonsModule_ProvideKeyGenParameterSpecFactory create(DclCommonsModule dclCommonsModule) {
        return new DclCommonsModule_ProvideKeyGenParameterSpecFactory(dclCommonsModule);
    }

    public static KeyGenParameterSpec provideKeyGenParameterSpec(DclCommonsModule dclCommonsModule) {
        return (KeyGenParameterSpec) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideKeyGenParameterSpec());
    }
}
