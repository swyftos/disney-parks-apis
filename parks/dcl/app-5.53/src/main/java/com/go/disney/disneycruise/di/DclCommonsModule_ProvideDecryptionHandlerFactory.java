package com.go.disney.disneycruise.di;

import com.disney.wdpro.commons.security.AESDecryptionHandler;
import com.disney.wdpro.commons.security.DecryptionHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideDecryptionHandlerFactory implements Factory<DecryptionHandler> {
    private final Provider<AESDecryptionHandler> aesDecryptionHandlerProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideDecryptionHandlerFactory(DclCommonsModule dclCommonsModule, Provider<AESDecryptionHandler> provider) {
        this.module = dclCommonsModule;
        this.aesDecryptionHandlerProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DecryptionHandler m1070get() {
        return provideDecryptionHandler(this.module, (AESDecryptionHandler) this.aesDecryptionHandlerProvider.get());
    }

    public static DclCommonsModule_ProvideDecryptionHandlerFactory create(DclCommonsModule dclCommonsModule, Provider<AESDecryptionHandler> provider) {
        return new DclCommonsModule_ProvideDecryptionHandlerFactory(dclCommonsModule, provider);
    }

    public static DecryptionHandler provideDecryptionHandler(DclCommonsModule dclCommonsModule, AESDecryptionHandler aESDecryptionHandler) {
        return (DecryptionHandler) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideDecryptionHandler(aESDecryptionHandler));
    }
}
