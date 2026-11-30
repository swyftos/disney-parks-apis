package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionEligibleExperiencesV2ScreenContentMapper_Factory implements e<OrionEligibleExperiencesV2ScreenContentMapper> {
    private final j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2>> loaderMapperProvider;

    private OrionEligibleExperiencesV2ScreenContentMapper_Factory(j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2>> jVar) {
        this.loaderMapperProvider = jVar;
    }

    public static OrionEligibleExperiencesV2ScreenContentMapper_Factory create(j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2>> jVar) {
        return new OrionEligibleExperiencesV2ScreenContentMapper_Factory(jVar);
    }

    public static OrionEligibleExperiencesV2ScreenContentMapper newInstance(ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2> modelMapper) {
        return new OrionEligibleExperiencesV2ScreenContentMapper(modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibleExperiencesV2ScreenContentMapper m224get() {
        return newInstance((ModelMapper) this.loaderMapperProvider.get());
    }
}
