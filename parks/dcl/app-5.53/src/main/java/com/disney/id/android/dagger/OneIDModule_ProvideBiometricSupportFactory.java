package com.disney.id.android.dagger;

import com.disney.id.android.BiometricSupport;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class OneIDModule_ProvideBiometricSupportFactory implements Factory<BiometricSupport> {
    private final OneIDModule module;

    public OneIDModule_ProvideBiometricSupportFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    @Override // javax.inject.Provider
    public BiometricSupport get() {
        return provideBiometricSupport(this.module);
    }

    public static OneIDModule_ProvideBiometricSupportFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideBiometricSupportFactory(oneIDModule);
    }

    public static BiometricSupport provideBiometricSupport(OneIDModule oneIDModule) {
        return (BiometricSupport) Preconditions.checkNotNullFromProvides(oneIDModule.provideBiometricSupport());
    }
}
