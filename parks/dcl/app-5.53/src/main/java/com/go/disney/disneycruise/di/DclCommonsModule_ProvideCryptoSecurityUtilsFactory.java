package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtilsImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideCryptoSecurityUtilsFactory implements Factory<CryptoSecurityUtils> {
    private final Provider<CryptoSecurityUtilsImpl> cryptoSecurityUtilsProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideCryptoSecurityUtilsFactory(DclCommonsModule dclCommonsModule, Provider<CryptoSecurityUtilsImpl> provider) {
        this.module = dclCommonsModule;
        this.cryptoSecurityUtilsProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CryptoSecurityUtils m1066get() {
        return provideCryptoSecurityUtils(this.module, (CryptoSecurityUtilsImpl) this.cryptoSecurityUtilsProvider.get());
    }

    public static DclCommonsModule_ProvideCryptoSecurityUtilsFactory create(DclCommonsModule dclCommonsModule, Provider<CryptoSecurityUtilsImpl> provider) {
        return new DclCommonsModule_ProvideCryptoSecurityUtilsFactory(dclCommonsModule, provider);
    }

    public static CryptoSecurityUtils provideCryptoSecurityUtils(DclCommonsModule dclCommonsModule, CryptoSecurityUtilsImpl cryptoSecurityUtilsImpl) {
        return (CryptoSecurityUtils) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideCryptoSecurityUtils(cryptoSecurityUtilsImpl));
    }
}
