package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.transformers;

import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsScreenConfig;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MAEntitlementGuestDetailsToUiGuestModelMapper_Factory implements e<MAEntitlementGuestDetailsToUiGuestModelMapper> {
    private final j<OrionFlexModsReviewDetailsScreenConfig> screenConfigProvider;

    private MAEntitlementGuestDetailsToUiGuestModelMapper_Factory(j<OrionFlexModsReviewDetailsScreenConfig> jVar) {
        this.screenConfigProvider = jVar;
    }

    public static MAEntitlementGuestDetailsToUiGuestModelMapper_Factory create(j<OrionFlexModsReviewDetailsScreenConfig> jVar) {
        return new MAEntitlementGuestDetailsToUiGuestModelMapper_Factory(jVar);
    }

    public static MAEntitlementGuestDetailsToUiGuestModelMapper newInstance(OrionFlexModsReviewDetailsScreenConfig orionFlexModsReviewDetailsScreenConfig) {
        return new MAEntitlementGuestDetailsToUiGuestModelMapper(orionFlexModsReviewDetailsScreenConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAEntitlementGuestDetailsToUiGuestModelMapper m392get() {
        return newInstance((OrionFlexModsReviewDetailsScreenConfig) this.screenConfigProvider.get());
    }
}
