package com.disney.wdpro.ma.orion.ui.experiences.di.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionDefaultImageAssetHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MAPAMPurchasedBundleDomainMapper_Factory implements e<MAPAMPurchasedBundleDomainMapper> {
    private final j<OrionDefaultImageAssetHelper> assetHelperProvider;
    private final j<MAPAMJamModifiableGuestModelMapper> mapJamModifiableGuestModelMapperProvider;

    private MAPAMPurchasedBundleDomainMapper_Factory(j<OrionDefaultImageAssetHelper> jVar, j<MAPAMJamModifiableGuestModelMapper> jVar2) {
        this.assetHelperProvider = jVar;
        this.mapJamModifiableGuestModelMapperProvider = jVar2;
    }

    public static MAPAMPurchasedBundleDomainMapper_Factory create(j<OrionDefaultImageAssetHelper> jVar, j<MAPAMJamModifiableGuestModelMapper> jVar2) {
        return new MAPAMPurchasedBundleDomainMapper_Factory(jVar, jVar2);
    }

    public static MAPAMPurchasedBundleDomainMapper newInstance(OrionDefaultImageAssetHelper orionDefaultImageAssetHelper, MAPAMJamModifiableGuestModelMapper mAPAMJamModifiableGuestModelMapper) {
        return new MAPAMPurchasedBundleDomainMapper(orionDefaultImageAssetHelper, mAPAMJamModifiableGuestModelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPAMPurchasedBundleDomainMapper m287get() {
        return newInstance((OrionDefaultImageAssetHelper) this.assetHelperProvider.get(), (MAPAMJamModifiableGuestModelMapper) this.mapJamModifiableGuestModelMapperProvider.get());
    }
}
