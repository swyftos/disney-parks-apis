package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.mapper.MmdpPassUiModelToDigitalPassInformationMapper;
import com.disney.wdpro.mmdp.common.model.MmdpUiPass;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPartySelectionMappers_ProvideUiPassToMmdpDigitalPassInformationMapper$mmdp_lib_releaseFactory implements e<ModelMapper<MmdpUiPass, MmdpDigitalPassInformation>> {
    private final j<MmdpPassUiModelToDigitalPassInformationMapper> mapperProvider;
    private final MmdpPartySelectionMappers module;

    private MmdpPartySelectionMappers_ProvideUiPassToMmdpDigitalPassInformationMapper$mmdp_lib_releaseFactory(MmdpPartySelectionMappers mmdpPartySelectionMappers, j<MmdpPassUiModelToDigitalPassInformationMapper> jVar) {
        this.module = mmdpPartySelectionMappers;
        this.mapperProvider = jVar;
    }

    public static MmdpPartySelectionMappers_ProvideUiPassToMmdpDigitalPassInformationMapper$mmdp_lib_releaseFactory create(MmdpPartySelectionMappers mmdpPartySelectionMappers, j<MmdpPassUiModelToDigitalPassInformationMapper> jVar) {
        return new MmdpPartySelectionMappers_ProvideUiPassToMmdpDigitalPassInformationMapper$mmdp_lib_releaseFactory(mmdpPartySelectionMappers, jVar);
    }

    public static ModelMapper<MmdpUiPass, MmdpDigitalPassInformation> provideUiPassToMmdpDigitalPassInformationMapper$mmdp_lib_release(MmdpPartySelectionMappers mmdpPartySelectionMappers, MmdpPassUiModelToDigitalPassInformationMapper mmdpPassUiModelToDigitalPassInformationMapper) {
        return (ModelMapper) i.e(mmdpPartySelectionMappers.provideUiPassToMmdpDigitalPassInformationMapper$mmdp_lib_release(mmdpPassUiModelToDigitalPassInformationMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<MmdpUiPass, MmdpDigitalPassInformation> m279get() {
        return provideUiPassToMmdpDigitalPassInformationMapper$mmdp_lib_release(this.module, (MmdpPassUiModelToDigitalPassInformationMapper) this.mapperProvider.get());
    }
}
