package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.BuildDinePlanViewModelUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.BuildFacilityAndGuestCouponMapUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.BuildHeaderWithCartSizeUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.CartOptimizationNeededUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DeleteProductUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.GetAllCartEntriesIdUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.GetCartEntryUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.GetUpsellProductUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.MobileOrderDinePlanCartFetchProfileUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.MobileOrderDinePlanCartOrderTotalUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.MobileOrderDinePlanUseCases;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.DisplayAllUnavailableUseCase;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartFragmentModule_ProvideUseCasesFactory implements e<MobileOrderDinePlanUseCases> {
    private final j<DisplayAllUnavailableUseCase> allUnavailableUseCaseProvider;
    private final j<DinePlanApplicabilityUseCase> applicabilityProvider;
    private final j<BuildFacilityAndGuestCouponMapUseCase> buildFacilityAndGuestCouponMapUseCaseProvider;
    private final j<BuildHeaderWithCartSizeUseCase> buildHeaderWithSizeUseCaseProvider;
    private final j<BuildDinePlanViewModelUseCase> buildModelProvider;
    private final j<DeleteProductUseCase> deleteProductProvider;
    private final j<MobileOrderDinePlanCartFetchProfileUseCase> fetchProfileProvider;
    private final j<GetAllCartEntriesIdUseCase> getAllCartEntriesIdUseCaseProvider;
    private final j<GetCartEntryUseCase> getCartEntryUseCaseProvider;
    private final j<GetUpsellProductUseCase> getUpsellUseCaseProvider;
    private final j<InventoryCheckUseCase> inventoryCheckUseCaseProvider;
    private final MobileOrderDinePlanCartFragmentModule module;
    private final j<MobileOrderDinePlanCartOrderTotalUseCase> orderTotalUseCaseProvider;
    private final j<CartOptimizationNeededUseCase> pendingCartOptimizationUseCaseProvider;

    private MobileOrderDinePlanCartFragmentModule_ProvideUseCasesFactory(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<DinePlanApplicabilityUseCase> jVar, j<BuildDinePlanViewModelUseCase> jVar2, j<DeleteProductUseCase> jVar3, j<MobileOrderDinePlanCartOrderTotalUseCase> jVar4, j<MobileOrderDinePlanCartFetchProfileUseCase> jVar5, j<InventoryCheckUseCase> jVar6, j<GetAllCartEntriesIdUseCase> jVar7, j<BuildHeaderWithCartSizeUseCase> jVar8, j<GetCartEntryUseCase> jVar9, j<GetUpsellProductUseCase> jVar10, j<BuildFacilityAndGuestCouponMapUseCase> jVar11, j<DisplayAllUnavailableUseCase> jVar12, j<CartOptimizationNeededUseCase> jVar13) {
        this.module = mobileOrderDinePlanCartFragmentModule;
        this.applicabilityProvider = jVar;
        this.buildModelProvider = jVar2;
        this.deleteProductProvider = jVar3;
        this.orderTotalUseCaseProvider = jVar4;
        this.fetchProfileProvider = jVar5;
        this.inventoryCheckUseCaseProvider = jVar6;
        this.getAllCartEntriesIdUseCaseProvider = jVar7;
        this.buildHeaderWithSizeUseCaseProvider = jVar8;
        this.getCartEntryUseCaseProvider = jVar9;
        this.getUpsellUseCaseProvider = jVar10;
        this.buildFacilityAndGuestCouponMapUseCaseProvider = jVar11;
        this.allUnavailableUseCaseProvider = jVar12;
        this.pendingCartOptimizationUseCaseProvider = jVar13;
    }

    public static MobileOrderDinePlanCartFragmentModule_ProvideUseCasesFactory create(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<DinePlanApplicabilityUseCase> jVar, j<BuildDinePlanViewModelUseCase> jVar2, j<DeleteProductUseCase> jVar3, j<MobileOrderDinePlanCartOrderTotalUseCase> jVar4, j<MobileOrderDinePlanCartFetchProfileUseCase> jVar5, j<InventoryCheckUseCase> jVar6, j<GetAllCartEntriesIdUseCase> jVar7, j<BuildHeaderWithCartSizeUseCase> jVar8, j<GetCartEntryUseCase> jVar9, j<GetUpsellProductUseCase> jVar10, j<BuildFacilityAndGuestCouponMapUseCase> jVar11, j<DisplayAllUnavailableUseCase> jVar12, j<CartOptimizationNeededUseCase> jVar13) {
        return new MobileOrderDinePlanCartFragmentModule_ProvideUseCasesFactory(mobileOrderDinePlanCartFragmentModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static MobileOrderDinePlanUseCases provideUseCases(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, DinePlanApplicabilityUseCase dinePlanApplicabilityUseCase, BuildDinePlanViewModelUseCase buildDinePlanViewModelUseCase, DeleteProductUseCase deleteProductUseCase, MobileOrderDinePlanCartOrderTotalUseCase mobileOrderDinePlanCartOrderTotalUseCase, MobileOrderDinePlanCartFetchProfileUseCase mobileOrderDinePlanCartFetchProfileUseCase, InventoryCheckUseCase inventoryCheckUseCase, GetAllCartEntriesIdUseCase getAllCartEntriesIdUseCase, BuildHeaderWithCartSizeUseCase buildHeaderWithCartSizeUseCase, GetCartEntryUseCase getCartEntryUseCase, GetUpsellProductUseCase getUpsellProductUseCase, BuildFacilityAndGuestCouponMapUseCase buildFacilityAndGuestCouponMapUseCase, DisplayAllUnavailableUseCase displayAllUnavailableUseCase, CartOptimizationNeededUseCase cartOptimizationNeededUseCase) {
        return (MobileOrderDinePlanUseCases) i.e(mobileOrderDinePlanCartFragmentModule.provideUseCases(dinePlanApplicabilityUseCase, buildDinePlanViewModelUseCase, deleteProductUseCase, mobileOrderDinePlanCartOrderTotalUseCase, mobileOrderDinePlanCartFetchProfileUseCase, inventoryCheckUseCase, getAllCartEntriesIdUseCase, buildHeaderWithCartSizeUseCase, getCartEntryUseCase, getUpsellProductUseCase, buildFacilityAndGuestCouponMapUseCase, displayAllUnavailableUseCase, cartOptimizationNeededUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDinePlanUseCases m139get() {
        return provideUseCases(this.module, (DinePlanApplicabilityUseCase) this.applicabilityProvider.get(), (BuildDinePlanViewModelUseCase) this.buildModelProvider.get(), (DeleteProductUseCase) this.deleteProductProvider.get(), (MobileOrderDinePlanCartOrderTotalUseCase) this.orderTotalUseCaseProvider.get(), (MobileOrderDinePlanCartFetchProfileUseCase) this.fetchProfileProvider.get(), (InventoryCheckUseCase) this.inventoryCheckUseCaseProvider.get(), (GetAllCartEntriesIdUseCase) this.getAllCartEntriesIdUseCaseProvider.get(), (BuildHeaderWithCartSizeUseCase) this.buildHeaderWithSizeUseCaseProvider.get(), (GetCartEntryUseCase) this.getCartEntryUseCaseProvider.get(), (GetUpsellProductUseCase) this.getUpsellUseCaseProvider.get(), (BuildFacilityAndGuestCouponMapUseCase) this.buildFacilityAndGuestCouponMapUseCaseProvider.get(), (DisplayAllUnavailableUseCase) this.allUnavailableUseCaseProvider.get(), (CartOptimizationNeededUseCase) this.pendingCartOptimizationUseCaseProvider.get());
    }
}
