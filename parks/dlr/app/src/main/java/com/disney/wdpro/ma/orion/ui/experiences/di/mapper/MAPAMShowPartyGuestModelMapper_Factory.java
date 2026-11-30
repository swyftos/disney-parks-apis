package com.disney.wdpro.ma.orion.ui.experiences.di.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionDefaultImageAssetHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MAPAMShowPartyGuestModelMapper_Factory implements e<MAPAMShowPartyGuestModelMapper> {
    private final j<OrionDefaultImageAssetHelper> assetHelperProvider;

    private MAPAMShowPartyGuestModelMapper_Factory(j<OrionDefaultImageAssetHelper> jVar) {
        this.assetHelperProvider = jVar;
    }

    public static MAPAMShowPartyGuestModelMapper_Factory create(j<OrionDefaultImageAssetHelper> jVar) {
        return new MAPAMShowPartyGuestModelMapper_Factory(jVar);
    }

    public static MAPAMShowPartyGuestModelMapper newInstance(OrionDefaultImageAssetHelper orionDefaultImageAssetHelper) {
        return new MAPAMShowPartyGuestModelMapper(orionDefaultImageAssetHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPAMShowPartyGuestModelMapper m288get() {
        return newInstance((OrionDefaultImageAssetHelper) this.assetHelperProvider.get());
    }
}
