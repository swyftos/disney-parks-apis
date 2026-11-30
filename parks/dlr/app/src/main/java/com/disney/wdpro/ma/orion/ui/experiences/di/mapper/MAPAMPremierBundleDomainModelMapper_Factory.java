package com.disney.wdpro.ma.orion.ui.experiences.di.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionDefaultImageAssetHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MAPAMPremierBundleDomainModelMapper_Factory implements e<MAPAMPremierBundleDomainModelMapper> {
    private final j<OrionDefaultImageAssetHelper> assetHelperProvider;
    private final j<MAPAMJamModifiableGuestModelMapper> mapJamModifiableGuestModelMapperProvider;
    private final j<MAPAMShowPartyGuestModelMapper> mapShowPartyGuestModelMapperProvider;

    private MAPAMPremierBundleDomainModelMapper_Factory(j<OrionDefaultImageAssetHelper> jVar, j<MAPAMJamModifiableGuestModelMapper> jVar2, j<MAPAMShowPartyGuestModelMapper> jVar3) {
        this.assetHelperProvider = jVar;
        this.mapJamModifiableGuestModelMapperProvider = jVar2;
        this.mapShowPartyGuestModelMapperProvider = jVar3;
    }

    public static MAPAMPremierBundleDomainModelMapper_Factory create(j<OrionDefaultImageAssetHelper> jVar, j<MAPAMJamModifiableGuestModelMapper> jVar2, j<MAPAMShowPartyGuestModelMapper> jVar3) {
        return new MAPAMPremierBundleDomainModelMapper_Factory(jVar, jVar2, jVar3);
    }

    public static MAPAMPremierBundleDomainModelMapper newInstance(OrionDefaultImageAssetHelper orionDefaultImageAssetHelper, MAPAMJamModifiableGuestModelMapper mAPAMJamModifiableGuestModelMapper, MAPAMShowPartyGuestModelMapper mAPAMShowPartyGuestModelMapper) {
        return new MAPAMPremierBundleDomainModelMapper(orionDefaultImageAssetHelper, mAPAMJamModifiableGuestModelMapper, mAPAMShowPartyGuestModelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPAMPremierBundleDomainModelMapper m286get() {
        return newInstance((OrionDefaultImageAssetHelper) this.assetHelperProvider.get(), (MAPAMJamModifiableGuestModelMapper) this.mapJamModifiableGuestModelMapperProvider.get(), (MAPAMShowPartyGuestModelMapper) this.mapShowPartyGuestModelMapperProvider.get());
    }
}
