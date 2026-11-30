package com.disney.wdpro.ma.orion.payments.ui.one_click;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.domain.repositories.basket.OrionBasketRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.v2.OrionGeniePlusV2BookingRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.individual.OrionIndividualBookingRepository;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestEmailUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestPhoneNumberUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionRefreshJwtTokenUseCase;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentIsOntarioAddressUseCase;
import com.disney.wdpro.ma.orion.payments.domain.uc.OrionPaymentsUniversalCheckoutPayloadMapper;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentConfirmationNavigator;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentsLoginNavigator;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentsUniversalCheckoutNavigator;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentCheckoutAnalyticsHelper;
import com.disney.wdpro.ma.orion.payments.ui.one_click.factory.OrionOneClickScreenStateFactoryProvider;
import com.disney.wdpro.ma.orion.payments.ui.one_click.timer.OrionOneClickTimer;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickViewModel_Factory implements tk0.e<OrionOneClickViewModel> {
    private final tk0.j<OrionPaymentCheckoutAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<MAAssetTypeRendererFactory> assetRendererProvider;
    private final tk0.j<OrionBasketRepository> basketRepositoryProvider;
    private final tk0.j<MagicAccessDynamicData<OrionCMSDocument>> cmsDynamicDataProvider;
    private final tk0.j<OrionPaymentConfirmationNavigator> confirmationNavigatorProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<OrionGeniePlusV2BookingRepository> geniePlusBookingRepositoryProvider;
    private final tk0.j<OrionPaymentGetGuestAuthTokenUseCase> getGuestAuthTokenProvider;
    private final tk0.j<OrionGetGuestEmailUseCase> getGuestEmailProvider;
    private final tk0.j<OrionGetGuestPhoneNumberUseCase> getGuestPhoneProvider;
    private final tk0.j<OrionRefreshJwtTokenUseCase> getJwtTokenProvider;
    private final tk0.j<OrionIndividualBookingRepository> individualBookingRepositoryProvider;
    private final tk0.j<OrionPaymentIsOntarioAddressUseCase> isOntarioAddressProvider;
    private final tk0.j<OrionPaymentsLoginNavigator> loginNavigatorProvider;
    private final tk0.j<OrionPaymentsUniversalCheckoutPayloadMapper> orionBasketCommerceMapperProvider;
    private final tk0.j<OrionOneClickPaymentScreenContent> screenContentProvider;
    private final tk0.j<OrionOneClickScreenStateFactoryProvider> screenStateFactoryProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<OrionOneClickTimer> timerHelperProvider;
    private final tk0.j<OrionPaymentsUniversalCheckoutNavigator> universalCheckoutNavigatorProvider;

    private OrionOneClickViewModel_Factory(tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<OrionOneClickScreenStateFactoryProvider> jVar2, tk0.j<OrionPaymentGetGuestAuthTokenUseCase> jVar3, tk0.j<OrionRefreshJwtTokenUseCase> jVar4, tk0.j<OrionPaymentsLoginNavigator> jVar5, tk0.j<OrionGetGuestEmailUseCase> jVar6, tk0.j<OrionGetGuestPhoneNumberUseCase> jVar7, tk0.j<OrionGeniePlusV2BookingRepository> jVar8, tk0.j<OrionIndividualBookingRepository> jVar9, tk0.j<OrionBasketRepository> jVar10, tk0.j<OrionPaymentIsOntarioAddressUseCase> jVar11, tk0.j<MAAssetTypeRendererFactory> jVar12, tk0.j<OrionPaymentsUniversalCheckoutNavigator> jVar13, tk0.j<OrionPaymentsUniversalCheckoutPayloadMapper> jVar14, tk0.j<OrionOneClickTimer> jVar15, tk0.j<OrionOneClickPaymentScreenContent> jVar16, tk0.j<MagicAccessDynamicData<OrionCMSDocument>> jVar17, tk0.j<OrionPaymentCheckoutAnalyticsHelper> jVar18, tk0.j<com.disney.wdpro.commons.x> jVar19, tk0.j<OrionPaymentConfirmationNavigator> jVar20) {
        this.crashHelperProvider = jVar;
        this.screenStateFactoryProvider = jVar2;
        this.getGuestAuthTokenProvider = jVar3;
        this.getJwtTokenProvider = jVar4;
        this.loginNavigatorProvider = jVar5;
        this.getGuestEmailProvider = jVar6;
        this.getGuestPhoneProvider = jVar7;
        this.geniePlusBookingRepositoryProvider = jVar8;
        this.individualBookingRepositoryProvider = jVar9;
        this.basketRepositoryProvider = jVar10;
        this.isOntarioAddressProvider = jVar11;
        this.assetRendererProvider = jVar12;
        this.universalCheckoutNavigatorProvider = jVar13;
        this.orionBasketCommerceMapperProvider = jVar14;
        this.timerHelperProvider = jVar15;
        this.screenContentProvider = jVar16;
        this.cmsDynamicDataProvider = jVar17;
        this.analyticsHelperProvider = jVar18;
        this.timeProvider = jVar19;
        this.confirmationNavigatorProvider = jVar20;
    }

    public static OrionOneClickViewModel_Factory create(tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<OrionOneClickScreenStateFactoryProvider> jVar2, tk0.j<OrionPaymentGetGuestAuthTokenUseCase> jVar3, tk0.j<OrionRefreshJwtTokenUseCase> jVar4, tk0.j<OrionPaymentsLoginNavigator> jVar5, tk0.j<OrionGetGuestEmailUseCase> jVar6, tk0.j<OrionGetGuestPhoneNumberUseCase> jVar7, tk0.j<OrionGeniePlusV2BookingRepository> jVar8, tk0.j<OrionIndividualBookingRepository> jVar9, tk0.j<OrionBasketRepository> jVar10, tk0.j<OrionPaymentIsOntarioAddressUseCase> jVar11, tk0.j<MAAssetTypeRendererFactory> jVar12, tk0.j<OrionPaymentsUniversalCheckoutNavigator> jVar13, tk0.j<OrionPaymentsUniversalCheckoutPayloadMapper> jVar14, tk0.j<OrionOneClickTimer> jVar15, tk0.j<OrionOneClickPaymentScreenContent> jVar16, tk0.j<MagicAccessDynamicData<OrionCMSDocument>> jVar17, tk0.j<OrionPaymentCheckoutAnalyticsHelper> jVar18, tk0.j<com.disney.wdpro.commons.x> jVar19, tk0.j<OrionPaymentConfirmationNavigator> jVar20) {
        return new OrionOneClickViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20);
    }

    public static OrionOneClickViewModel newInstance(com.disney.wdpro.analytics.o oVar, OrionOneClickScreenStateFactoryProvider orionOneClickScreenStateFactoryProvider, OrionPaymentGetGuestAuthTokenUseCase orionPaymentGetGuestAuthTokenUseCase, OrionRefreshJwtTokenUseCase orionRefreshJwtTokenUseCase, OrionPaymentsLoginNavigator orionPaymentsLoginNavigator, OrionGetGuestEmailUseCase orionGetGuestEmailUseCase, OrionGetGuestPhoneNumberUseCase orionGetGuestPhoneNumberUseCase, OrionGeniePlusV2BookingRepository orionGeniePlusV2BookingRepository, OrionIndividualBookingRepository orionIndividualBookingRepository, OrionBasketRepository orionBasketRepository, OrionPaymentIsOntarioAddressUseCase orionPaymentIsOntarioAddressUseCase, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, OrionPaymentsUniversalCheckoutNavigator orionPaymentsUniversalCheckoutNavigator, OrionPaymentsUniversalCheckoutPayloadMapper orionPaymentsUniversalCheckoutPayloadMapper, OrionOneClickTimer orionOneClickTimer, OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, OrionPaymentCheckoutAnalyticsHelper orionPaymentCheckoutAnalyticsHelper, com.disney.wdpro.commons.x xVar, OrionPaymentConfirmationNavigator orionPaymentConfirmationNavigator) {
        return new OrionOneClickViewModel(oVar, orionOneClickScreenStateFactoryProvider, orionPaymentGetGuestAuthTokenUseCase, orionRefreshJwtTokenUseCase, orionPaymentsLoginNavigator, orionGetGuestEmailUseCase, orionGetGuestPhoneNumberUseCase, orionGeniePlusV2BookingRepository, orionIndividualBookingRepository, orionBasketRepository, orionPaymentIsOntarioAddressUseCase, mAAssetTypeRendererFactory, orionPaymentsUniversalCheckoutNavigator, orionPaymentsUniversalCheckoutPayloadMapper, orionOneClickTimer, orionOneClickPaymentScreenContent, magicAccessDynamicData, orionPaymentCheckoutAnalyticsHelper, xVar, orionPaymentConfirmationNavigator);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOneClickViewModel m25get() {
        return newInstance((com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (OrionOneClickScreenStateFactoryProvider) this.screenStateFactoryProvider.get(), (OrionPaymentGetGuestAuthTokenUseCase) this.getGuestAuthTokenProvider.get(), (OrionRefreshJwtTokenUseCase) this.getJwtTokenProvider.get(), (OrionPaymentsLoginNavigator) this.loginNavigatorProvider.get(), (OrionGetGuestEmailUseCase) this.getGuestEmailProvider.get(), (OrionGetGuestPhoneNumberUseCase) this.getGuestPhoneProvider.get(), (OrionGeniePlusV2BookingRepository) this.geniePlusBookingRepositoryProvider.get(), (OrionIndividualBookingRepository) this.individualBookingRepositoryProvider.get(), (OrionBasketRepository) this.basketRepositoryProvider.get(), (OrionPaymentIsOntarioAddressUseCase) this.isOntarioAddressProvider.get(), (MAAssetTypeRendererFactory) this.assetRendererProvider.get(), (OrionPaymentsUniversalCheckoutNavigator) this.universalCheckoutNavigatorProvider.get(), (OrionPaymentsUniversalCheckoutPayloadMapper) this.orionBasketCommerceMapperProvider.get(), (OrionOneClickTimer) this.timerHelperProvider.get(), (OrionOneClickPaymentScreenContent) this.screenContentProvider.get(), (MagicAccessDynamicData) this.cmsDynamicDataProvider.get(), (OrionPaymentCheckoutAnalyticsHelper) this.analyticsHelperProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (OrionPaymentConfirmationNavigator) this.confirmationNavigatorProvider.get());
    }
}
