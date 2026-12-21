package com.disney.cruise.disneycruise.onboard.authentication.di;

import com.go.disney.disneycruise.biometrics.CryptographyManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DclOnBoardAuthenticationModule_ProvideCryptographyManagerFactory implements Factory<CryptographyManager> {
    private final DclOnBoardAuthenticationModule module;

    private DclOnBoardAuthenticationModule_ProvideCryptographyManagerFactory(DclOnBoardAuthenticationModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public CryptographyManager get() {
        return provideCryptographyManager(this.module);
    }

    public static DclOnBoardAuthenticationModule_ProvideCryptographyManagerFactory create(DclOnBoardAuthenticationModule module) {
        return new DclOnBoardAuthenticationModule_ProvideCryptographyManagerFactory(module);
    }

    public static CryptographyManager provideCryptographyManager(DclOnBoardAuthenticationModule instance) {
        return (CryptographyManager) Preconditions.checkNotNullFromProvides(instance.provideCryptographyManager());
    }
}
