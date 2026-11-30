package com.disney.wdpro.ma.orion.ui.common.transformers;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSegmentToMAPricingSegmentsSectionDataMapper_Factory implements e<OrionSegmentToMAPricingSegmentsSectionDataMapper> {
    private final j<OrionDomainGuestModelToUiGuestModelMapper> guestMapperProvider;

    private OrionSegmentToMAPricingSegmentsSectionDataMapper_Factory(j<OrionDomainGuestModelToUiGuestModelMapper> jVar) {
        this.guestMapperProvider = jVar;
    }

    public static OrionSegmentToMAPricingSegmentsSectionDataMapper_Factory create(j<OrionDomainGuestModelToUiGuestModelMapper> jVar) {
        return new OrionSegmentToMAPricingSegmentsSectionDataMapper_Factory(jVar);
    }

    public static OrionSegmentToMAPricingSegmentsSectionDataMapper newInstance(OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper) {
        return new OrionSegmentToMAPricingSegmentsSectionDataMapper(orionDomainGuestModelToUiGuestModelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSegmentToMAPricingSegmentsSectionDataMapper m57get() {
        return newInstance((OrionDomainGuestModelToUiGuestModelMapper) this.guestMapperProvider.get());
    }
}
