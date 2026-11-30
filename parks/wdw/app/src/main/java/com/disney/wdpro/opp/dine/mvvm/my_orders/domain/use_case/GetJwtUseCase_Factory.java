package com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.service.business.UserApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class GetJwtUseCase_Factory implements e<GetJwtUseCase> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileOrderLiveConfigurations> liveConfigurationsProvider;
    private final j<UserApiClient> userApiClientProvider;

    private GetJwtUseCase_Factory(j<UserApiClient> jVar, j<AuthenticationManager> jVar2, j<MobileOrderLiveConfigurations> jVar3) {
        this.userApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.liveConfigurationsProvider = jVar3;
    }

    public static GetJwtUseCase_Factory create(j<UserApiClient> jVar, j<AuthenticationManager> jVar2, j<MobileOrderLiveConfigurations> jVar3) {
        return new GetJwtUseCase_Factory(jVar, jVar2, jVar3);
    }

    public static GetJwtUseCase newInstance(UserApiClient userApiClient, AuthenticationManager authenticationManager, MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        return new GetJwtUseCase(userApiClient, authenticationManager, mobileOrderLiveConfigurations);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetJwtUseCase m241get() {
        return newInstance((UserApiClient) this.userApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MobileOrderLiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
