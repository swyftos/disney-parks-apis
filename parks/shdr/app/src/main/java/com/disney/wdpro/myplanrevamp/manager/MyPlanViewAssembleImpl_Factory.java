package com.disney.wdpro.myplanrevamp.manager;

import android.content.Context;
import com.disney.wdpro.commons.environment.BaseEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanViewAssembleImpl_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Context> contextProvider;
    private final Provider<BaseEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;

    public MyPlanViewAssembleImpl_Factory(Provider<OAuthApiClient> provider, Provider<BaseEnvironment> provider2, Provider<Context> provider3, Provider<ACPUtils> provider4) {
        this.httpApiClientProvider = provider;
        this.environmentProvider = provider2;
        this.contextProvider = provider3;
        this.acpUtilsProvider = provider4;
    }

    public static MyPlanViewAssembleImpl_Factory create(Provider<OAuthApiClient> provider, Provider<BaseEnvironment> provider2, Provider<Context> provider3, Provider<ACPUtils> provider4) {
        return new MyPlanViewAssembleImpl_Factory(provider, provider2, provider3, provider4);
    }

    public static MyPlanViewAssembleImpl newMyPlanViewAssembleImpl(OAuthApiClient oAuthApiClient, BaseEnvironment baseEnvironment, Context context, ACPUtils aCPUtils) {
        return new MyPlanViewAssembleImpl(oAuthApiClient, baseEnvironment, context, aCPUtils);
    }

    public static MyPlanViewAssembleImpl provideInstance(Provider<OAuthApiClient> provider, Provider<BaseEnvironment> provider2, Provider<Context> provider3, Provider<ACPUtils> provider4) {
        return new MyPlanViewAssembleImpl(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public MyPlanViewAssembleImpl get() {
        return provideInstance(this.httpApiClientProvider, this.environmentProvider, this.contextProvider, this.acpUtilsProvider);
    }
}
