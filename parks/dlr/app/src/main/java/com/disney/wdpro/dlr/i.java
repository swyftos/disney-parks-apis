package com.disney.wdpro.dlr;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class i implements tk0.e<h> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> facilityDetailsNavigationProvider;
    private final tk0.j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;

    private i(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar2, tk0.j<LiveConfigurations> jVar3, tk0.j<ItineraryCacheApiClient> jVar4) {
        this.contextProvider = jVar;
        this.facilityDetailsNavigationProvider = jVar2;
        this.liveConfigurationsProvider = jVar3;
        this.itineraryCacheApiClientProvider = jVar4;
    }

    public static i a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar2, tk0.j<LiveConfigurations> jVar3, tk0.j<ItineraryCacheApiClient> jVar4) {
        return new i(jVar, jVar2, jVar3, jVar4);
    }

    public static h c(Context context, com.disney.wdpro.facilityui.fragments.finder.d dVar, LiveConfigurations liveConfigurations, ItineraryCacheApiClient itineraryCacheApiClient) {
        return new h(context, dVar, liveConfigurations, itineraryCacheApiClient);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.facilityui.fragments.finder.d) this.facilityDetailsNavigationProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get());
    }
}
