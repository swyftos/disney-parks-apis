package com.disney.cruise.disneycruise.onboard.authentication.di;

import com.go.disney.disneycruise.biometrics.BiometricsManager;
import com.go.disney.disneycruise.biometrics.CryptographyManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DclOnBoardAuthenticationModule_ProvideBiometricManagerFactory implements Factory<BiometricsManager> {
    private final Provider<CryptographyManager> cryptographyManagerProvider;
    private final DclOnBoardAuthenticationModule module;

    private DclOnBoardAuthenticationModule_ProvideBiometricManagerFactory(DclOnBoardAuthenticationModule module, Provider<CryptographyManager> cryptographyManagerProvider) {
        this.module = module;
        this.cryptographyManagerProvider = cryptographyManagerProvider;
    }

    @Override // javax.inject.Provider
    public BiometricsManager get() {
        return provideBiometricManager(this.module, this.cryptographyManagerProvider.get());
    }

    public static DclOnBoardAuthenticationModule_ProvideBiometricManagerFactory create(DclOnBoardAuthenticationModule module, Provider<CryptographyManager> cryptographyManagerProvider) {
        return new DclOnBoardAuthenticationModule_ProvideBiometricManagerFactory(module, cryptographyManagerProvider);
    }

    public static BiometricsManager provideBiometricManager(DclOnBoardAuthenticationModule instance, CryptographyManager cryptographyManager) {
        return (BiometricsManager) Preconditions.checkNotNullFromProvides(instance.provideBiometricManager(cryptographyManager));
    }
}
