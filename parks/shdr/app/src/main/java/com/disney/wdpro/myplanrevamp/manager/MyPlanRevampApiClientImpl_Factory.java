package com.disney.wdpro.myplanrevamp.manager;

import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.myplanrevamp.MyPlanRevampEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampApiClientImpl_Factory implements Factory {
    private final Provider<MyPlanRevampEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;

    public MyPlanRevampApiClientImpl_Factory(Provider<OAuthApiClient> provider, Provider<MyPlanRevampEnvironment> provider2) {
        this.httpApiClientProvider = provider;
        this.environmentProvider = provider2;
    }

    public static MyPlanRevampApiClientImpl_Factory create(Provider<OAuthApiClient> provider, Provider<MyPlanRevampEnvironment> provider2) {
        return new MyPlanRevampApiClientImpl_Factory(provider, provider2);
    }

    public static MyPlanRevampApiClientImpl newMyPlanRevampApiClientImpl(OAuthApiClient oAuthApiClient, MyPlanRevampEnvironment myPlanRevampEnvironment) {
        return new MyPlanRevampApiClientImpl(oAuthApiClient, myPlanRevampEnvironment);
    }

    public static MyPlanRevampApiClientImpl provideInstance(Provider<OAuthApiClient> provider, Provider<MyPlanRevampEnvironment> provider2) {
        return new MyPlanRevampApiClientImpl(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public MyPlanRevampApiClientImpl get() {
        return provideInstance(this.httpApiClientProvider, this.environmentProvider);
    }
}
