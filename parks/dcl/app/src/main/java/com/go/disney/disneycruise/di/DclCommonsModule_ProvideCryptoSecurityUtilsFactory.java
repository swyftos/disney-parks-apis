package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtilsImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideCryptoSecurityUtilsFactory implements Factory<CryptoSecurityUtils> {
    private final Provider<CryptoSecurityUtilsImpl> cryptoSecurityUtilsProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideCryptoSecurityUtilsFactory(DclCommonsModule dclCommonsModule, Provider<CryptoSecurityUtilsImpl> provider) {
        this.module = dclCommonsModule;
        this.cryptoSecurityUtilsProvider = provider;
    }

    @Override // javax.inject.Provider
    public CryptoSecurityUtils get() {
        return provideCryptoSecurityUtils(this.module, this.cryptoSecurityUtilsProvider.get());
    }

    public static DclCommonsModule_ProvideCryptoSecurityUtilsFactory create(DclCommonsModule dclCommonsModule, Provider<CryptoSecurityUtilsImpl> provider) {
        return new DclCommonsModule_ProvideCryptoSecurityUtilsFactory(dclCommonsModule, provider);
    }

    public static CryptoSecurityUtils provideCryptoSecurityUtils(DclCommonsModule dclCommonsModule, CryptoSecurityUtilsImpl cryptoSecurityUtilsImpl) {
        return (CryptoSecurityUtils) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideCryptoSecurityUtils(cryptoSecurityUtilsImpl));
    }
}
