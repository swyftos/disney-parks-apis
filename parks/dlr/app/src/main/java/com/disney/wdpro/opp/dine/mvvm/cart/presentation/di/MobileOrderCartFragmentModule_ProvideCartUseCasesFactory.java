package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.AnalyticsDataUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.BuildCartFacilityHeaderUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.BuildProductListUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CloneAndAddProductToCartUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartEntryUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.MobileOrderCartFetchProfileUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.MobileOrderCartOrderTotalUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.MobileOrderCartUseCases;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.RemoveProductFromCartUseCase;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.DisplayAllUnavailableUseCase;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragmentModule_ProvideCartUseCasesFactory implements e<MobileOrderCartUseCases> {
    private final j<AnalyticsDataUseCase> analyticsDataUseCaseProvider;
    private final j<BuildProductListUseCase> buildCartItemsUseCaseProvider;
    private final j<BuildCartFacilityHeaderUseCaseImpl> buildFacilityHeaderUseCaseProvider;
    private final j<GetCartUpsellUseCase> cartUpsellUseCaseProvider;
    private final j<CloneAndAddProductToCartUseCase> cloneAndAddProductToCartUseCaseProvider;
    private final j<DisplayAllUnavailableUseCase> displayAllUnavailableUseCaseProvider;
    private final j<MobileOrderCartFetchProfileUseCase> fetchProfileUseCaseProvider;
    private final j<GetCartEntryUseCase> getCartEntryUseCaseProvider;
    private final j<InventoryCheckUseCase> inventoryCheckUseCaseProvider;
    private final MobileOrderCartFragmentModule module;
    private final j<MobileOrderCartOrderTotalUseCase> orderTotalUseCaseProvider;
    private final j<RemoveProductFromCartUseCase> removeProductFromCartUseCaseProvider;

    private MobileOrderCartFragmentModule_ProvideCartUseCasesFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<BuildCartFacilityHeaderUseCaseImpl> jVar, j<BuildProductListUseCase> jVar2, j<CloneAndAddProductToCartUseCase> jVar3, j<RemoveProductFromCartUseCase> jVar4, j<GetCartUpsellUseCase> jVar5, j<MobileOrderCartFetchProfileUseCase> jVar6, j<MobileOrderCartOrderTotalUseCase> jVar7, j<GetCartEntryUseCase> jVar8, j<AnalyticsDataUseCase> jVar9, j<InventoryCheckUseCase> jVar10, j<DisplayAllUnavailableUseCase> jVar11) {
        this.module = mobileOrderCartFragmentModule;
        this.buildFacilityHeaderUseCaseProvider = jVar;
        this.buildCartItemsUseCaseProvider = jVar2;
        this.cloneAndAddProductToCartUseCaseProvider = jVar3;
        this.removeProductFromCartUseCaseProvider = jVar4;
        this.cartUpsellUseCaseProvider = jVar5;
        this.fetchProfileUseCaseProvider = jVar6;
        this.orderTotalUseCaseProvider = jVar7;
        this.getCartEntryUseCaseProvider = jVar8;
        this.analyticsDataUseCaseProvider = jVar9;
        this.inventoryCheckUseCaseProvider = jVar10;
        this.displayAllUnavailableUseCaseProvider = jVar11;
    }

    public static MobileOrderCartFragmentModule_ProvideCartUseCasesFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<BuildCartFacilityHeaderUseCaseImpl> jVar, j<BuildProductListUseCase> jVar2, j<CloneAndAddProductToCartUseCase> jVar3, j<RemoveProductFromCartUseCase> jVar4, j<GetCartUpsellUseCase> jVar5, j<MobileOrderCartFetchProfileUseCase> jVar6, j<MobileOrderCartOrderTotalUseCase> jVar7, j<GetCartEntryUseCase> jVar8, j<AnalyticsDataUseCase> jVar9, j<InventoryCheckUseCase> jVar10, j<DisplayAllUnavailableUseCase> jVar11) {
        return new MobileOrderCartFragmentModule_ProvideCartUseCasesFactory(mobileOrderCartFragmentModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static MobileOrderCartUseCases provideCartUseCases(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, BuildCartFacilityHeaderUseCaseImpl buildCartFacilityHeaderUseCaseImpl, BuildProductListUseCase buildProductListUseCase, CloneAndAddProductToCartUseCase cloneAndAddProductToCartUseCase, RemoveProductFromCartUseCase removeProductFromCartUseCase, GetCartUpsellUseCase getCartUpsellUseCase, MobileOrderCartFetchProfileUseCase mobileOrderCartFetchProfileUseCase, MobileOrderCartOrderTotalUseCase mobileOrderCartOrderTotalUseCase, GetCartEntryUseCase getCartEntryUseCase, AnalyticsDataUseCase analyticsDataUseCase, InventoryCheckUseCase inventoryCheckUseCase, DisplayAllUnavailableUseCase displayAllUnavailableUseCase) {
        return (MobileOrderCartUseCases) i.e(mobileOrderCartFragmentModule.provideCartUseCases(buildCartFacilityHeaderUseCaseImpl, buildProductListUseCase, cloneAndAddProductToCartUseCase, removeProductFromCartUseCase, getCartUpsellUseCase, mobileOrderCartFetchProfileUseCase, mobileOrderCartOrderTotalUseCase, getCartEntryUseCase, analyticsDataUseCase, inventoryCheckUseCase, displayAllUnavailableUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderCartUseCases m56get() {
        return provideCartUseCases(this.module, (BuildCartFacilityHeaderUseCaseImpl) this.buildFacilityHeaderUseCaseProvider.get(), (BuildProductListUseCase) this.buildCartItemsUseCaseProvider.get(), (CloneAndAddProductToCartUseCase) this.cloneAndAddProductToCartUseCaseProvider.get(), (RemoveProductFromCartUseCase) this.removeProductFromCartUseCaseProvider.get(), (GetCartUpsellUseCase) this.cartUpsellUseCaseProvider.get(), (MobileOrderCartFetchProfileUseCase) this.fetchProfileUseCaseProvider.get(), (MobileOrderCartOrderTotalUseCase) this.orderTotalUseCaseProvider.get(), (GetCartEntryUseCase) this.getCartEntryUseCaseProvider.get(), (AnalyticsDataUseCase) this.analyticsDataUseCaseProvider.get(), (InventoryCheckUseCase) this.inventoryCheckUseCaseProvider.get(), (DisplayAllUnavailableUseCase) this.displayAllUnavailableUseCaseProvider.get());
    }
}
