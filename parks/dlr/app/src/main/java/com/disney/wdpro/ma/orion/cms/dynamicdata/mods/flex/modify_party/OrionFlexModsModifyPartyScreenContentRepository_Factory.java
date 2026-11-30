package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_party;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionFlexModsModifyPartyRawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionFlexModsModifyPartyScreenContentRepository_Factory implements e<OrionFlexModsModifyPartyScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDatasourceProvider;
    private final j<ModelMapper<OrionFlexModsModifyPartyRawContent, OrionFlexModsModifyPartyScreenContent>> screenContentMapperProvider;

    private OrionFlexModsModifyPartyScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<OrionFlexModsModifyPartyRawContent, OrionFlexModsModifyPartyScreenContent>> jVar2) {
        this.dynamicDataDatasourceProvider = jVar;
        this.screenContentMapperProvider = jVar2;
    }

    public static OrionFlexModsModifyPartyScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<OrionFlexModsModifyPartyRawContent, OrionFlexModsModifyPartyScreenContent>> jVar2) {
        return new OrionFlexModsModifyPartyScreenContentRepository_Factory(jVar, jVar2);
    }

    public static OrionFlexModsModifyPartyScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<OrionFlexModsModifyPartyRawContent, OrionFlexModsModifyPartyScreenContent> modelMapper) {
        return new OrionFlexModsModifyPartyScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsModifyPartyScreenContentRepository m201get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDatasourceProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
