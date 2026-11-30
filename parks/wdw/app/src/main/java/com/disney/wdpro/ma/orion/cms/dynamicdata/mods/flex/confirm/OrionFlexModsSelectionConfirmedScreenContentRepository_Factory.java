package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.confirm;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionModifyFlexRawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionFlexModsSelectionConfirmedScreenContentRepository_Factory implements e<OrionFlexModsSelectionConfirmedScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent>> mapperProvider;

    private OrionFlexModsSelectionConfirmedScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent>> jVar2) {
        this.dynamicDataDaoProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static OrionFlexModsSelectionConfirmedScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent>> jVar2) {
        return new OrionFlexModsSelectionConfirmedScreenContentRepository_Factory(jVar, jVar2);
    }

    public static OrionFlexModsSelectionConfirmedScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent> modelMapper) {
        return new OrionFlexModsSelectionConfirmedScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsSelectionConfirmedScreenContentRepository m195get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
