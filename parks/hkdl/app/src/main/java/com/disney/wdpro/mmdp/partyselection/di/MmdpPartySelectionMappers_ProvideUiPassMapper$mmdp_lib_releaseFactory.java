package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.mapper.MmdpMmdpDigitalPassInformationToPassUiModelMapper;
import com.disney.wdpro.mmdp.common.model.MmdpUiPass;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPartySelectionMappers_ProvideUiPassMapper$mmdp_lib_releaseFactory implements e<ModelMapper<MmdpDigitalPassInformation, MmdpUiPass>> {
    private final j<MmdpMmdpDigitalPassInformationToPassUiModelMapper> mapperProvider;
    private final MmdpPartySelectionMappers module;

    private MmdpPartySelectionMappers_ProvideUiPassMapper$mmdp_lib_releaseFactory(MmdpPartySelectionMappers mmdpPartySelectionMappers, j<MmdpMmdpDigitalPassInformationToPassUiModelMapper> jVar) {
        this.module = mmdpPartySelectionMappers;
        this.mapperProvider = jVar;
    }

    public static MmdpPartySelectionMappers_ProvideUiPassMapper$mmdp_lib_releaseFactory create(MmdpPartySelectionMappers mmdpPartySelectionMappers, j<MmdpMmdpDigitalPassInformationToPassUiModelMapper> jVar) {
        return new MmdpPartySelectionMappers_ProvideUiPassMapper$mmdp_lib_releaseFactory(mmdpPartySelectionMappers, jVar);
    }

    public static ModelMapper<MmdpDigitalPassInformation, MmdpUiPass> provideUiPassMapper$mmdp_lib_release(MmdpPartySelectionMappers mmdpPartySelectionMappers, MmdpMmdpDigitalPassInformationToPassUiModelMapper mmdpMmdpDigitalPassInformationToPassUiModelMapper) {
        return (ModelMapper) i.e(mmdpPartySelectionMappers.provideUiPassMapper$mmdp_lib_release(mmdpMmdpDigitalPassInformationToPassUiModelMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<MmdpDigitalPassInformation, MmdpUiPass> m278get() {
        return provideUiPassMapper$mmdp_lib_release(this.module, (MmdpMmdpDigitalPassInformationToPassUiModelMapper) this.mapperProvider.get());
    }
}
