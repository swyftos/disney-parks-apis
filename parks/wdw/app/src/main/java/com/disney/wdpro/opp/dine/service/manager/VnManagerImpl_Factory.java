package com.disney.wdpro.opp.dine.service.manager;

import android.app.Application;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.MobileOrderEnvironment;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import com.google.gson.Gson;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class VnManagerImpl_Factory implements e<VnManagerImpl> {
    private final j<Application> applicationProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<String> destinationCodeProvider;
    private final j<MobileOrderEnvironment> environmentProvider;
    private final j<Gson> gsonProvider;
    private final j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final j<OppCrashHelper> oppCrashHelperProvider;
    private final j<OrderPlatformApiClient> orderPlatformApiClientProvider;

    private VnManagerImpl_Factory(j<Gson> jVar, j<MobileOrderEnvironment> jVar2, j<OrderPlatformApiClient> jVar3, j<MobileOrderLiveConfigurations> jVar4, j<AuthenticationManager> jVar5, j<String> jVar6, j<Application> jVar7, j<OppCrashHelper> jVar8) {
        this.gsonProvider = jVar;
        this.environmentProvider = jVar2;
        this.orderPlatformApiClientProvider = jVar3;
        this.mobileOrderLiveConfigurationsProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.destinationCodeProvider = jVar6;
        this.applicationProvider = jVar7;
        this.oppCrashHelperProvider = jVar8;
    }

    public static VnManagerImpl_Factory create(j<Gson> jVar, j<MobileOrderEnvironment> jVar2, j<OrderPlatformApiClient> jVar3, j<MobileOrderLiveConfigurations> jVar4, j<AuthenticationManager> jVar5, j<String> jVar6, j<Application> jVar7, j<OppCrashHelper> jVar8) {
        return new VnManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static VnManagerImpl newInstance(Gson gson, MobileOrderEnvironment mobileOrderEnvironment, OrderPlatformApiClient orderPlatformApiClient, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, AuthenticationManager authenticationManager, String str, Application application, OppCrashHelper oppCrashHelper) {
        return new VnManagerImpl(gson, mobileOrderEnvironment, orderPlatformApiClient, mobileOrderLiveConfigurations, authenticationManager, str, application, oppCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VnManagerImpl m427get() {
        return newInstance((Gson) this.gsonProvider.get(), (MobileOrderEnvironment) this.environmentProvider.get(), (OrderPlatformApiClient) this.orderPlatformApiClientProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (String) this.destinationCodeProvider.get(), (Application) this.applicationProvider.get(), (OppCrashHelper) this.oppCrashHelperProvider.get());
    }
}
