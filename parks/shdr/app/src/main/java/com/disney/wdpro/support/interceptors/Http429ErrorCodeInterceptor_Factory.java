package com.disney.wdpro.support.interceptors;

import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class Http429ErrorCodeInterceptor_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;

    public Http429ErrorCodeInterceptor_Factory(Provider<ACPUtils> provider) {
        this.acpUtilsProvider = provider;
    }

    public static Http429ErrorCodeInterceptor_Factory create(Provider<ACPUtils> provider) {
        return new Http429ErrorCodeInterceptor_Factory(provider);
    }

    public static Http429ErrorCodeInterceptor newHttp429ErrorCodeInterceptor(ACPUtils aCPUtils) {
        return new Http429ErrorCodeInterceptor(aCPUtils);
    }

    public static Http429ErrorCodeInterceptor provideInstance(Provider<ACPUtils> provider) {
        return new Http429ErrorCodeInterceptor(provider.get());
    }

    @Override // javax.inject.Provider
    public Http429ErrorCodeInterceptor get() {
        return provideInstance(this.acpUtilsProvider);
    }
}
