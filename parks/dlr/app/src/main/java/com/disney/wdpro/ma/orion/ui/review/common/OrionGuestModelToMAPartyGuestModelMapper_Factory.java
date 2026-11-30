package com.disney.wdpro.ma.orion.ui.review.common;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGuestModelToMAPartyGuestModelMapper_Factory implements e<OrionGuestModelToMAPartyGuestModelMapper> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataProvider;

    private OrionGuestModelToMAPartyGuestModelMapper_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar) {
        this.dynamicDataProvider = jVar;
    }

    public static OrionGuestModelToMAPartyGuestModelMapper_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar) {
        return new OrionGuestModelToMAPartyGuestModelMapper_Factory(jVar);
    }

    public static OrionGuestModelToMAPartyGuestModelMapper newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        return new OrionGuestModelToMAPartyGuestModelMapper(magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestModelToMAPartyGuestModelMapper m810get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
