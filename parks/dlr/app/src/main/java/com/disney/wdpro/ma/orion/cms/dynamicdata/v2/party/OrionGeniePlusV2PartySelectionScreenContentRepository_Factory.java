package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.party;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionGeniePlusV2PartySelectionScreenContentRepository_Factory implements e<OrionGeniePlusV2PartySelectionScreenContentRepository> {
    private final j<OrionGeniePlusV2PartySelectionScreenContentMapper> contentMapperProvider;
    private final j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> dynamicDataDaoProvider;

    private OrionGeniePlusV2PartySelectionScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<OrionGeniePlusV2PartySelectionScreenContentMapper> jVar2) {
        this.dynamicDataDaoProvider = jVar;
        this.contentMapperProvider = jVar2;
    }

    public static OrionGeniePlusV2PartySelectionScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<OrionGeniePlusV2PartySelectionScreenContentMapper> jVar2) {
        return new OrionGeniePlusV2PartySelectionScreenContentRepository_Factory(jVar, jVar2);
    }

    public static OrionGeniePlusV2PartySelectionScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, OrionGeniePlusV2PartySelectionScreenContentMapper orionGeniePlusV2PartySelectionScreenContentMapper) {
        return new OrionGeniePlusV2PartySelectionScreenContentRepository(magicAccessDynamicData, orionGeniePlusV2PartySelectionScreenContentMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2PartySelectionScreenContentRepository m252get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (OrionGeniePlusV2PartySelectionScreenContentMapper) this.contentMapperProvider.get());
    }
}
