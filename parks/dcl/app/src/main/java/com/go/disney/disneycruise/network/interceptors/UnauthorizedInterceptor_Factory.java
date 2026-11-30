package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.network.UnauthorizedHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class UnauthorizedInterceptor_Factory implements Factory<UnauthorizedInterceptor> {
    private final Provider<UnauthorizedHelper> unauthorizedHelperProvider;

    private UnauthorizedInterceptor_Factory(Provider<UnauthorizedHelper> provider) {
        this.unauthorizedHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public UnauthorizedInterceptor get() {
        return newInstance(this.unauthorizedHelperProvider.get());
    }

    public static UnauthorizedInterceptor_Factory create(Provider<UnauthorizedHelper> provider) {
        return new UnauthorizedInterceptor_Factory(provider);
    }

    public static UnauthorizedInterceptor newInstance(UnauthorizedHelper unauthorizedHelper) {
        return new UnauthorizedInterceptor(unauthorizedHelper);
    }
}
