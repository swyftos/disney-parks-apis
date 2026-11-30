package com.disney.wdpro.mmdp.partyselection;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.changetheme.easter.MmdpEasterStateMachine;
import com.disney.wdpro.mmdp.common.analytics.model.MmdpAnalyticsPass;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.common.model.MmdpUiPass;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository;
import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogViewModel;
import com.disney.wdpro.mmdp.partyselection.analytics.MmdpPartySelectionAnalyticsHelper;
import com.disney.wdpro.mmdp.partyselection.factory.PartySelectionAdapterModelsFactory;
import com.disney.wdpro.mmdp.partyselection.manager.MmdpPassManager;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionViewModel_Factory implements tk0.e<MmdpPartySelectionViewModel> {
    private final j<ModelMapper<MmdpUiPass, MmdpAnalyticsPass>> analyticsPassMapperProvider;
    private final j<MmdpConfigurationProvider> configurationProvider;
    private final j<MmdpEasterStateMachine> easterStateMachineProvider;
    private final j<GPayNavigationEntryProvider> gpayNavigationEntryProvider;
    private final j<MmdpNfcDisabledDialogViewModel> nfcDisabledDialogViewModelProvider;
    private final j<MmdpPartySelectionAnalyticsHelper> partySelectionAnalyticsHelperProvider;
    private final j<MmdpPartySelectionContentRepository> partySelectionContentRepositoryProvider;
    private final j<PartySelectionAdapterModelsFactory> partySelectionModelFactoryProvider;
    private final j<MmdpPassManager> passManagerProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final j<ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation>> screenVariationMapperProvider;

    private MmdpPartySelectionViewModel_Factory(j<MmdpPassManager> jVar, j<MmdpPartySelectionContentRepository> jVar2, j<PartySelectionAdapterModelsFactory> jVar3, j<MmdpPartySelectionAnalyticsHelper> jVar4, j<MmdpConfigurationProvider> jVar5, j<ScreenNavigationHelper> jVar6, j<GPayNavigationEntryProvider> jVar7, j<ModelMapper<MmdpUiPass, MmdpAnalyticsPass>> jVar8, j<MmdpEasterStateMachine> jVar9, j<ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation>> jVar10, j<MmdpNfcDisabledDialogViewModel> jVar11) {
        this.passManagerProvider = jVar;
        this.partySelectionContentRepositoryProvider = jVar2;
        this.partySelectionModelFactoryProvider = jVar3;
        this.partySelectionAnalyticsHelperProvider = jVar4;
        this.configurationProvider = jVar5;
        this.screenNavigationHelperProvider = jVar6;
        this.gpayNavigationEntryProvider = jVar7;
        this.analyticsPassMapperProvider = jVar8;
        this.easterStateMachineProvider = jVar9;
        this.screenVariationMapperProvider = jVar10;
        this.nfcDisabledDialogViewModelProvider = jVar11;
    }

    public static MmdpPartySelectionViewModel_Factory create(j<MmdpPassManager> jVar, j<MmdpPartySelectionContentRepository> jVar2, j<PartySelectionAdapterModelsFactory> jVar3, j<MmdpPartySelectionAnalyticsHelper> jVar4, j<MmdpConfigurationProvider> jVar5, j<ScreenNavigationHelper> jVar6, j<GPayNavigationEntryProvider> jVar7, j<ModelMapper<MmdpUiPass, MmdpAnalyticsPass>> jVar8, j<MmdpEasterStateMachine> jVar9, j<ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation>> jVar10, j<MmdpNfcDisabledDialogViewModel> jVar11) {
        return new MmdpPartySelectionViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static MmdpPartySelectionViewModel newInstance(MmdpPassManager mmdpPassManager, MmdpPartySelectionContentRepository mmdpPartySelectionContentRepository, PartySelectionAdapterModelsFactory partySelectionAdapterModelsFactory, MmdpPartySelectionAnalyticsHelper mmdpPartySelectionAnalyticsHelper, MmdpConfigurationProvider mmdpConfigurationProvider, ScreenNavigationHelper screenNavigationHelper, GPayNavigationEntryProvider gPayNavigationEntryProvider, ModelMapper<MmdpUiPass, MmdpAnalyticsPass> modelMapper, MmdpEasterStateMachine mmdpEasterStateMachine, ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation> modelMapper2, MmdpNfcDisabledDialogViewModel mmdpNfcDisabledDialogViewModel) {
        return new MmdpPartySelectionViewModel(mmdpPassManager, mmdpPartySelectionContentRepository, partySelectionAdapterModelsFactory, mmdpPartySelectionAnalyticsHelper, mmdpConfigurationProvider, screenNavigationHelper, gPayNavigationEntryProvider, modelMapper, mmdpEasterStateMachine, modelMapper2, mmdpNfcDisabledDialogViewModel);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpPartySelectionViewModel m253get() {
        return newInstance((MmdpPassManager) this.passManagerProvider.get(), (MmdpPartySelectionContentRepository) this.partySelectionContentRepositoryProvider.get(), (PartySelectionAdapterModelsFactory) this.partySelectionModelFactoryProvider.get(), (MmdpPartySelectionAnalyticsHelper) this.partySelectionAnalyticsHelperProvider.get(), (MmdpConfigurationProvider) this.configurationProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (GPayNavigationEntryProvider) this.gpayNavigationEntryProvider.get(), (ModelMapper) this.analyticsPassMapperProvider.get(), (MmdpEasterStateMachine) this.easterStateMachineProvider.get(), (ModelMapper) this.screenVariationMapperProvider.get(), (MmdpNfcDisabledDialogViewModel) this.nfcDisabledDialogViewModelProvider.get());
    }
}
