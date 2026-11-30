package com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionConfirmPartyBannerStateFactory_Factory implements e<OrionConfirmPartyBannerStateFactory> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> cmsDynamicDataProvider;

    private OrionConfirmPartyBannerStateFactory_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar) {
        this.cmsDynamicDataProvider = jVar;
    }

    public static OrionConfirmPartyBannerStateFactory_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar) {
        return new OrionConfirmPartyBannerStateFactory_Factory(jVar);
    }

    public static OrionConfirmPartyBannerStateFactory newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        return new OrionConfirmPartyBannerStateFactory(magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionConfirmPartyBannerStateFactory m699get() {
        return newInstance((MagicAccessDynamicData) this.cmsDynamicDataProvider.get());
    }
}
