package com.disney.wdpro.ma.orion.ui.pricing_segments.mapper;

import com.disney.wdpro.ma.orion.ui.common.transformers.OrionDomainGuestModelToUiGuestModelMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionListOfSegmentsToMAPricingSegmentsNavDataMapper_Factory implements e<OrionListOfSegmentsToMAPricingSegmentsNavDataMapper> {
    private final j<OrionDomainGuestModelToUiGuestModelMapper> orionGuestModelMapperProvider;

    private OrionListOfSegmentsToMAPricingSegmentsNavDataMapper_Factory(j<OrionDomainGuestModelToUiGuestModelMapper> jVar) {
        this.orionGuestModelMapperProvider = jVar;
    }

    public static OrionListOfSegmentsToMAPricingSegmentsNavDataMapper_Factory create(j<OrionDomainGuestModelToUiGuestModelMapper> jVar) {
        return new OrionListOfSegmentsToMAPricingSegmentsNavDataMapper_Factory(jVar);
    }

    public static OrionListOfSegmentsToMAPricingSegmentsNavDataMapper newInstance(OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper) {
        return new OrionListOfSegmentsToMAPricingSegmentsNavDataMapper(orionDomainGuestModelToUiGuestModelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionListOfSegmentsToMAPricingSegmentsNavDataMapper m734get() {
        return newInstance((OrionDomainGuestModelToUiGuestModelMapper) this.orionGuestModelMapperProvider.get());
    }
}
