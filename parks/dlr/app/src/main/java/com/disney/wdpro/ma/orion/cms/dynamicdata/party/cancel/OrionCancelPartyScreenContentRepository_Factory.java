package com.disney.wdpro.ma.orion.cms.dynamicdata.party.cancel;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CancelParty;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionCancelPartyScreenContentRepository_Factory implements e<OrionCancelPartyScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDatasourceProvider;
    private final j<ModelMapper<CancelParty, OrionCancelPartyScreenContent>> screenContentMapperProvider;

    private OrionCancelPartyScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<CancelParty, OrionCancelPartyScreenContent>> jVar2) {
        this.dynamicDataDatasourceProvider = jVar;
        this.screenContentMapperProvider = jVar2;
    }

    public static OrionCancelPartyScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<CancelParty, OrionCancelPartyScreenContent>> jVar2) {
        return new OrionCancelPartyScreenContentRepository_Factory(jVar, jVar2);
    }

    public static OrionCancelPartyScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<CancelParty, OrionCancelPartyScreenContent> modelMapper) {
        return new OrionCancelPartyScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCancelPartyScreenContentRepository m213get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDatasourceProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
