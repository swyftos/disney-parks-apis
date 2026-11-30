package com.disney.wdpro.ma.orion.cms.dynamicdata.hub;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.hub.raw.HubContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionHubScreenContentRepository_Factory implements e<OrionHubScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDatasourceProvider;
    private final j<ModelMapper<HubContent, OrionHubScreenContent>> screenContentMapperProvider;

    private OrionHubScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<HubContent, OrionHubScreenContent>> jVar2) {
        this.dynamicDataDatasourceProvider = jVar;
        this.screenContentMapperProvider = jVar2;
    }

    public static OrionHubScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<HubContent, OrionHubScreenContent>> jVar2) {
        return new OrionHubScreenContentRepository_Factory(jVar, jVar2);
    }

    public static OrionHubScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<HubContent, OrionHubScreenContent> modelMapper) {
        return new OrionHubScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionHubScreenContentRepository m188get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDatasourceProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
