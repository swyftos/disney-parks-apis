package com.disney.wdpro.park;

import com.disney.wdpro.park.model.TokenModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideTokenModelFactory implements Factory {
    private final ParkLibModule module;

    public ParkLibModule_ProvideTokenModelFactory(ParkLibModule parkLibModule) {
        this.module = parkLibModule;
    }

    public static ParkLibModule_ProvideTokenModelFactory create(ParkLibModule parkLibModule) {
        return new ParkLibModule_ProvideTokenModelFactory(parkLibModule);
    }

    public static TokenModel provideInstance(ParkLibModule parkLibModule) {
        return proxyProvideTokenModel(parkLibModule);
    }

    public static TokenModel proxyProvideTokenModel(ParkLibModule parkLibModule) {
        return (TokenModel) Preconditions.checkNotNull(parkLibModule.provideTokenModel(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public TokenModel get() {
        return provideInstance(this.module);
    }
}
