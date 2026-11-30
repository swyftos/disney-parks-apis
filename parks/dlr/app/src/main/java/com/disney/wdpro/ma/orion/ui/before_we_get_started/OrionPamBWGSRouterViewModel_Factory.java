package com.disney.wdpro.ma.orion.ui.before_we_get_started;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.before_we_get_started.helper.OrionBeforeWeGetStartedHelper;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepository;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamBWGSRouterViewModel_Factory implements e<OrionPamBWGSRouterViewModel> {
    private final j<o> crashHelperProvider;
    private final j<OrionErrorMessageContentRepository> errorMessageContentRepositoryProvider;
    private final j<OrionBeforeWeGetStartedHelper> helperProvider;
    private final j<MAItinerary> maItineraryProvider;

    private OrionPamBWGSRouterViewModel_Factory(j<OrionBeforeWeGetStartedHelper> jVar, j<MAItinerary> jVar2, j<o> jVar3, j<OrionErrorMessageContentRepository> jVar4) {
        this.helperProvider = jVar;
        this.maItineraryProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.errorMessageContentRepositoryProvider = jVar4;
    }

    public static OrionPamBWGSRouterViewModel_Factory create(j<OrionBeforeWeGetStartedHelper> jVar, j<MAItinerary> jVar2, j<o> jVar3, j<OrionErrorMessageContentRepository> jVar4) {
        return new OrionPamBWGSRouterViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionPamBWGSRouterViewModel newInstance(OrionBeforeWeGetStartedHelper orionBeforeWeGetStartedHelper, MAItinerary mAItinerary, o oVar, OrionErrorMessageContentRepository orionErrorMessageContentRepository) {
        return new OrionPamBWGSRouterViewModel(orionBeforeWeGetStartedHelper, mAItinerary, oVar, orionErrorMessageContentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamBWGSRouterViewModel m0get() {
        return newInstance((OrionBeforeWeGetStartedHelper) this.helperProvider.get(), (MAItinerary) this.maItineraryProvider.get(), (o) this.crashHelperProvider.get(), (OrionErrorMessageContentRepository) this.errorMessageContentRepositoryProvider.get());
    }
}
