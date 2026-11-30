package com.disney.wdpro.opp.dine.mvvm.commons.repository;

import android.app.Application;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.MobileOrderEnvironment;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient;
import com.google.gson.Gson;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class VnRepositoryImpl_Factory implements e<VnRepositoryImpl> {
    private final j<Application> applicationProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<String> destinationCodeProvider;
    private final j<MobileOrderEnvironment> environmentProvider;
    private final j<Gson> gsonProvider;
    private final j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final j<OrderPlatformApiClient> orderPlatformApiClientProvider;

    private VnRepositoryImpl_Factory(j<Gson> jVar, j<MobileOrderEnvironment> jVar2, j<OrderPlatformApiClient> jVar3, j<MobileOrderLiveConfigurations> jVar4, j<AuthenticationManager> jVar5, j<String> jVar6, j<Application> jVar7) {
        this.gsonProvider = jVar;
        this.environmentProvider = jVar2;
        this.orderPlatformApiClientProvider = jVar3;
        this.mobileOrderLiveConfigurationsProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.destinationCodeProvider = jVar6;
        this.applicationProvider = jVar7;
    }

    public static VnRepositoryImpl_Factory create(j<Gson> jVar, j<MobileOrderEnvironment> jVar2, j<OrderPlatformApiClient> jVar3, j<MobileOrderLiveConfigurations> jVar4, j<AuthenticationManager> jVar5, j<String> jVar6, j<Application> jVar7) {
        return new VnRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static VnRepositoryImpl newInstance(Gson gson, MobileOrderEnvironment mobileOrderEnvironment, OrderPlatformApiClient orderPlatformApiClient, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, AuthenticationManager authenticationManager, String str, Application application) {
        return new VnRepositoryImpl(gson, mobileOrderEnvironment, orderPlatformApiClient, mobileOrderLiveConfigurations, authenticationManager, str, application);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VnRepositoryImpl m87get() {
        return newInstance((Gson) this.gsonProvider.get(), (MobileOrderEnvironment) this.environmentProvider.get(), (OrderPlatformApiClient) this.orderPlatformApiClientProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (String) this.destinationCodeProvider.get(), (Application) this.applicationProvider.get());
    }
}
