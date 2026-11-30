package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class UniversalCheckoutDataManagerImpl_Factory implements e<UniversalCheckoutDataManagerImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<CommerceHybridEnvironment> environmentProvider;
    private final j<ItineraryApiClient> itineraryApiClientProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<UserApiClient> userApiClientProvider;

    private UniversalCheckoutDataManagerImpl_Factory(j<ItineraryApiClient> jVar, j<UserApiClient> jVar2, j<ProfileManager> jVar3, j<AuthenticationManager> jVar4, j<CommerceHybridEnvironment> jVar5, j<o> jVar6) {
        this.itineraryApiClientProvider = jVar;
        this.userApiClientProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.environmentProvider = jVar5;
        this.crashHelperProvider = jVar6;
    }

    public static UniversalCheckoutDataManagerImpl_Factory create(j<ItineraryApiClient> jVar, j<UserApiClient> jVar2, j<ProfileManager> jVar3, j<AuthenticationManager> jVar4, j<CommerceHybridEnvironment> jVar5, j<o> jVar6) {
        return new UniversalCheckoutDataManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static UniversalCheckoutDataManagerImpl newInstance(ItineraryApiClient itineraryApiClient, UserApiClient userApiClient, ProfileManager profileManager, AuthenticationManager authenticationManager, CommerceHybridEnvironment commerceHybridEnvironment, o oVar) {
        return new UniversalCheckoutDataManagerImpl(itineraryApiClient, userApiClient, profileManager, authenticationManager, commerceHybridEnvironment, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UniversalCheckoutDataManagerImpl m35get() {
        return newInstance((ItineraryApiClient) this.itineraryApiClientProvider.get(), (UserApiClient) this.userApiClientProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (CommerceHybridEnvironment) this.environmentProvider.get(), (o) this.crashHelperProvider.get());
    }
}
