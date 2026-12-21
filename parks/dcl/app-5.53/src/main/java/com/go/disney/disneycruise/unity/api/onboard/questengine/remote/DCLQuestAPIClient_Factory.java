package com.go.disney.disneycruise.unity.api.onboard.questengine.remote;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLQuestAPIClient_Factory implements Factory<DCLQuestAPIClient> {
    private final Provider<ConfigBaseProxy> configBaseProxyProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private DCLQuestAPIClient_Factory(Provider<ConfigBaseProxy> provider, Provider<RetrofitHelper> provider2, Provider<GuestData> provider3) {
        this.configBaseProxyProvider = provider;
        this.retrofitHelperProvider = provider2;
        this.guestDataProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DCLQuestAPIClient m1695get() {
        return newInstance((ConfigBaseProxy) this.configBaseProxyProvider.get(), (RetrofitHelper) this.retrofitHelperProvider.get(), (GuestData) this.guestDataProvider.get());
    }

    public static DCLQuestAPIClient_Factory create(Provider<ConfigBaseProxy> provider, Provider<RetrofitHelper> provider2, Provider<GuestData> provider3) {
        return new DCLQuestAPIClient_Factory(provider, provider2, provider3);
    }

    public static DCLQuestAPIClient newInstance(ConfigBaseProxy configBaseProxy, RetrofitHelper retrofitHelper, GuestData guestData) {
        return new DCLQuestAPIClient(configBaseProxy, retrofitHelper, guestData);
    }
}
