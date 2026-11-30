package com.disney.wdpro.ma.orion.cms.dynamicdata.dead_end;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PartySelection;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDeadEndScreenContentRepository_Factory implements e<OrionDeadEndScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDatasourceProvider;
    private final j<ModelMapper<PartySelection, OrionPartySelectionScreenContent>> screenContentMapperProvider;

    private OrionDeadEndScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<PartySelection, OrionPartySelectionScreenContent>> jVar2) {
        this.dynamicDataDatasourceProvider = jVar;
        this.screenContentMapperProvider = jVar2;
    }

    public static OrionDeadEndScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<PartySelection, OrionPartySelectionScreenContent>> jVar2) {
        return new OrionDeadEndScreenContentRepository_Factory(jVar, jVar2);
    }

    public static OrionDeadEndScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<PartySelection, OrionPartySelectionScreenContent> modelMapper) {
        return new OrionDeadEndScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDeadEndScreenContentRepository m35get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDatasourceProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
