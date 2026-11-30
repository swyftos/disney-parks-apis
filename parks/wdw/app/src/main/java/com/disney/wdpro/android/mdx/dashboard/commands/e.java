package com.disney.wdpro.android.mdx.dashboard.commands;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformerUtils;
import com.disney.wdpro.park.dashboard.sources.q0;
import jm0.j;

/* JADX INFO: loaded from: classes32.dex */
public final class e implements jm0.e<d> {
    private final j<AccessManager> accessManagerProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final j<ItineraryItemTransformerUtils> itineraryItemTransformerUtilsProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<ReservationRetriever> reservationRetrieverProvider;
    private final j<x> timeProvider;
    private final j<q0> translateUIItineraryToNextPlanProvider;

    private e(j<AuthenticationManager> jVar, j<x> jVar2, j<ItineraryItemTransformerUtils> jVar3, j<ReservationRetriever> jVar4, j<q0> jVar5, j<ItineraryCacheApiClient> jVar6, j<AccessManager> jVar7, j<ProfileUserInfoManager> jVar8) {
        this.authenticationManagerProvider = jVar;
        this.timeProvider = jVar2;
        this.itineraryItemTransformerUtilsProvider = jVar3;
        this.reservationRetrieverProvider = jVar4;
        this.translateUIItineraryToNextPlanProvider = jVar5;
        this.itineraryCacheApiClientProvider = jVar6;
        this.accessManagerProvider = jVar7;
        this.profileUserInfoManagerProvider = jVar8;
    }

    public static e a(j<AuthenticationManager> jVar, j<x> jVar2, j<ItineraryItemTransformerUtils> jVar3, j<ReservationRetriever> jVar4, j<q0> jVar5, j<ItineraryCacheApiClient> jVar6, j<AccessManager> jVar7, j<ProfileUserInfoManager> jVar8) {
        return new e(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static d c(AuthenticationManager authenticationManager, x xVar, ItineraryItemTransformerUtils itineraryItemTransformerUtils, ReservationRetriever reservationRetriever, q0 q0Var, ItineraryCacheApiClient itineraryCacheApiClient, AccessManager accessManager, ProfileUserInfoManager profileUserInfoManager) {
        return new d(authenticationManager, xVar, itineraryItemTransformerUtils, reservationRetriever, q0Var, itineraryCacheApiClient, accessManager, profileUserInfoManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((AuthenticationManager) this.authenticationManagerProvider.get(), (x) this.timeProvider.get(), (ItineraryItemTransformerUtils) this.itineraryItemTransformerUtilsProvider.get(), (ReservationRetriever) this.reservationRetrieverProvider.get(), (q0) this.translateUIItineraryToNextPlanProvider.get(), (ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get(), (AccessManager) this.accessManagerProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get());
    }
}
