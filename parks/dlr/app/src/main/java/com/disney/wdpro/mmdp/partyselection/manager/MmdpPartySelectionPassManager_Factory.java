package com.disney.wdpro.mmdp.partyselection.manager;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.changetheme.easter.MmdpEasterStateMachine;
import com.disney.wdpro.mmdp.common.model.MmdpUiPass;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestDigitalPassInformationRepository;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestPassesDetailRepository;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionPassManager_Factory implements tk0.e<MmdpPartySelectionPassManager> {
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<ModelMapper<MmdpUiPass, MmdpDigitalPassInformation>> digitalPassInformationMapperProvider;
    private final j<MmdpEasterStateMachine> easterStateMachineProvider;
    private final j<MmdpGuestPassesDetailRepository> guestPassesInformationRepositoryProvider;
    private final j<MmdpGuestDigitalPassInformationRepository> passInformationRepositoryProvider;
    private final j<ModelMapper<MmdpDigitalPassInformation, MmdpUiPass>> passUiModelMapperProvider;
    private final j<MmdpThemesCache> themesCacheProvider;

    private MmdpPartySelectionPassManager_Factory(j<MmdpGuestPassesDetailRepository> jVar, j<MmdpGuestDigitalPassInformationRepository> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<ModelMapper<MmdpDigitalPassInformation, MmdpUiPass>> jVar4, j<ModelMapper<MmdpUiPass, MmdpDigitalPassInformation>> jVar5, j<MmdpThemesCache> jVar6, j<MmdpEasterStateMachine> jVar7) {
        this.guestPassesInformationRepositoryProvider = jVar;
        this.passInformationRepositoryProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.passUiModelMapperProvider = jVar4;
        this.digitalPassInformationMapperProvider = jVar5;
        this.themesCacheProvider = jVar6;
        this.easterStateMachineProvider = jVar7;
    }

    public static MmdpPartySelectionPassManager_Factory create(j<MmdpGuestPassesDetailRepository> jVar, j<MmdpGuestDigitalPassInformationRepository> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<ModelMapper<MmdpDigitalPassInformation, MmdpUiPass>> jVar4, j<ModelMapper<MmdpUiPass, MmdpDigitalPassInformation>> jVar5, j<MmdpThemesCache> jVar6, j<MmdpEasterStateMachine> jVar7) {
        return new MmdpPartySelectionPassManager_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static MmdpPartySelectionPassManager newInstance(MmdpGuestPassesDetailRepository mmdpGuestPassesDetailRepository, MmdpGuestDigitalPassInformationRepository mmdpGuestDigitalPassInformationRepository, com.disney.wdpro.httpclient.authentication.f fVar, ModelMapper<MmdpDigitalPassInformation, MmdpUiPass> modelMapper, ModelMapper<MmdpUiPass, MmdpDigitalPassInformation> modelMapper2, MmdpThemesCache mmdpThemesCache, MmdpEasterStateMachine mmdpEasterStateMachine) {
        return new MmdpPartySelectionPassManager(mmdpGuestPassesDetailRepository, mmdpGuestDigitalPassInformationRepository, fVar, modelMapper, modelMapper2, mmdpThemesCache, mmdpEasterStateMachine);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpPartySelectionPassManager m284get() {
        return newInstance((MmdpGuestPassesDetailRepository) this.guestPassesInformationRepositoryProvider.get(), (MmdpGuestDigitalPassInformationRepository) this.passInformationRepositoryProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ModelMapper) this.passUiModelMapperProvider.get(), (ModelMapper) this.digitalPassInformationMapperProvider.get(), (MmdpThemesCache) this.themesCacheProvider.get(), (MmdpEasterStateMachine) this.easterStateMachineProvider.get());
    }
}
