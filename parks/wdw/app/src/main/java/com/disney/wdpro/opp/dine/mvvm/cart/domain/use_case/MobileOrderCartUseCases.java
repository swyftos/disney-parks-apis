package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.commons.use_case.BaseBuildFacilityHeaderUseCase;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.DisplayAllUnavailableUseCase;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\t\u00108\u001a\u00020\u000bHÆ\u0003J\t\u00109\u001a\u00020\rHÆ\u0003J\t\u0010:\u001a\u00020\u000fHÆ\u0003J\t\u0010;\u001a\u00020\u0011HÆ\u0003J\t\u0010<\u001a\u00020\u0013HÆ\u0003J\t\u0010=\u001a\u00020\u0015HÆ\u0003J\t\u0010>\u001a\u00020\u0017HÆ\u0003J\t\u0010?\u001a\u00020\u0019HÆ\u0003J\u0081\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019HÆ\u0001J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020GHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b2\u00103¨\u0006H"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartUseCases;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "buildFacilityHeaderUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/commons/use_case/BaseBuildFacilityHeaderUseCase;", "buildCartItemsUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildProductListUseCase;", "cartUpsellUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase;", "cloneAndAddProductToCartUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CloneAndAddProductToCartUseCase;", "removeProductFromCartUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/RemoveProductFromCartUseCase;", "fetchProfileUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartFetchProfileUseCase;", "orderTotalUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartOrderTotalUseCase;", "getCartEntryUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartEntryUseCase;", "analyticsDataUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/AnalyticsDataUseCase;", "cartItemsSorterUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CartItemsSorterUseCase;", "inventoryCheckUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase;", "displayAllUnavailableUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/DisplayAllUnavailableUseCase;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/commons/use_case/BaseBuildFacilityHeaderUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildProductListUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CloneAndAddProductToCartUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/RemoveProductFromCartUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartFetchProfileUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartOrderTotalUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartEntryUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/AnalyticsDataUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CartItemsSorterUseCase;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/DisplayAllUnavailableUseCase;)V", "getBuildFacilityHeaderUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/commons/use_case/BaseBuildFacilityHeaderUseCase;", "getBuildCartItemsUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildProductListUseCase;", "getCartUpsellUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase;", "getCloneAndAddProductToCartUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CloneAndAddProductToCartUseCase;", "getRemoveProductFromCartUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/RemoveProductFromCartUseCase;", "getFetchProfileUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartFetchProfileUseCase;", "getOrderTotalUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartOrderTotalUseCase;", "getGetCartEntryUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartEntryUseCase;", "getAnalyticsDataUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/AnalyticsDataUseCase;", "getCartItemsSorterUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CartItemsSorterUseCase;", "getInventoryCheckUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase;", "getDisplayAllUnavailableUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/DisplayAllUnavailableUseCase;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderCartUseCases {
    public static final int $stable = 8;

    @NotNull
    private final AnalyticsDataUseCase analyticsDataUseCase;

    @NotNull
    private final BuildProductListUseCase buildCartItemsUseCase;

    @NotNull
    private final BaseBuildFacilityHeaderUseCase buildFacilityHeaderUseCase;

    @NotNull
    private final CartItemsSorterUseCase cartItemsSorterUseCase;

    @NotNull
    private final GetCartUpsellUseCase cartUpsellUseCase;

    @NotNull
    private final CloneAndAddProductToCartUseCase cloneAndAddProductToCartUseCase;

    @NotNull
    private final DisplayAllUnavailableUseCase displayAllUnavailableUseCase;

    @NotNull
    private final MobileOrderCartFetchProfileUseCase fetchProfileUseCase;

    @NotNull
    private final GetCartEntryUseCase getCartEntryUseCase;

    @NotNull
    private final InventoryCheckUseCase inventoryCheckUseCase;

    @NotNull
    private final MobileOrderCartOrderTotalUseCase orderTotalUseCase;

    @NotNull
    private final RemoveProductFromCartUseCase removeProductFromCartUseCase;

    public MobileOrderCartUseCases(@NotNull BaseBuildFacilityHeaderUseCase baseBuildFacilityHeaderUseCase, @NotNull BuildProductListUseCase buildProductListUseCase, @NotNull GetCartUpsellUseCase getCartUpsellUseCase, @NotNull CloneAndAddProductToCartUseCase cloneAndAddProductToCartUseCase, @NotNull RemoveProductFromCartUseCase removeProductFromCartUseCase, @NotNull MobileOrderCartFetchProfileUseCase mobileOrderCartFetchProfileUseCase, @NotNull MobileOrderCartOrderTotalUseCase mobileOrderCartOrderTotalUseCase, @NotNull GetCartEntryUseCase getCartEntryUseCase, @NotNull AnalyticsDataUseCase analyticsDataUseCase, @NotNull CartItemsSorterUseCase cartItemsSorterUseCase, @NotNull InventoryCheckUseCase inventoryCheckUseCase, @NotNull DisplayAllUnavailableUseCase displayAllUnavailableUseCase) {
        Intrinsics.checkNotNullParameter(baseBuildFacilityHeaderUseCase, "buildFacilityHeaderUseCase");
        Intrinsics.checkNotNullParameter(buildProductListUseCase, "buildCartItemsUseCase");
        Intrinsics.checkNotNullParameter(getCartUpsellUseCase, "cartUpsellUseCase");
        Intrinsics.checkNotNullParameter(cloneAndAddProductToCartUseCase, "cloneAndAddProductToCartUseCase");
        Intrinsics.checkNotNullParameter(removeProductFromCartUseCase, "removeProductFromCartUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderCartFetchProfileUseCase, "fetchProfileUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderCartOrderTotalUseCase, "orderTotalUseCase");
        Intrinsics.checkNotNullParameter(getCartEntryUseCase, "getCartEntryUseCase");
        Intrinsics.checkNotNullParameter(analyticsDataUseCase, "analyticsDataUseCase");
        Intrinsics.checkNotNullParameter(cartItemsSorterUseCase, "cartItemsSorterUseCase");
        Intrinsics.checkNotNullParameter(inventoryCheckUseCase, "inventoryCheckUseCase");
        Intrinsics.checkNotNullParameter(displayAllUnavailableUseCase, "displayAllUnavailableUseCase");
        this.buildFacilityHeaderUseCase = baseBuildFacilityHeaderUseCase;
        this.buildCartItemsUseCase = buildProductListUseCase;
        this.cartUpsellUseCase = getCartUpsellUseCase;
        this.cloneAndAddProductToCartUseCase = cloneAndAddProductToCartUseCase;
        this.removeProductFromCartUseCase = removeProductFromCartUseCase;
        this.fetchProfileUseCase = mobileOrderCartFetchProfileUseCase;
        this.orderTotalUseCase = mobileOrderCartOrderTotalUseCase;
        this.getCartEntryUseCase = getCartEntryUseCase;
        this.analyticsDataUseCase = analyticsDataUseCase;
        this.cartItemsSorterUseCase = cartItemsSorterUseCase;
        this.inventoryCheckUseCase = inventoryCheckUseCase;
        this.displayAllUnavailableUseCase = displayAllUnavailableUseCase;
    }

    public static /* synthetic */ MobileOrderCartUseCases copy$default(MobileOrderCartUseCases mobileOrderCartUseCases, BaseBuildFacilityHeaderUseCase baseBuildFacilityHeaderUseCase, BuildProductListUseCase buildProductListUseCase, GetCartUpsellUseCase getCartUpsellUseCase, CloneAndAddProductToCartUseCase cloneAndAddProductToCartUseCase, RemoveProductFromCartUseCase removeProductFromCartUseCase, MobileOrderCartFetchProfileUseCase mobileOrderCartFetchProfileUseCase, MobileOrderCartOrderTotalUseCase mobileOrderCartOrderTotalUseCase, GetCartEntryUseCase getCartEntryUseCase, AnalyticsDataUseCase analyticsDataUseCase, CartItemsSorterUseCase cartItemsSorterUseCase, InventoryCheckUseCase inventoryCheckUseCase, DisplayAllUnavailableUseCase displayAllUnavailableUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            baseBuildFacilityHeaderUseCase = mobileOrderCartUseCases.buildFacilityHeaderUseCase;
        }
        if ((i & 2) != 0) {
            buildProductListUseCase = mobileOrderCartUseCases.buildCartItemsUseCase;
        }
        if ((i & 4) != 0) {
            getCartUpsellUseCase = mobileOrderCartUseCases.cartUpsellUseCase;
        }
        if ((i & 8) != 0) {
            cloneAndAddProductToCartUseCase = mobileOrderCartUseCases.cloneAndAddProductToCartUseCase;
        }
        if ((i & 16) != 0) {
            removeProductFromCartUseCase = mobileOrderCartUseCases.removeProductFromCartUseCase;
        }
        if ((i & 32) != 0) {
            mobileOrderCartFetchProfileUseCase = mobileOrderCartUseCases.fetchProfileUseCase;
        }
        if ((i & 64) != 0) {
            mobileOrderCartOrderTotalUseCase = mobileOrderCartUseCases.orderTotalUseCase;
        }
        if ((i & 128) != 0) {
            getCartEntryUseCase = mobileOrderCartUseCases.getCartEntryUseCase;
        }
        if ((i & 256) != 0) {
            analyticsDataUseCase = mobileOrderCartUseCases.analyticsDataUseCase;
        }
        if ((i & 512) != 0) {
            cartItemsSorterUseCase = mobileOrderCartUseCases.cartItemsSorterUseCase;
        }
        if ((i & 1024) != 0) {
            inventoryCheckUseCase = mobileOrderCartUseCases.inventoryCheckUseCase;
        }
        if ((i & 2048) != 0) {
            displayAllUnavailableUseCase = mobileOrderCartUseCases.displayAllUnavailableUseCase;
        }
        InventoryCheckUseCase inventoryCheckUseCase2 = inventoryCheckUseCase;
        DisplayAllUnavailableUseCase displayAllUnavailableUseCase2 = displayAllUnavailableUseCase;
        AnalyticsDataUseCase analyticsDataUseCase2 = analyticsDataUseCase;
        CartItemsSorterUseCase cartItemsSorterUseCase2 = cartItemsSorterUseCase;
        MobileOrderCartOrderTotalUseCase mobileOrderCartOrderTotalUseCase2 = mobileOrderCartOrderTotalUseCase;
        GetCartEntryUseCase getCartEntryUseCase2 = getCartEntryUseCase;
        RemoveProductFromCartUseCase removeProductFromCartUseCase2 = removeProductFromCartUseCase;
        MobileOrderCartFetchProfileUseCase mobileOrderCartFetchProfileUseCase2 = mobileOrderCartFetchProfileUseCase;
        return mobileOrderCartUseCases.copy(baseBuildFacilityHeaderUseCase, buildProductListUseCase, getCartUpsellUseCase, cloneAndAddProductToCartUseCase, removeProductFromCartUseCase2, mobileOrderCartFetchProfileUseCase2, mobileOrderCartOrderTotalUseCase2, getCartEntryUseCase2, analyticsDataUseCase2, cartItemsSorterUseCase2, inventoryCheckUseCase2, displayAllUnavailableUseCase2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BaseBuildFacilityHeaderUseCase getBuildFacilityHeaderUseCase() {
        return this.buildFacilityHeaderUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CartItemsSorterUseCase getCartItemsSorterUseCase() {
        return this.cartItemsSorterUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final InventoryCheckUseCase getInventoryCheckUseCase() {
        return this.inventoryCheckUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final DisplayAllUnavailableUseCase getDisplayAllUnavailableUseCase() {
        return this.displayAllUnavailableUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BuildProductListUseCase getBuildCartItemsUseCase() {
        return this.buildCartItemsUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GetCartUpsellUseCase getCartUpsellUseCase() {
        return this.cartUpsellUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CloneAndAddProductToCartUseCase getCloneAndAddProductToCartUseCase() {
        return this.cloneAndAddProductToCartUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RemoveProductFromCartUseCase getRemoveProductFromCartUseCase() {
        return this.removeProductFromCartUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MobileOrderCartFetchProfileUseCase getFetchProfileUseCase() {
        return this.fetchProfileUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MobileOrderCartOrderTotalUseCase getOrderTotalUseCase() {
        return this.orderTotalUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final GetCartEntryUseCase getGetCartEntryUseCase() {
        return this.getCartEntryUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final AnalyticsDataUseCase getAnalyticsDataUseCase() {
        return this.analyticsDataUseCase;
    }

    @NotNull
    public final MobileOrderCartUseCases copy(@NotNull BaseBuildFacilityHeaderUseCase buildFacilityHeaderUseCase, @NotNull BuildProductListUseCase buildCartItemsUseCase, @NotNull GetCartUpsellUseCase cartUpsellUseCase, @NotNull CloneAndAddProductToCartUseCase cloneAndAddProductToCartUseCase, @NotNull RemoveProductFromCartUseCase removeProductFromCartUseCase, @NotNull MobileOrderCartFetchProfileUseCase fetchProfileUseCase, @NotNull MobileOrderCartOrderTotalUseCase orderTotalUseCase, @NotNull GetCartEntryUseCase getCartEntryUseCase, @NotNull AnalyticsDataUseCase analyticsDataUseCase, @NotNull CartItemsSorterUseCase cartItemsSorterUseCase, @NotNull InventoryCheckUseCase inventoryCheckUseCase, @NotNull DisplayAllUnavailableUseCase displayAllUnavailableUseCase) {
        Intrinsics.checkNotNullParameter(buildFacilityHeaderUseCase, "buildFacilityHeaderUseCase");
        Intrinsics.checkNotNullParameter(buildCartItemsUseCase, "buildCartItemsUseCase");
        Intrinsics.checkNotNullParameter(cartUpsellUseCase, "cartUpsellUseCase");
        Intrinsics.checkNotNullParameter(cloneAndAddProductToCartUseCase, "cloneAndAddProductToCartUseCase");
        Intrinsics.checkNotNullParameter(removeProductFromCartUseCase, "removeProductFromCartUseCase");
        Intrinsics.checkNotNullParameter(fetchProfileUseCase, "fetchProfileUseCase");
        Intrinsics.checkNotNullParameter(orderTotalUseCase, "orderTotalUseCase");
        Intrinsics.checkNotNullParameter(getCartEntryUseCase, "getCartEntryUseCase");
        Intrinsics.checkNotNullParameter(analyticsDataUseCase, "analyticsDataUseCase");
        Intrinsics.checkNotNullParameter(cartItemsSorterUseCase, "cartItemsSorterUseCase");
        Intrinsics.checkNotNullParameter(inventoryCheckUseCase, "inventoryCheckUseCase");
        Intrinsics.checkNotNullParameter(displayAllUnavailableUseCase, "displayAllUnavailableUseCase");
        return new MobileOrderCartUseCases(buildFacilityHeaderUseCase, buildCartItemsUseCase, cartUpsellUseCase, cloneAndAddProductToCartUseCase, removeProductFromCartUseCase, fetchProfileUseCase, orderTotalUseCase, getCartEntryUseCase, analyticsDataUseCase, cartItemsSorterUseCase, inventoryCheckUseCase, displayAllUnavailableUseCase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderCartUseCases)) {
            return false;
        }
        MobileOrderCartUseCases mobileOrderCartUseCases = (MobileOrderCartUseCases) other;
        return Intrinsics.areEqual(this.buildFacilityHeaderUseCase, mobileOrderCartUseCases.buildFacilityHeaderUseCase) && Intrinsics.areEqual(this.buildCartItemsUseCase, mobileOrderCartUseCases.buildCartItemsUseCase) && Intrinsics.areEqual(this.cartUpsellUseCase, mobileOrderCartUseCases.cartUpsellUseCase) && Intrinsics.areEqual(this.cloneAndAddProductToCartUseCase, mobileOrderCartUseCases.cloneAndAddProductToCartUseCase) && Intrinsics.areEqual(this.removeProductFromCartUseCase, mobileOrderCartUseCases.removeProductFromCartUseCase) && Intrinsics.areEqual(this.fetchProfileUseCase, mobileOrderCartUseCases.fetchProfileUseCase) && Intrinsics.areEqual(this.orderTotalUseCase, mobileOrderCartUseCases.orderTotalUseCase) && Intrinsics.areEqual(this.getCartEntryUseCase, mobileOrderCartUseCases.getCartEntryUseCase) && Intrinsics.areEqual(this.analyticsDataUseCase, mobileOrderCartUseCases.analyticsDataUseCase) && Intrinsics.areEqual(this.cartItemsSorterUseCase, mobileOrderCartUseCases.cartItemsSorterUseCase) && Intrinsics.areEqual(this.inventoryCheckUseCase, mobileOrderCartUseCases.inventoryCheckUseCase) && Intrinsics.areEqual(this.displayAllUnavailableUseCase, mobileOrderCartUseCases.displayAllUnavailableUseCase);
    }

    @NotNull
    public final AnalyticsDataUseCase getAnalyticsDataUseCase() {
        return this.analyticsDataUseCase;
    }

    @NotNull
    public final BuildProductListUseCase getBuildCartItemsUseCase() {
        return this.buildCartItemsUseCase;
    }

    @NotNull
    public final BaseBuildFacilityHeaderUseCase getBuildFacilityHeaderUseCase() {
        return this.buildFacilityHeaderUseCase;
    }

    @NotNull
    public final CartItemsSorterUseCase getCartItemsSorterUseCase() {
        return this.cartItemsSorterUseCase;
    }

    @NotNull
    public final GetCartUpsellUseCase getCartUpsellUseCase() {
        return this.cartUpsellUseCase;
    }

    @NotNull
    public final CloneAndAddProductToCartUseCase getCloneAndAddProductToCartUseCase() {
        return this.cloneAndAddProductToCartUseCase;
    }

    @NotNull
    public final DisplayAllUnavailableUseCase getDisplayAllUnavailableUseCase() {
        return this.displayAllUnavailableUseCase;
    }

    @NotNull
    public final MobileOrderCartFetchProfileUseCase getFetchProfileUseCase() {
        return this.fetchProfileUseCase;
    }

    @NotNull
    public final GetCartEntryUseCase getGetCartEntryUseCase() {
        return this.getCartEntryUseCase;
    }

    @NotNull
    public final InventoryCheckUseCase getInventoryCheckUseCase() {
        return this.inventoryCheckUseCase;
    }

    @NotNull
    public final MobileOrderCartOrderTotalUseCase getOrderTotalUseCase() {
        return this.orderTotalUseCase;
    }

    @NotNull
    public final RemoveProductFromCartUseCase getRemoveProductFromCartUseCase() {
        return this.removeProductFromCartUseCase;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.buildFacilityHeaderUseCase.hashCode() * 31) + this.buildCartItemsUseCase.hashCode()) * 31) + this.cartUpsellUseCase.hashCode()) * 31) + this.cloneAndAddProductToCartUseCase.hashCode()) * 31) + this.removeProductFromCartUseCase.hashCode()) * 31) + this.fetchProfileUseCase.hashCode()) * 31) + this.orderTotalUseCase.hashCode()) * 31) + this.getCartEntryUseCase.hashCode()) * 31) + this.analyticsDataUseCase.hashCode()) * 31) + this.cartItemsSorterUseCase.hashCode()) * 31) + this.inventoryCheckUseCase.hashCode()) * 31) + this.displayAllUnavailableUseCase.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderCartUseCases(buildFacilityHeaderUseCase=" + this.buildFacilityHeaderUseCase + ", buildCartItemsUseCase=" + this.buildCartItemsUseCase + ", cartUpsellUseCase=" + this.cartUpsellUseCase + ", cloneAndAddProductToCartUseCase=" + this.cloneAndAddProductToCartUseCase + ", removeProductFromCartUseCase=" + this.removeProductFromCartUseCase + ", fetchProfileUseCase=" + this.fetchProfileUseCase + ", orderTotalUseCase=" + this.orderTotalUseCase + ", getCartEntryUseCase=" + this.getCartEntryUseCase + ", analyticsDataUseCase=" + this.analyticsDataUseCase + ", cartItemsSorterUseCase=" + this.cartItemsSorterUseCase + ", inventoryCheckUseCase=" + this.inventoryCheckUseCase + ", displayAllUnavailableUseCase=" + this.displayAllUnavailableUseCase + ")";
    }
}
