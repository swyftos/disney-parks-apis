package com.disney.wdpro.park;

import com.disney.wdpro.park.model.UserInfoData;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideUserInfoDataFactory implements Factory {
    private final ParkLibModule module;

    public ParkLibModule_ProvideUserInfoDataFactory(ParkLibModule parkLibModule) {
        this.module = parkLibModule;
    }

    public static ParkLibModule_ProvideUserInfoDataFactory create(ParkLibModule parkLibModule) {
        return new ParkLibModule_ProvideUserInfoDataFactory(parkLibModule);
    }

    public static UserInfoData provideInstance(ParkLibModule parkLibModule) {
        return proxyProvideUserInfoData(parkLibModule);
    }

    public static UserInfoData proxyProvideUserInfoData(ParkLibModule parkLibModule) {
        return (UserInfoData) Preconditions.checkNotNull(parkLibModule.provideUserInfoData(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public UserInfoData get() {
        return provideInstance(this.module);
    }
}
