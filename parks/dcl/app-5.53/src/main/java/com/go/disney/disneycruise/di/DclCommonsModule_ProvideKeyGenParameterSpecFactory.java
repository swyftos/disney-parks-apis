package com.go.disney.disneycruise.di;

import android.security.keystore.KeyGenParameterSpec;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideKeyGenParameterSpecFactory implements Factory<KeyGenParameterSpec> {
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideKeyGenParameterSpecFactory(DclCommonsModule dclCommonsModule) {
        this.module = dclCommonsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KeyGenParameterSpec m1078get() {
        return provideKeyGenParameterSpec(this.module);
    }

    public static DclCommonsModule_ProvideKeyGenParameterSpecFactory create(DclCommonsModule dclCommonsModule) {
        return new DclCommonsModule_ProvideKeyGenParameterSpecFactory(dclCommonsModule);
    }

    public static KeyGenParameterSpec provideKeyGenParameterSpec(DclCommonsModule dclCommonsModule) {
        return (KeyGenParameterSpec) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideKeyGenParameterSpec());
    }
}
