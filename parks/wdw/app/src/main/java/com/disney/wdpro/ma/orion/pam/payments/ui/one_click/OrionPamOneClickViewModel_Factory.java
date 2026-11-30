package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import com.disney.wdpro.ma.orion.domain.repositories.planning.UltimateAndPamPurchaseOrdersCheckoutUseCase;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2GetContentUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestEmailUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestPhoneNumberUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionRefreshJwtTokenUseCase;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentIsOntarioAddressUseCase;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPaymentConfirmationNavigator;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPaymentsLoginNavigator;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentCheckoutAnalyticsHelper;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.factory.OrionPamOneClickScreenStateFactoryProvider;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.timer.OrionPamOneClickTimer;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionTermsAndConditionsNavigator;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionPamOneClickViewModel_Factory implements jm0.e<OrionPamOneClickViewModel> {
    private final jm0.j<OrionPamPaymentCheckoutAnalyticsHelper> analyticsHelperProvider;
    private final jm0.j<MAAssetTypeRendererFactory> assetRendererProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<MagicAccessDynamicData<OrionCMSDocument>> cmsDynamicDataProvider;
    private final jm0.j<OrionGeniePlusV2GetContentUseCase> commonScreenContentProvider;
    private final jm0.j<OrionPamPaymentConfirmationNavigator> confirmationNavigatorProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<OrionPaymentGetGuestAuthTokenUseCase> getGuestAuthTokenProvider;
    private final jm0.j<OrionGetGuestEmailUseCase> getGuestEmailProvider;
    private final jm0.j<OrionGetGuestPhoneNumberUseCase> getGuestPhoneProvider;
    private final jm0.j<OrionRefreshJwtTokenUseCase> getJwtTokenProvider;
    private final jm0.j<OrionPamPaymentIsOntarioAddressUseCase> isOntarioAddressProvider;
    private final jm0.j<OrionPamPaymentsLoginNavigator> loginNavigatorProvider;
    private final jm0.j<OrionPamNewRelicReporter> orionPamNewRelicReporterProvider;
    private final jm0.j<PamFlowTypeRepository> pamFlowTypeRepositoryProvider;
    private final jm0.j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final jm0.j<UltimateAndPamPurchaseOrdersCheckoutUseCase> purchaseOrdersCheckoutUseCaseProvider;
    private final jm0.j<OrionPamOneClickPaymentScreenContent> screenContentProvider;
    private final jm0.j<OrionPamOneClickScreenStateFactoryProvider> screenStateFactoryProvider;
    private final jm0.j<OrionTermsAndConditionsNavigator> termsAndConditionsNavigatorProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<OrionPamOneClickTimer> timerHelperProvider;

    private OrionPamOneClickViewModel_Factory(jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<OrionPamOneClickScreenStateFactoryProvider> jVar2, jm0.j<OrionPaymentGetGuestAuthTokenUseCase> jVar3, jm0.j<OrionRefreshJwtTokenUseCase> jVar4, jm0.j<OrionPamPaymentsLoginNavigator> jVar5, jm0.j<OrionGetGuestEmailUseCase> jVar6, jm0.j<OrionGetGuestPhoneNumberUseCase> jVar7, jm0.j<OrionPamPaymentIsOntarioAddressUseCase> jVar8, jm0.j<MAAssetTypeRendererFactory> jVar9, jm0.j<OrionPamOneClickTimer> jVar10, jm0.j<OrionPamOneClickPaymentScreenContent> jVar11, jm0.j<MagicAccessDynamicData<OrionCMSDocument>> jVar12, jm0.j<OrionPamPaymentCheckoutAnalyticsHelper> jVar13, jm0.j<x> jVar14, jm0.j<OrionPamPaymentConfirmationNavigator> jVar15, jm0.j<OrionTermsAndConditionsNavigator> jVar16, jm0.j<UltimateAndPamPurchaseOrdersCheckoutUseCase> jVar17, jm0.j<PamFlowTypeRepository> jVar18, jm0.j<MAParkAppConfiguration> jVar19, jm0.j<OrionGeniePlusV2GetContentUseCase> jVar20, jm0.j<OrionPamNewRelicReporter> jVar21, jm0.j<AuthenticationManager> jVar22) {
        this.crashHelperProvider = jVar;
        this.screenStateFactoryProvider = jVar2;
        this.getGuestAuthTokenProvider = jVar3;
        this.getJwtTokenProvider = jVar4;
        this.loginNavigatorProvider = jVar5;
        this.getGuestEmailProvider = jVar6;
        this.getGuestPhoneProvider = jVar7;
        this.isOntarioAddressProvider = jVar8;
        this.assetRendererProvider = jVar9;
        this.timerHelperProvider = jVar10;
        this.screenContentProvider = jVar11;
        this.cmsDynamicDataProvider = jVar12;
        this.analyticsHelperProvider = jVar13;
        this.timeProvider = jVar14;
        this.confirmationNavigatorProvider = jVar15;
        this.termsAndConditionsNavigatorProvider = jVar16;
        this.purchaseOrdersCheckoutUseCaseProvider = jVar17;
        this.pamFlowTypeRepositoryProvider = jVar18;
        this.parkAppConfigurationProvider = jVar19;
        this.commonScreenContentProvider = jVar20;
        this.orionPamNewRelicReporterProvider = jVar21;
        this.authenticationManagerProvider = jVar22;
    }

    public static OrionPamOneClickViewModel_Factory create(jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<OrionPamOneClickScreenStateFactoryProvider> jVar2, jm0.j<OrionPaymentGetGuestAuthTokenUseCase> jVar3, jm0.j<OrionRefreshJwtTokenUseCase> jVar4, jm0.j<OrionPamPaymentsLoginNavigator> jVar5, jm0.j<OrionGetGuestEmailUseCase> jVar6, jm0.j<OrionGetGuestPhoneNumberUseCase> jVar7, jm0.j<OrionPamPaymentIsOntarioAddressUseCase> jVar8, jm0.j<MAAssetTypeRendererFactory> jVar9, jm0.j<OrionPamOneClickTimer> jVar10, jm0.j<OrionPamOneClickPaymentScreenContent> jVar11, jm0.j<MagicAccessDynamicData<OrionCMSDocument>> jVar12, jm0.j<OrionPamPaymentCheckoutAnalyticsHelper> jVar13, jm0.j<x> jVar14, jm0.j<OrionPamPaymentConfirmationNavigator> jVar15, jm0.j<OrionTermsAndConditionsNavigator> jVar16, jm0.j<UltimateAndPamPurchaseOrdersCheckoutUseCase> jVar17, jm0.j<PamFlowTypeRepository> jVar18, jm0.j<MAParkAppConfiguration> jVar19, jm0.j<OrionGeniePlusV2GetContentUseCase> jVar20, jm0.j<OrionPamNewRelicReporter> jVar21, jm0.j<AuthenticationManager> jVar22) {
        return new OrionPamOneClickViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22);
    }

    public static OrionPamOneClickViewModel newInstance(com.disney.wdpro.analytics.o oVar, OrionPamOneClickScreenStateFactoryProvider orionPamOneClickScreenStateFactoryProvider, OrionPaymentGetGuestAuthTokenUseCase orionPaymentGetGuestAuthTokenUseCase, OrionRefreshJwtTokenUseCase orionRefreshJwtTokenUseCase, OrionPamPaymentsLoginNavigator orionPamPaymentsLoginNavigator, OrionGetGuestEmailUseCase orionGetGuestEmailUseCase, OrionGetGuestPhoneNumberUseCase orionGetGuestPhoneNumberUseCase, OrionPamPaymentIsOntarioAddressUseCase orionPamPaymentIsOntarioAddressUseCase, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, OrionPamOneClickTimer orionPamOneClickTimer, OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, OrionPamPaymentCheckoutAnalyticsHelper orionPamPaymentCheckoutAnalyticsHelper, x xVar, OrionPamPaymentConfirmationNavigator orionPamPaymentConfirmationNavigator, OrionTermsAndConditionsNavigator orionTermsAndConditionsNavigator, UltimateAndPamPurchaseOrdersCheckoutUseCase ultimateAndPamPurchaseOrdersCheckoutUseCase, PamFlowTypeRepository pamFlowTypeRepository, MAParkAppConfiguration mAParkAppConfiguration, OrionGeniePlusV2GetContentUseCase orionGeniePlusV2GetContentUseCase, OrionPamNewRelicReporter orionPamNewRelicReporter, AuthenticationManager authenticationManager) {
        return new OrionPamOneClickViewModel(oVar, orionPamOneClickScreenStateFactoryProvider, orionPaymentGetGuestAuthTokenUseCase, orionRefreshJwtTokenUseCase, orionPamPaymentsLoginNavigator, orionGetGuestEmailUseCase, orionGetGuestPhoneNumberUseCase, orionPamPaymentIsOntarioAddressUseCase, mAAssetTypeRendererFactory, orionPamOneClickTimer, orionPamOneClickPaymentScreenContent, magicAccessDynamicData, orionPamPaymentCheckoutAnalyticsHelper, xVar, orionPamPaymentConfirmationNavigator, orionTermsAndConditionsNavigator, ultimateAndPamPurchaseOrdersCheckoutUseCase, pamFlowTypeRepository, mAParkAppConfiguration, orionGeniePlusV2GetContentUseCase, orionPamNewRelicReporter, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickViewModel m143get() {
        return newInstance((com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (OrionPamOneClickScreenStateFactoryProvider) this.screenStateFactoryProvider.get(), (OrionPaymentGetGuestAuthTokenUseCase) this.getGuestAuthTokenProvider.get(), (OrionRefreshJwtTokenUseCase) this.getJwtTokenProvider.get(), (OrionPamPaymentsLoginNavigator) this.loginNavigatorProvider.get(), (OrionGetGuestEmailUseCase) this.getGuestEmailProvider.get(), (OrionGetGuestPhoneNumberUseCase) this.getGuestPhoneProvider.get(), (OrionPamPaymentIsOntarioAddressUseCase) this.isOntarioAddressProvider.get(), (MAAssetTypeRendererFactory) this.assetRendererProvider.get(), (OrionPamOneClickTimer) this.timerHelperProvider.get(), (OrionPamOneClickPaymentScreenContent) this.screenContentProvider.get(), (MagicAccessDynamicData) this.cmsDynamicDataProvider.get(), (OrionPamPaymentCheckoutAnalyticsHelper) this.analyticsHelperProvider.get(), (x) this.timeProvider.get(), (OrionPamPaymentConfirmationNavigator) this.confirmationNavigatorProvider.get(), (OrionTermsAndConditionsNavigator) this.termsAndConditionsNavigatorProvider.get(), (UltimateAndPamPurchaseOrdersCheckoutUseCase) this.purchaseOrdersCheckoutUseCaseProvider.get(), (PamFlowTypeRepository) this.pamFlowTypeRepositoryProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (OrionGeniePlusV2GetContentUseCase) this.commonScreenContentProvider.get(), (OrionPamNewRelicReporter) this.orionPamNewRelicReporterProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
