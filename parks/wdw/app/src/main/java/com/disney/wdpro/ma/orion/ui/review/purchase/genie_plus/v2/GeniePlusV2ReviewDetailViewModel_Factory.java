package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.OrionGenieReviewDetailsV2ScreenContent;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusDeleteOrderItemUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusGetOrderDetailsUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2DeleteOrderUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2OrderCheckoutUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentGetOneClickEligibilityUseCase;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import com.disney.wdpro.ma.orion.ui.review.common.commerce.OrionBasketCommerceMapper;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.GeniePlusV2ReviewDetailAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.OrionReviewDetailsV2DialogStatesFactory;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.OrionReviewDetailsV2ViewItemsFactory;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.ReviewDetailErrorBannerStateFactory;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.navigation.GeniePlusV2PaymentsUniversalCheckoutNavigator;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.navigation.OrionGenieV2ReviewNavOutputs;
import com.disney.wdpro.ma.support.authentication.MALoginNavigator;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;

/* JADX INFO: loaded from: classes14.dex */
public final class GeniePlusV2ReviewDetailViewModel_Factory implements jm0.e<GeniePlusV2ReviewDetailViewModel> {
    private final jm0.j<GeniePlusV2ReviewDetailAnalyticsHelper> analyticsHelperProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<ReviewDetailErrorBannerStateFactory> bannerStateFactoryProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<OrionGeniePlusDeleteOrderItemUseCase> deleteOrderItemUseCaseProvider;
    private final jm0.j<OrionGeniePlusV2DeleteOrderUseCase> deleteOrderUseCaseProvider;
    private final jm0.j<OrionReviewDetailsV2DialogStatesFactory> dialogStatesFactoryProvider;
    private final jm0.j<OrionPaymentGetGuestAuthTokenUseCase> getGuestAuthTokenUseCaseProvider;
    private final jm0.j<OrionPaymentGetOneClickEligibilityUseCase> getOneClickEligibilityUseCaseProvider;
    private final jm0.j<OrionGlobalCtaAnalyticsHelper> globalCtaAnalyticsHelperProvider;
    private final jm0.j<OrionLegalDetailsScreenV2Navigator> legalNavigatorProvider;
    private final jm0.j<MALoginNavigator> loginNavigatorProvider;
    private final jm0.j<OrionGeniePlusV2OrderCheckoutUseCase> orderCheckoutUseCaseProvider;
    private final jm0.j<OrionGeniePlusGetOrderDetailsUseCase> orderDetailsUseCaseProvider;
    private final jm0.j<OrionBasketCommerceMapper> orionBasketCommerceMapperProvider;
    private final jm0.j<OrionInternalDeepLinks> orionInternalDeepLinksProvider;
    private final jm0.j<OrionGenieV2ReviewNavOutputs> reviewNavOutputsProvider;
    private final jm0.j<MAScreenContentSuspendRepository<OrionGenieReviewDetailsV2ScreenContent>> screenContentRepositoryProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<GeniePlusV2PaymentsUniversalCheckoutNavigator> universalCheckoutNavigatorProvider;
    private final jm0.j<OrionReviewDetailsV2ViewItemsFactory> viewItemsFactoryProvider;

    private GeniePlusV2ReviewDetailViewModel_Factory(jm0.j<MAScreenContentSuspendRepository<OrionGenieReviewDetailsV2ScreenContent>> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<OrionGeniePlusGetOrderDetailsUseCase> jVar3, jm0.j<OrionGeniePlusDeleteOrderItemUseCase> jVar4, jm0.j<OrionGeniePlusV2DeleteOrderUseCase> jVar5, jm0.j<OrionGeniePlusV2OrderCheckoutUseCase> jVar6, jm0.j<OrionReviewDetailsV2ViewItemsFactory> jVar7, jm0.j<OrionReviewDetailsV2DialogStatesFactory> jVar8, jm0.j<OrionPaymentGetOneClickEligibilityUseCase> jVar9, jm0.j<OrionPaymentGetGuestAuthTokenUseCase> jVar10, jm0.j<AuthenticationManager> jVar11, jm0.j<OrionBasketCommerceMapper> jVar12, jm0.j<OrionInternalDeepLinks> jVar13, jm0.j<MALoginNavigator> jVar14, jm0.j<ReviewDetailErrorBannerStateFactory> jVar15, jm0.j<GeniePlusV2PaymentsUniversalCheckoutNavigator> jVar16, jm0.j<OrionLegalDetailsScreenV2Navigator> jVar17, jm0.j<OrionGenieV2ReviewNavOutputs> jVar18, jm0.j<GeniePlusV2ReviewDetailAnalyticsHelper> jVar19, jm0.j<x> jVar20, jm0.j<OrionGlobalCtaAnalyticsHelper> jVar21) {
        this.screenContentRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.orderDetailsUseCaseProvider = jVar3;
        this.deleteOrderItemUseCaseProvider = jVar4;
        this.deleteOrderUseCaseProvider = jVar5;
        this.orderCheckoutUseCaseProvider = jVar6;
        this.viewItemsFactoryProvider = jVar7;
        this.dialogStatesFactoryProvider = jVar8;
        this.getOneClickEligibilityUseCaseProvider = jVar9;
        this.getGuestAuthTokenUseCaseProvider = jVar10;
        this.authenticationManagerProvider = jVar11;
        this.orionBasketCommerceMapperProvider = jVar12;
        this.orionInternalDeepLinksProvider = jVar13;
        this.loginNavigatorProvider = jVar14;
        this.bannerStateFactoryProvider = jVar15;
        this.universalCheckoutNavigatorProvider = jVar16;
        this.legalNavigatorProvider = jVar17;
        this.reviewNavOutputsProvider = jVar18;
        this.analyticsHelperProvider = jVar19;
        this.timeProvider = jVar20;
        this.globalCtaAnalyticsHelperProvider = jVar21;
    }

    public static GeniePlusV2ReviewDetailViewModel_Factory create(jm0.j<MAScreenContentSuspendRepository<OrionGenieReviewDetailsV2ScreenContent>> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<OrionGeniePlusGetOrderDetailsUseCase> jVar3, jm0.j<OrionGeniePlusDeleteOrderItemUseCase> jVar4, jm0.j<OrionGeniePlusV2DeleteOrderUseCase> jVar5, jm0.j<OrionGeniePlusV2OrderCheckoutUseCase> jVar6, jm0.j<OrionReviewDetailsV2ViewItemsFactory> jVar7, jm0.j<OrionReviewDetailsV2DialogStatesFactory> jVar8, jm0.j<OrionPaymentGetOneClickEligibilityUseCase> jVar9, jm0.j<OrionPaymentGetGuestAuthTokenUseCase> jVar10, jm0.j<AuthenticationManager> jVar11, jm0.j<OrionBasketCommerceMapper> jVar12, jm0.j<OrionInternalDeepLinks> jVar13, jm0.j<MALoginNavigator> jVar14, jm0.j<ReviewDetailErrorBannerStateFactory> jVar15, jm0.j<GeniePlusV2PaymentsUniversalCheckoutNavigator> jVar16, jm0.j<OrionLegalDetailsScreenV2Navigator> jVar17, jm0.j<OrionGenieV2ReviewNavOutputs> jVar18, jm0.j<GeniePlusV2ReviewDetailAnalyticsHelper> jVar19, jm0.j<x> jVar20, jm0.j<OrionGlobalCtaAnalyticsHelper> jVar21) {
        return new GeniePlusV2ReviewDetailViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21);
    }

    public static GeniePlusV2ReviewDetailViewModel newInstance(MAScreenContentSuspendRepository<OrionGenieReviewDetailsV2ScreenContent> mAScreenContentSuspendRepository, com.disney.wdpro.analytics.o oVar, OrionGeniePlusGetOrderDetailsUseCase orionGeniePlusGetOrderDetailsUseCase, OrionGeniePlusDeleteOrderItemUseCase orionGeniePlusDeleteOrderItemUseCase, OrionGeniePlusV2DeleteOrderUseCase orionGeniePlusV2DeleteOrderUseCase, OrionGeniePlusV2OrderCheckoutUseCase orionGeniePlusV2OrderCheckoutUseCase, OrionReviewDetailsV2ViewItemsFactory orionReviewDetailsV2ViewItemsFactory, OrionReviewDetailsV2DialogStatesFactory orionReviewDetailsV2DialogStatesFactory, OrionPaymentGetOneClickEligibilityUseCase orionPaymentGetOneClickEligibilityUseCase, OrionPaymentGetGuestAuthTokenUseCase orionPaymentGetGuestAuthTokenUseCase, AuthenticationManager authenticationManager, OrionBasketCommerceMapper orionBasketCommerceMapper, OrionInternalDeepLinks orionInternalDeepLinks, MALoginNavigator mALoginNavigator, ReviewDetailErrorBannerStateFactory reviewDetailErrorBannerStateFactory, GeniePlusV2PaymentsUniversalCheckoutNavigator geniePlusV2PaymentsUniversalCheckoutNavigator, OrionLegalDetailsScreenV2Navigator orionLegalDetailsScreenV2Navigator, OrionGenieV2ReviewNavOutputs orionGenieV2ReviewNavOutputs, GeniePlusV2ReviewDetailAnalyticsHelper geniePlusV2ReviewDetailAnalyticsHelper, x xVar, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        return new GeniePlusV2ReviewDetailViewModel(mAScreenContentSuspendRepository, oVar, orionGeniePlusGetOrderDetailsUseCase, orionGeniePlusDeleteOrderItemUseCase, orionGeniePlusV2DeleteOrderUseCase, orionGeniePlusV2OrderCheckoutUseCase, orionReviewDetailsV2ViewItemsFactory, orionReviewDetailsV2DialogStatesFactory, orionPaymentGetOneClickEligibilityUseCase, orionPaymentGetGuestAuthTokenUseCase, authenticationManager, orionBasketCommerceMapper, orionInternalDeepLinks, mALoginNavigator, reviewDetailErrorBannerStateFactory, geniePlusV2PaymentsUniversalCheckoutNavigator, orionLegalDetailsScreenV2Navigator, orionGenieV2ReviewNavOutputs, geniePlusV2ReviewDetailAnalyticsHelper, xVar, orionGlobalCtaAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeniePlusV2ReviewDetailViewModel m852get() {
        return newInstance((MAScreenContentSuspendRepository) this.screenContentRepositoryProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (OrionGeniePlusGetOrderDetailsUseCase) this.orderDetailsUseCaseProvider.get(), (OrionGeniePlusDeleteOrderItemUseCase) this.deleteOrderItemUseCaseProvider.get(), (OrionGeniePlusV2DeleteOrderUseCase) this.deleteOrderUseCaseProvider.get(), (OrionGeniePlusV2OrderCheckoutUseCase) this.orderCheckoutUseCaseProvider.get(), (OrionReviewDetailsV2ViewItemsFactory) this.viewItemsFactoryProvider.get(), (OrionReviewDetailsV2DialogStatesFactory) this.dialogStatesFactoryProvider.get(), (OrionPaymentGetOneClickEligibilityUseCase) this.getOneClickEligibilityUseCaseProvider.get(), (OrionPaymentGetGuestAuthTokenUseCase) this.getGuestAuthTokenUseCaseProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (OrionBasketCommerceMapper) this.orionBasketCommerceMapperProvider.get(), (OrionInternalDeepLinks) this.orionInternalDeepLinksProvider.get(), (MALoginNavigator) this.loginNavigatorProvider.get(), (ReviewDetailErrorBannerStateFactory) this.bannerStateFactoryProvider.get(), (GeniePlusV2PaymentsUniversalCheckoutNavigator) this.universalCheckoutNavigatorProvider.get(), (OrionLegalDetailsScreenV2Navigator) this.legalNavigatorProvider.get(), (OrionGenieV2ReviewNavOutputs) this.reviewNavOutputsProvider.get(), (GeniePlusV2ReviewDetailAnalyticsHelper) this.analyticsHelperProvider.get(), (x) this.timeProvider.get(), (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get());
    }
}
