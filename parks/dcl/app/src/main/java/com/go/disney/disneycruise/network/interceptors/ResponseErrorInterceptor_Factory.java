package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.util.ResponseErrorHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ResponseErrorInterceptor_Factory implements Factory<ResponseErrorInterceptor> {
    private final Provider<ResponseErrorHelper> responseErrorHelperProvider;

    private ResponseErrorInterceptor_Factory(Provider<ResponseErrorHelper> provider) {
        this.responseErrorHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public ResponseErrorInterceptor get() {
        return newInstance(this.responseErrorHelperProvider.get());
    }

    public static ResponseErrorInterceptor_Factory create(Provider<ResponseErrorHelper> provider) {
        return new ResponseErrorInterceptor_Factory(provider);
    }

    public static ResponseErrorInterceptor newInstance(ResponseErrorHelper responseErrorHelper) {
        return new ResponseErrorInterceptor(responseErrorHelper);
    }
}
