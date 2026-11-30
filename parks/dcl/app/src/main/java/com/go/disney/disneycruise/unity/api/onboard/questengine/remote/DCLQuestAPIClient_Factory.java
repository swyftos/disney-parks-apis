package com.go.disney.disneycruise.unity.api.onboard.questengine.remote;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLQuestAPIClient_Factory implements Factory<DCLQuestAPIClient> {
    private final Provider<ConfigBaseProxy> configBaseProxyProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private DCLQuestAPIClient_Factory(Provider<ConfigBaseProxy> provider, Provider<RetrofitHelper> provider2, Provider<GuestData> provider3) {
        this.configBaseProxyProvider = provider;
        this.retrofitHelperProvider = provider2;
        this.guestDataProvider = provider3;
    }

    @Override // javax.inject.Provider
    public DCLQuestAPIClient get() {
        return newInstance(this.configBaseProxyProvider.get(), this.retrofitHelperProvider.get(), this.guestDataProvider.get());
    }

    public static DCLQuestAPIClient_Factory create(Provider<ConfigBaseProxy> provider, Provider<RetrofitHelper> provider2, Provider<GuestData> provider3) {
        return new DCLQuestAPIClient_Factory(provider, provider2, provider3);
    }

    public static DCLQuestAPIClient newInstance(ConfigBaseProxy configBaseProxy, RetrofitHelper retrofitHelper, GuestData guestData) {
        return new DCLQuestAPIClient(configBaseProxy, retrofitHelper, guestData);
    }
}
