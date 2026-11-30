package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorderImpl;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorderImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryBodyBuilder;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryBodyBuilderImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryCheckApi;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryCheckApiImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepositoryImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCaseImpl;
import com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter;
import com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenterImpl;
import com.disney.wdpro.opp.dine.review.util.OppPermissionsHelper;
import com.disney.wdpro.opp.dine.review.util.OppPermissionsHelperImpl;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManagerImpl;
import com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile;
import javax.inject.Named;
import jp.c;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class ReviewAndPurchaseModule {
    public static final String OPP_DINE_TRUST_DEFENDER = "OppDineTrustDefender";
    public static final String REVIEW_AND_PURCHASE_INVENTORY_CHECK_USE_CASE = "REVIEW_AND_PURCHASE_INVENTORY_CHECK_USE_CASE";
    public static final String REVIEW_AND_PURCHASE_VN_PARSING_EVENT_RECORDER = "REVIEW_AND_PURCHASE_VN_PARSING_EVENT_RECORDER";

    public InventoryCheckApi provideInventoryCheckApi(InventoryCheckApiImpl inventoryCheckApiImpl) {
        return inventoryCheckApiImpl;
    }

    public InventoryBodyBuilder provideInventoryCheckBodyBuilder() {
        return new InventoryBodyBuilderImpl();
    }

    public InventoryCheckRepository provideInventoryCheckRepository(InventoryCheckRepositoryImpl inventoryCheckRepositoryImpl) {
        return inventoryCheckRepositoryImpl;
    }

    @Named(REVIEW_AND_PURCHASE_INVENTORY_CHECK_USE_CASE)
    public InventoryCheckUseCase provideInventoryCheckUseCase(ProxyFactory proxyFactory, InventoryCheckUseCaseImpl inventoryCheckUseCaseImpl) {
        return (InventoryCheckUseCase) proxyFactory.createProxy(inventoryCheckUseCaseImpl);
    }

    public MobileOrderOrderSummaryEventRecorder provideMobileOrderOrderSummaryEventRecorder(MobileOrderOrderSummaryEventRecorderImpl mobileOrderOrderSummaryEventRecorderImpl) {
        return mobileOrderOrderSummaryEventRecorderImpl;
    }

    @Named(REVIEW_AND_PURCHASE_VN_PARSING_EVENT_RECORDER)
    public MobileOrderVnEventRecorder provideMobileOrderOrderVnEventRecorder(MobileOrderVnEventRecorderImpl mobileOrderVnEventRecorderImpl) {
        return mobileOrderVnEventRecorderImpl;
    }

    OppPermissionsHelper provideOppPermissionsHelper(OppPermissionsHelperImpl oppPermissionsHelperImpl) {
        return oppPermissionsHelperImpl;
    }

    public OppTrustDefenderManager provideOppTrustDefenderManager(OppTrustDefenderManagerImpl oppTrustDefenderManagerImpl) {
        return oppTrustDefenderManagerImpl;
    }

    public c provideParkContextService(ParkContextServiceImpl parkContextServiceImpl) {
        return parkContextServiceImpl;
    }

    ReviewAndPurchasePresenter provideReviewAndPurchasePresenter(ReviewAndPurchasePresenterImpl reviewAndPurchasePresenterImpl) {
        return reviewAndPurchasePresenterImpl;
    }

    @Named("OppDineTrustDefender")
    public TrustDefenderMobile provideTrustDefenderMobile() {
        return new TrustDefenderMobile();
    }
}
