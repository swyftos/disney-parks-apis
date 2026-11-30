package com.disney.wdpro.android.mdx.fragments.my_plans;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class f implements im0.b<e> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.facilityui.manager.k> facetCategoryConfigProvider;
    private final j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final j<com.disney.wdpro.android.mdx.business.my_plan.e> myPlansManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<x> timeProvider;

    public static void a(e eVar, ItineraryCacheApiClient itineraryCacheApiClient) {
        eVar.itineraryCacheApiClient = itineraryCacheApiClient;
    }
}
