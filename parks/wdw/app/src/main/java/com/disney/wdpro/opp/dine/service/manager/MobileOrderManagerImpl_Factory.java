package com.disney.wdpro.opp.dine.service.manager;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderApiClient;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderManagerImpl_Factory implements e<MobileOrderManagerImpl> {
    private final j<ArrivalWindowServiceApiClient> arrivalWindowServiceApiClientProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileOrderApiClient> mobileOrderApiClientProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<x> timeProvider;

    private MobileOrderManagerImpl_Factory(j<MobileOrderApiClient> jVar, j<ArrivalWindowServiceApiClient> jVar2, j<AuthenticationManager> jVar3, j<x> jVar4, j<ProfileManager> jVar5) {
        this.mobileOrderApiClientProvider = jVar;
        this.arrivalWindowServiceApiClientProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.timeProvider = jVar4;
        this.profileManagerProvider = jVar5;
    }

    public static MobileOrderManagerImpl_Factory create(j<MobileOrderApiClient> jVar, j<ArrivalWindowServiceApiClient> jVar2, j<AuthenticationManager> jVar3, j<x> jVar4, j<ProfileManager> jVar5) {
        return new MobileOrderManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MobileOrderManagerImpl newInstance(MobileOrderApiClient mobileOrderApiClient, ArrivalWindowServiceApiClient arrivalWindowServiceApiClient, AuthenticationManager authenticationManager, x xVar, ProfileManager profileManager) {
        return new MobileOrderManagerImpl(mobileOrderApiClient, arrivalWindowServiceApiClient, authenticationManager, xVar, profileManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderManagerImpl m422get() {
        return newInstance((MobileOrderApiClient) this.mobileOrderApiClientProvider.get(), (ArrivalWindowServiceApiClient) this.arrivalWindowServiceApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (x) this.timeProvider.get(), (ProfileManager) this.profileManagerProvider.get());
    }
}
