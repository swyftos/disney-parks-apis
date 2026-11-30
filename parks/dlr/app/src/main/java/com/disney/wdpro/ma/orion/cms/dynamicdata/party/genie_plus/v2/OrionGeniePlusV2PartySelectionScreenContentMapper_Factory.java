package com.disney.wdpro.ma.orion.cms.dynamicdata.party.genie_plus.v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionGeniePlusV2PartySelectionScreenContentMapper_Factory implements e<OrionGeniePlusV2PartySelectionScreenContentMapper> {
    private final j<MagicAccessDynamicData<OrionRawCmsConfiguration>> configDaoProvider;
    private final j<ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent>> errorBannersMapperProvider;

    private OrionGeniePlusV2PartySelectionScreenContentMapper_Factory(j<ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent>> jVar, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar2) {
        this.errorBannersMapperProvider = jVar;
        this.configDaoProvider = jVar2;
    }

    public static OrionGeniePlusV2PartySelectionScreenContentMapper_Factory create(j<ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent>> jVar, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar2) {
        return new OrionGeniePlusV2PartySelectionScreenContentMapper_Factory(jVar, jVar2);
    }

    public static OrionGeniePlusV2PartySelectionScreenContentMapper newInstance(ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent> modelMapper, MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData) {
        return new OrionGeniePlusV2PartySelectionScreenContentMapper(modelMapper, magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2PartySelectionScreenContentMapper m214get() {
        return newInstance((ModelMapper) this.errorBannersMapperProvider.get(), (MagicAccessDynamicData) this.configDaoProvider.get());
    }
}
