package com.disney.wdpro.mmdp.di.header;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository;
import com.disney.wdpro.mmdp.partyselection.mapper.MmdpScreenVariationMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpActivityModule_ProvideScreenVariationMapper$mmdp_lib_releaseFactory implements e<ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation>> {
    private final MmdpActivityModule module;
    private final j<MmdpScreenVariationMapper> screenVariationMapperProvider;

    private MmdpActivityModule_ProvideScreenVariationMapper$mmdp_lib_releaseFactory(MmdpActivityModule mmdpActivityModule, j<MmdpScreenVariationMapper> jVar) {
        this.module = mmdpActivityModule;
        this.screenVariationMapperProvider = jVar;
    }

    public static MmdpActivityModule_ProvideScreenVariationMapper$mmdp_lib_releaseFactory create(MmdpActivityModule mmdpActivityModule, j<MmdpScreenVariationMapper> jVar) {
        return new MmdpActivityModule_ProvideScreenVariationMapper$mmdp_lib_releaseFactory(mmdpActivityModule, jVar);
    }

    public static ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation> provideScreenVariationMapper$mmdp_lib_release(MmdpActivityModule mmdpActivityModule, MmdpScreenVariationMapper mmdpScreenVariationMapper) {
        return (ModelMapper) i.e(mmdpActivityModule.provideScreenVariationMapper$mmdp_lib_release(mmdpScreenVariationMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation> m182get() {
        return provideScreenVariationMapper$mmdp_lib_release(this.module, (MmdpScreenVariationMapper) this.screenVariationMapperProvider.get());
    }
}
