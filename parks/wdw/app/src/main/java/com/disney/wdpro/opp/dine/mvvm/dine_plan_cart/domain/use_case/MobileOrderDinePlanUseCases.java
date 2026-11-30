package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.DisplayAllUnavailableUseCase;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0007HÆ\u0003J\t\u0010;\u001a\u00020\tHÆ\u0003J\t\u0010<\u001a\u00020\u000bHÆ\u0003J\t\u0010=\u001a\u00020\rHÆ\u0003J\t\u0010>\u001a\u00020\u000fHÆ\u0003J\t\u0010?\u001a\u00020\u0011HÆ\u0003J\t\u0010@\u001a\u00020\u0013HÆ\u0003J\t\u0010A\u001a\u00020\u0015HÆ\u0003J\t\u0010B\u001a\u00020\u0017HÆ\u0003J\t\u0010C\u001a\u00020\u0019HÆ\u0003J\t\u0010D\u001a\u00020\u001bHÆ\u0003J\u008b\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bHÆ\u0001J\u0013\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010I\u001a\u00020JHÖ\u0001J\t\u0010K\u001a\u00020LHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006M"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanUseCases;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "applicabilityUSeCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DinePlanApplicabilityUseCase;", "buildDinePlanCartModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildDinePlanViewModelUseCase;", "deleteProductUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DeleteProductUseCase;", "fetchProfileUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartFetchProfileUseCase;", "orderTotalUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartOrderTotalUseCase;", "inventoryCheckUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase;", "getAllCartEntriesIdUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetAllCartEntriesIdUseCase;", "buildHeaderWithSizeUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildHeaderWithCartSizeUseCase;", "getCartEntryUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetCartEntryUseCase;", "getUpsellUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetUpsellProductUseCase;", "buildFacilityAndGuestCouponMapUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildFacilityAndGuestCouponMapUseCase;", "allUnavailableUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/DisplayAllUnavailableUseCase;", "pendingCartOptimizationUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/CartOptimizationNeededUseCase;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DinePlanApplicabilityUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildDinePlanViewModelUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DeleteProductUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartFetchProfileUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartOrderTotalUseCase;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetAllCartEntriesIdUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildHeaderWithCartSizeUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetCartEntryUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetUpsellProductUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildFacilityAndGuestCouponMapUseCase;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/DisplayAllUnavailableUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/CartOptimizationNeededUseCase;)V", "getApplicabilityUSeCase", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DinePlanApplicabilityUseCase;", "getBuildDinePlanCartModel", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildDinePlanViewModelUseCase;", "getDeleteProductUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DeleteProductUseCase;", "getFetchProfileUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartFetchProfileUseCase;", "getOrderTotalUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartOrderTotalUseCase;", "getInventoryCheckUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase;", "getGetAllCartEntriesIdUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetAllCartEntriesIdUseCase;", "getBuildHeaderWithSizeUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildHeaderWithCartSizeUseCase;", "getGetCartEntryUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetCartEntryUseCase;", "getGetUpsellUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetUpsellProductUseCase;", "getBuildFacilityAndGuestCouponMapUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildFacilityAndGuestCouponMapUseCase;", "getAllUnavailableUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/DisplayAllUnavailableUseCase;", "getPendingCartOptimizationUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/CartOptimizationNeededUseCase;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderDinePlanUseCases {
    public static final int $stable = 8;

    @NotNull
    private final DisplayAllUnavailableUseCase allUnavailableUseCase;

    @NotNull
    private final DinePlanApplicabilityUseCase applicabilityUSeCase;

    @NotNull
    private final BuildDinePlanViewModelUseCase buildDinePlanCartModel;

    @NotNull
    private final BuildFacilityAndGuestCouponMapUseCase buildFacilityAndGuestCouponMapUseCase;

    @NotNull
    private final BuildHeaderWithCartSizeUseCase buildHeaderWithSizeUseCase;

    @NotNull
    private final DeleteProductUseCase deleteProductUseCase;

    @NotNull
    private final MobileOrderDinePlanCartFetchProfileUseCase fetchProfileUseCase;

    @NotNull
    private final GetAllCartEntriesIdUseCase getAllCartEntriesIdUseCase;

    @NotNull
    private final GetCartEntryUseCase getCartEntryUseCase;

    @NotNull
    private final GetUpsellProductUseCase getUpsellUseCase;

    @NotNull
    private final InventoryCheckUseCase inventoryCheckUseCase;

    @NotNull
    private final MobileOrderDinePlanCartOrderTotalUseCase orderTotalUseCase;

    @NotNull
    private final CartOptimizationNeededUseCase pendingCartOptimizationUseCase;

    public MobileOrderDinePlanUseCases(@NotNull DinePlanApplicabilityUseCase dinePlanApplicabilityUseCase, @NotNull BuildDinePlanViewModelUseCase buildDinePlanViewModelUseCase, @NotNull DeleteProductUseCase deleteProductUseCase, @NotNull MobileOrderDinePlanCartFetchProfileUseCase mobileOrderDinePlanCartFetchProfileUseCase, @NotNull MobileOrderDinePlanCartOrderTotalUseCase mobileOrderDinePlanCartOrderTotalUseCase, @NotNull InventoryCheckUseCase inventoryCheckUseCase, @NotNull GetAllCartEntriesIdUseCase getAllCartEntriesIdUseCase, @NotNull BuildHeaderWithCartSizeUseCase buildHeaderWithCartSizeUseCase, @NotNull GetCartEntryUseCase getCartEntryUseCase, @NotNull GetUpsellProductUseCase getUpsellProductUseCase, @NotNull BuildFacilityAndGuestCouponMapUseCase buildFacilityAndGuestCouponMapUseCase, @NotNull DisplayAllUnavailableUseCase displayAllUnavailableUseCase, @NotNull CartOptimizationNeededUseCase cartOptimizationNeededUseCase) {
        Intrinsics.checkNotNullParameter(dinePlanApplicabilityUseCase, "applicabilityUSeCase");
        Intrinsics.checkNotNullParameter(buildDinePlanViewModelUseCase, "buildDinePlanCartModel");
        Intrinsics.checkNotNullParameter(deleteProductUseCase, "deleteProductUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanCartFetchProfileUseCase, "fetchProfileUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanCartOrderTotalUseCase, "orderTotalUseCase");
        Intrinsics.checkNotNullParameter(inventoryCheckUseCase, "inventoryCheckUseCase");
        Intrinsics.checkNotNullParameter(getAllCartEntriesIdUseCase, "getAllCartEntriesIdUseCase");
        Intrinsics.checkNotNullParameter(buildHeaderWithCartSizeUseCase, "buildHeaderWithSizeUseCase");
        Intrinsics.checkNotNullParameter(getCartEntryUseCase, "getCartEntryUseCase");
        Intrinsics.checkNotNullParameter(getUpsellProductUseCase, "getUpsellUseCase");
        Intrinsics.checkNotNullParameter(buildFacilityAndGuestCouponMapUseCase, "buildFacilityAndGuestCouponMapUseCase");
        Intrinsics.checkNotNullParameter(displayAllUnavailableUseCase, "allUnavailableUseCase");
        Intrinsics.checkNotNullParameter(cartOptimizationNeededUseCase, "pendingCartOptimizationUseCase");
        this.applicabilityUSeCase = dinePlanApplicabilityUseCase;
        this.buildDinePlanCartModel = buildDinePlanViewModelUseCase;
        this.deleteProductUseCase = deleteProductUseCase;
        this.fetchProfileUseCase = mobileOrderDinePlanCartFetchProfileUseCase;
        this.orderTotalUseCase = mobileOrderDinePlanCartOrderTotalUseCase;
        this.inventoryCheckUseCase = inventoryCheckUseCase;
        this.getAllCartEntriesIdUseCase = getAllCartEntriesIdUseCase;
        this.buildHeaderWithSizeUseCase = buildHeaderWithCartSizeUseCase;
        this.getCartEntryUseCase = getCartEntryUseCase;
        this.getUpsellUseCase = getUpsellProductUseCase;
        this.buildFacilityAndGuestCouponMapUseCase = buildFacilityAndGuestCouponMapUseCase;
        this.allUnavailableUseCase = displayAllUnavailableUseCase;
        this.pendingCartOptimizationUseCase = cartOptimizationNeededUseCase;
    }

    public static /* synthetic */ MobileOrderDinePlanUseCases copy$default(MobileOrderDinePlanUseCases mobileOrderDinePlanUseCases, DinePlanApplicabilityUseCase dinePlanApplicabilityUseCase, BuildDinePlanViewModelUseCase buildDinePlanViewModelUseCase, DeleteProductUseCase deleteProductUseCase, MobileOrderDinePlanCartFetchProfileUseCase mobileOrderDinePlanCartFetchProfileUseCase, MobileOrderDinePlanCartOrderTotalUseCase mobileOrderDinePlanCartOrderTotalUseCase, InventoryCheckUseCase inventoryCheckUseCase, GetAllCartEntriesIdUseCase getAllCartEntriesIdUseCase, BuildHeaderWithCartSizeUseCase buildHeaderWithCartSizeUseCase, GetCartEntryUseCase getCartEntryUseCase, GetUpsellProductUseCase getUpsellProductUseCase, BuildFacilityAndGuestCouponMapUseCase buildFacilityAndGuestCouponMapUseCase, DisplayAllUnavailableUseCase displayAllUnavailableUseCase, CartOptimizationNeededUseCase cartOptimizationNeededUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            dinePlanApplicabilityUseCase = mobileOrderDinePlanUseCases.applicabilityUSeCase;
        }
        return mobileOrderDinePlanUseCases.copy(dinePlanApplicabilityUseCase, (i & 2) != 0 ? mobileOrderDinePlanUseCases.buildDinePlanCartModel : buildDinePlanViewModelUseCase, (i & 4) != 0 ? mobileOrderDinePlanUseCases.deleteProductUseCase : deleteProductUseCase, (i & 8) != 0 ? mobileOrderDinePlanUseCases.fetchProfileUseCase : mobileOrderDinePlanCartFetchProfileUseCase, (i & 16) != 0 ? mobileOrderDinePlanUseCases.orderTotalUseCase : mobileOrderDinePlanCartOrderTotalUseCase, (i & 32) != 0 ? mobileOrderDinePlanUseCases.inventoryCheckUseCase : inventoryCheckUseCase, (i & 64) != 0 ? mobileOrderDinePlanUseCases.getAllCartEntriesIdUseCase : getAllCartEntriesIdUseCase, (i & 128) != 0 ? mobileOrderDinePlanUseCases.buildHeaderWithSizeUseCase : buildHeaderWithCartSizeUseCase, (i & 256) != 0 ? mobileOrderDinePlanUseCases.getCartEntryUseCase : getCartEntryUseCase, (i & 512) != 0 ? mobileOrderDinePlanUseCases.getUpsellUseCase : getUpsellProductUseCase, (i & 1024) != 0 ? mobileOrderDinePlanUseCases.buildFacilityAndGuestCouponMapUseCase : buildFacilityAndGuestCouponMapUseCase, (i & 2048) != 0 ? mobileOrderDinePlanUseCases.allUnavailableUseCase : displayAllUnavailableUseCase, (i & 4096) != 0 ? mobileOrderDinePlanUseCases.pendingCartOptimizationUseCase : cartOptimizationNeededUseCase);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DinePlanApplicabilityUseCase getApplicabilityUSeCase() {
        return this.applicabilityUSeCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final GetUpsellProductUseCase getGetUpsellUseCase() {
        return this.getUpsellUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final BuildFacilityAndGuestCouponMapUseCase getBuildFacilityAndGuestCouponMapUseCase() {
        return this.buildFacilityAndGuestCouponMapUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final DisplayAllUnavailableUseCase getAllUnavailableUseCase() {
        return this.allUnavailableUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CartOptimizationNeededUseCase getPendingCartOptimizationUseCase() {
        return this.pendingCartOptimizationUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BuildDinePlanViewModelUseCase getBuildDinePlanCartModel() {
        return this.buildDinePlanCartModel;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeleteProductUseCase getDeleteProductUseCase() {
        return this.deleteProductUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MobileOrderDinePlanCartFetchProfileUseCase getFetchProfileUseCase() {
        return this.fetchProfileUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MobileOrderDinePlanCartOrderTotalUseCase getOrderTotalUseCase() {
        return this.orderTotalUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final InventoryCheckUseCase getInventoryCheckUseCase() {
        return this.inventoryCheckUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GetAllCartEntriesIdUseCase getGetAllCartEntriesIdUseCase() {
        return this.getAllCartEntriesIdUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final BuildHeaderWithCartSizeUseCase getBuildHeaderWithSizeUseCase() {
        return this.buildHeaderWithSizeUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final GetCartEntryUseCase getGetCartEntryUseCase() {
        return this.getCartEntryUseCase;
    }

    @NotNull
    public final MobileOrderDinePlanUseCases copy(@NotNull DinePlanApplicabilityUseCase applicabilityUSeCase, @NotNull BuildDinePlanViewModelUseCase buildDinePlanCartModel, @NotNull DeleteProductUseCase deleteProductUseCase, @NotNull MobileOrderDinePlanCartFetchProfileUseCase fetchProfileUseCase, @NotNull MobileOrderDinePlanCartOrderTotalUseCase orderTotalUseCase, @NotNull InventoryCheckUseCase inventoryCheckUseCase, @NotNull GetAllCartEntriesIdUseCase getAllCartEntriesIdUseCase, @NotNull BuildHeaderWithCartSizeUseCase buildHeaderWithSizeUseCase, @NotNull GetCartEntryUseCase getCartEntryUseCase, @NotNull GetUpsellProductUseCase getUpsellUseCase, @NotNull BuildFacilityAndGuestCouponMapUseCase buildFacilityAndGuestCouponMapUseCase, @NotNull DisplayAllUnavailableUseCase allUnavailableUseCase, @NotNull CartOptimizationNeededUseCase pendingCartOptimizationUseCase) {
        Intrinsics.checkNotNullParameter(applicabilityUSeCase, "applicabilityUSeCase");
        Intrinsics.checkNotNullParameter(buildDinePlanCartModel, "buildDinePlanCartModel");
        Intrinsics.checkNotNullParameter(deleteProductUseCase, "deleteProductUseCase");
        Intrinsics.checkNotNullParameter(fetchProfileUseCase, "fetchProfileUseCase");
        Intrinsics.checkNotNullParameter(orderTotalUseCase, "orderTotalUseCase");
        Intrinsics.checkNotNullParameter(inventoryCheckUseCase, "inventoryCheckUseCase");
        Intrinsics.checkNotNullParameter(getAllCartEntriesIdUseCase, "getAllCartEntriesIdUseCase");
        Intrinsics.checkNotNullParameter(buildHeaderWithSizeUseCase, "buildHeaderWithSizeUseCase");
        Intrinsics.checkNotNullParameter(getCartEntryUseCase, "getCartEntryUseCase");
        Intrinsics.checkNotNullParameter(getUpsellUseCase, "getUpsellUseCase");
        Intrinsics.checkNotNullParameter(buildFacilityAndGuestCouponMapUseCase, "buildFacilityAndGuestCouponMapUseCase");
        Intrinsics.checkNotNullParameter(allUnavailableUseCase, "allUnavailableUseCase");
        Intrinsics.checkNotNullParameter(pendingCartOptimizationUseCase, "pendingCartOptimizationUseCase");
        return new MobileOrderDinePlanUseCases(applicabilityUSeCase, buildDinePlanCartModel, deleteProductUseCase, fetchProfileUseCase, orderTotalUseCase, inventoryCheckUseCase, getAllCartEntriesIdUseCase, buildHeaderWithSizeUseCase, getCartEntryUseCase, getUpsellUseCase, buildFacilityAndGuestCouponMapUseCase, allUnavailableUseCase, pendingCartOptimizationUseCase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderDinePlanUseCases)) {
            return false;
        }
        MobileOrderDinePlanUseCases mobileOrderDinePlanUseCases = (MobileOrderDinePlanUseCases) other;
        return Intrinsics.areEqual(this.applicabilityUSeCase, mobileOrderDinePlanUseCases.applicabilityUSeCase) && Intrinsics.areEqual(this.buildDinePlanCartModel, mobileOrderDinePlanUseCases.buildDinePlanCartModel) && Intrinsics.areEqual(this.deleteProductUseCase, mobileOrderDinePlanUseCases.deleteProductUseCase) && Intrinsics.areEqual(this.fetchProfileUseCase, mobileOrderDinePlanUseCases.fetchProfileUseCase) && Intrinsics.areEqual(this.orderTotalUseCase, mobileOrderDinePlanUseCases.orderTotalUseCase) && Intrinsics.areEqual(this.inventoryCheckUseCase, mobileOrderDinePlanUseCases.inventoryCheckUseCase) && Intrinsics.areEqual(this.getAllCartEntriesIdUseCase, mobileOrderDinePlanUseCases.getAllCartEntriesIdUseCase) && Intrinsics.areEqual(this.buildHeaderWithSizeUseCase, mobileOrderDinePlanUseCases.buildHeaderWithSizeUseCase) && Intrinsics.areEqual(this.getCartEntryUseCase, mobileOrderDinePlanUseCases.getCartEntryUseCase) && Intrinsics.areEqual(this.getUpsellUseCase, mobileOrderDinePlanUseCases.getUpsellUseCase) && Intrinsics.areEqual(this.buildFacilityAndGuestCouponMapUseCase, mobileOrderDinePlanUseCases.buildFacilityAndGuestCouponMapUseCase) && Intrinsics.areEqual(this.allUnavailableUseCase, mobileOrderDinePlanUseCases.allUnavailableUseCase) && Intrinsics.areEqual(this.pendingCartOptimizationUseCase, mobileOrderDinePlanUseCases.pendingCartOptimizationUseCase);
    }

    @NotNull
    public final DisplayAllUnavailableUseCase getAllUnavailableUseCase() {
        return this.allUnavailableUseCase;
    }

    @NotNull
    public final DinePlanApplicabilityUseCase getApplicabilityUSeCase() {
        return this.applicabilityUSeCase;
    }

    @NotNull
    public final BuildDinePlanViewModelUseCase getBuildDinePlanCartModel() {
        return this.buildDinePlanCartModel;
    }

    @NotNull
    public final BuildFacilityAndGuestCouponMapUseCase getBuildFacilityAndGuestCouponMapUseCase() {
        return this.buildFacilityAndGuestCouponMapUseCase;
    }

    @NotNull
    public final BuildHeaderWithCartSizeUseCase getBuildHeaderWithSizeUseCase() {
        return this.buildHeaderWithSizeUseCase;
    }

    @NotNull
    public final DeleteProductUseCase getDeleteProductUseCase() {
        return this.deleteProductUseCase;
    }

    @NotNull
    public final MobileOrderDinePlanCartFetchProfileUseCase getFetchProfileUseCase() {
        return this.fetchProfileUseCase;
    }

    @NotNull
    public final GetAllCartEntriesIdUseCase getGetAllCartEntriesIdUseCase() {
        return this.getAllCartEntriesIdUseCase;
    }

    @NotNull
    public final GetCartEntryUseCase getGetCartEntryUseCase() {
        return this.getCartEntryUseCase;
    }

    @NotNull
    public final GetUpsellProductUseCase getGetUpsellUseCase() {
        return this.getUpsellUseCase;
    }

    @NotNull
    public final InventoryCheckUseCase getInventoryCheckUseCase() {
        return this.inventoryCheckUseCase;
    }

    @NotNull
    public final MobileOrderDinePlanCartOrderTotalUseCase getOrderTotalUseCase() {
        return this.orderTotalUseCase;
    }

    @NotNull
    public final CartOptimizationNeededUseCase getPendingCartOptimizationUseCase() {
        return this.pendingCartOptimizationUseCase;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.applicabilityUSeCase.hashCode() * 31) + this.buildDinePlanCartModel.hashCode()) * 31) + this.deleteProductUseCase.hashCode()) * 31) + this.fetchProfileUseCase.hashCode()) * 31) + this.orderTotalUseCase.hashCode()) * 31) + this.inventoryCheckUseCase.hashCode()) * 31) + this.getAllCartEntriesIdUseCase.hashCode()) * 31) + this.buildHeaderWithSizeUseCase.hashCode()) * 31) + this.getCartEntryUseCase.hashCode()) * 31) + this.getUpsellUseCase.hashCode()) * 31) + this.buildFacilityAndGuestCouponMapUseCase.hashCode()) * 31) + this.allUnavailableUseCase.hashCode()) * 31) + this.pendingCartOptimizationUseCase.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderDinePlanUseCases(applicabilityUSeCase=" + this.applicabilityUSeCase + ", buildDinePlanCartModel=" + this.buildDinePlanCartModel + ", deleteProductUseCase=" + this.deleteProductUseCase + ", fetchProfileUseCase=" + this.fetchProfileUseCase + ", orderTotalUseCase=" + this.orderTotalUseCase + ", inventoryCheckUseCase=" + this.inventoryCheckUseCase + ", getAllCartEntriesIdUseCase=" + this.getAllCartEntriesIdUseCase + ", buildHeaderWithSizeUseCase=" + this.buildHeaderWithSizeUseCase + ", getCartEntryUseCase=" + this.getCartEntryUseCase + ", getUpsellUseCase=" + this.getUpsellUseCase + ", buildFacilityAndGuestCouponMapUseCase=" + this.buildFacilityAndGuestCouponMapUseCase + ", allUnavailableUseCase=" + this.allUnavailableUseCase + ", pendingCartOptimizationUseCase=" + this.pendingCartOptimizationUseCase + ")";
    }
}
