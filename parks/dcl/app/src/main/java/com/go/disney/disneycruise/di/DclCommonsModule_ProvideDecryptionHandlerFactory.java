package com.go.disney.disneycruise.di;

import com.disney.wdpro.commons.security.AESDecryptionHandler;
import com.disney.wdpro.commons.security.DecryptionHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideDecryptionHandlerFactory implements Factory<DecryptionHandler> {
    private final Provider<AESDecryptionHandler> aesDecryptionHandlerProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideDecryptionHandlerFactory(DclCommonsModule dclCommonsModule, Provider<AESDecryptionHandler> provider) {
        this.module = dclCommonsModule;
        this.aesDecryptionHandlerProvider = provider;
    }

    @Override // javax.inject.Provider
    public DecryptionHandler get() {
        return provideDecryptionHandler(this.module, this.aesDecryptionHandlerProvider.get());
    }

    public static DclCommonsModule_ProvideDecryptionHandlerFactory create(DclCommonsModule dclCommonsModule, Provider<AESDecryptionHandler> provider) {
        return new DclCommonsModule_ProvideDecryptionHandlerFactory(dclCommonsModule, provider);
    }

    public static DecryptionHandler provideDecryptionHandler(DclCommonsModule dclCommonsModule, AESDecryptionHandler aESDecryptionHandler) {
        return (DecryptionHandler) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideDecryptionHandler(aESDecryptionHandler));
    }
}
