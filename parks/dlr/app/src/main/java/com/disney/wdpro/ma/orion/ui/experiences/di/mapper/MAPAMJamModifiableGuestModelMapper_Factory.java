package com.disney.wdpro.ma.orion.ui.experiences.di.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionDefaultImageAssetHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MAPAMJamModifiableGuestModelMapper_Factory implements e<MAPAMJamModifiableGuestModelMapper> {
    private final j<OrionDefaultImageAssetHelper> assetHelperProvider;

    private MAPAMJamModifiableGuestModelMapper_Factory(j<OrionDefaultImageAssetHelper> jVar) {
        this.assetHelperProvider = jVar;
    }

    public static MAPAMJamModifiableGuestModelMapper_Factory create(j<OrionDefaultImageAssetHelper> jVar) {
        return new MAPAMJamModifiableGuestModelMapper_Factory(jVar);
    }

    public static MAPAMJamModifiableGuestModelMapper newInstance(OrionDefaultImageAssetHelper orionDefaultImageAssetHelper) {
        return new MAPAMJamModifiableGuestModelMapper(orionDefaultImageAssetHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPAMJamModifiableGuestModelMapper m285get() {
        return newInstance((OrionDefaultImageAssetHelper) this.assetHelperProvider.get());
    }
}
