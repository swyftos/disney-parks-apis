package com.disney.wdpro.mmdp.changetheme.easter;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpEasterStateMachine_Factory implements e<MmdpEasterStateMachine> {
    private final j<MmdpPartySelectionContentRepository> partySelectionContentRepositoryProvider;
    private final j<ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation>> screenVariationMapperProvider;
    private final j<MmdpThemesCache> themesCacheProvider;

    private MmdpEasterStateMachine_Factory(j<MmdpThemesCache> jVar, j<ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation>> jVar2, j<MmdpPartySelectionContentRepository> jVar3) {
        this.themesCacheProvider = jVar;
        this.screenVariationMapperProvider = jVar2;
        this.partySelectionContentRepositoryProvider = jVar3;
    }

    public static MmdpEasterStateMachine_Factory create(j<MmdpThemesCache> jVar, j<ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation>> jVar2, j<MmdpPartySelectionContentRepository> jVar3) {
        return new MmdpEasterStateMachine_Factory(jVar, jVar2, jVar3);
    }

    public static MmdpEasterStateMachine newInstance(MmdpThemesCache mmdpThemesCache, ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation> modelMapper, MmdpPartySelectionContentRepository mmdpPartySelectionContentRepository) {
        return new MmdpEasterStateMachine(mmdpThemesCache, modelMapper, mmdpPartySelectionContentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpEasterStateMachine m33get() {
        return newInstance((MmdpThemesCache) this.themesCacheProvider.get(), (ModelMapper) this.screenVariationMapperProvider.get(), (MmdpPartySelectionContentRepository) this.partySelectionContentRepositoryProvider.get());
    }
}
