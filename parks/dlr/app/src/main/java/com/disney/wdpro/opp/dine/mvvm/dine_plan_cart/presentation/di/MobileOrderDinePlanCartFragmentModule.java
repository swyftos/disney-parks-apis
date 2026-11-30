package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorderImpl;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.di.MobileOrderCartSharedModule;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.data.api.applicability.ApplicabilityApi;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.data.api.applicability.ApplicabilityApiImpl;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepositoryImpl;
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
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEventsImpl;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalyticsImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryBodyBuilder;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryBodyBuilderImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryCheckApi;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryCheckApiImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepositoryImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.DisplayAllUnavailableUseCase;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import javax.inject.Named;
import jp.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 L2\u00020\u0001:\u0001LB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ}\u00107\u001a\u0002062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\b\u0001\u0010$\u001a\u00020\u001b2\b\b\u0001\u0010%\u001a\u00020\u00182\b\b\u0001\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0007¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020:2\u0006\u0010\u0005\u001a\u000209H\u0007¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020=2\u0006\u0010\u0005\u001a\u000209H\u0007¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020A2\u0006\u0010\u0005\u001a\u00020@H\u0007¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020E2\u0006\u0010\u0005\u001a\u00020DH\u0007¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020I2\u0006\u0010\u0005\u001a\u00020HH\u0007¢\u0006\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/di/MobileOrderDinePlanCartFragmentModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Lcom/disney/wdpro/opp/dine/analytics/ParkContextServiceImpl;", "impl", "Ljp/c;", "provideParkContextService", "(Lcom/disney/wdpro/opp/dine/analytics/ParkContextServiceImpl;)Ljp/c;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder;", "provideMobileOrderCartEventRecorder", "(Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorderImpl;)Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApiImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApi;", "provideInventoryCheckApi", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApiImpl;)Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApi;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryBodyBuilder;", "provideInventoryCheckBodyBuilder", "()Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryBodyBuilder;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepository;", "provideInventoryCheckRepository", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepositoryImpl;)Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartFetchProfileUseCase;", "provideFetchProfileUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartFetchProfileUseCase;)Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartFetchProfileUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartOrderTotalUseCase;", "provideOrderTotalUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartOrderTotalUseCase;)Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartOrderTotalUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DinePlanApplicabilityUseCase;", "applicability", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildDinePlanViewModelUseCase;", "buildModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DeleteProductUseCase;", "deleteProduct", "orderTotalUseCase", "fetchProfile", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase;", "inventoryCheckUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetAllCartEntriesIdUseCase;", "getAllCartEntriesIdUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildHeaderWithCartSizeUseCase;", "buildHeaderWithSizeUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetCartEntryUseCase;", "getCartEntryUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetUpsellProductUseCase;", "getUpsellUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildFacilityAndGuestCouponMapUseCase;", "buildFacilityAndGuestCouponMapUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/DisplayAllUnavailableUseCase;", "allUnavailableUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/CartOptimizationNeededUseCase;", "pendingCartOptimizationUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanUseCases;", "provideUseCases", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DinePlanApplicabilityUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildDinePlanViewModelUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DeleteProductUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartOrderTotalUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartFetchProfileUseCase;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetAllCartEntriesIdUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildHeaderWithCartSizeUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetCartEntryUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetUpsellProductUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildFacilityAndGuestCouponMapUseCase;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/DisplayAllUnavailableUseCase;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/CartOptimizationNeededUseCase;)Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanUseCases;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;", "provideRepository", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepositoryImpl;)Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/repository/MobileOrderBaseCartRepository;", "provideBaseCartRepository", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepositoryImpl;)Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/repository/MobileOrderBaseCartRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/data/api/applicability/ApplicabilityApiImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/data/api/applicability/ApplicabilityApi;", "provideApplicabilityApi", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/data/api/applicability/ApplicabilityApiImpl;)Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/data/api/applicability/ApplicabilityApi;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/monitoring/MobileOrderDinePlanCartEventsImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/monitoring/MobileOrderDinePlanCartEvents;", "provideDinePlanCartEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/monitoring/MobileOrderDinePlanCartEventsImpl;)Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/monitoring/MobileOrderDinePlanCartEvents;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/reporting/MobileOrderDinePlanCartAnalyticsImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/reporting/MobileOrderDinePlanCartAnalytics;", "provideDinePlanCartAnalytics", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/reporting/MobileOrderDinePlanCartAnalyticsImpl;)Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/reporting/MobileOrderDinePlanCartAnalytics;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderDinePlanCartFragmentModule {
    public static final int $stable = 0;

    @NotNull
    public static final String DINE_PLAN_CART_BASE_REPOSITORY = "OPP_DDP_CART_REPOSITORY";

    @NotNull
    public static final String DINE_PLAN_CART_ORDER_TOTAL_USE_CASE = "DINE_PLAN_CART_ORDER_TOTAL_USE_CASE";

    @NotNull
    public static final String DINE_PLAN_CART_PROFILE_USE_CASE = "DINE_PLAN_CART_PROFILE_USE_CASE";

    @NotNull
    public final ApplicabilityApi provideApplicabilityApi(@NotNull ApplicabilityApiImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(DINE_PLAN_CART_BASE_REPOSITORY)
    @NotNull
    public final MobileOrderBaseCartRepository provideBaseCartRepository(@NotNull MobileOrderDinePlanCartRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderDinePlanCartAnalytics provideDinePlanCartAnalytics(@NotNull MobileOrderDinePlanCartAnalyticsImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderDinePlanCartEvents provideDinePlanCartEvents(@NotNull MobileOrderDinePlanCartEventsImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(DINE_PLAN_CART_PROFILE_USE_CASE)
    @NotNull
    public final MobileOrderDinePlanCartFetchProfileUseCase provideFetchProfileUseCase(@NotNull MobileOrderDinePlanCartFetchProfileUseCase impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final InventoryCheckApi provideInventoryCheckApi(@NotNull InventoryCheckApiImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final InventoryBodyBuilder provideInventoryCheckBodyBuilder() {
        return new InventoryBodyBuilderImpl();
    }

    @NotNull
    public final InventoryCheckRepository provideInventoryCheckRepository(@NotNull InventoryCheckRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderCartEventRecorder provideMobileOrderCartEventRecorder(@NotNull MobileOrderCartEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(DINE_PLAN_CART_ORDER_TOTAL_USE_CASE)
    @NotNull
    public final MobileOrderDinePlanCartOrderTotalUseCase provideOrderTotalUseCase(@NotNull MobileOrderDinePlanCartOrderTotalUseCase impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final c provideParkContextService(@NotNull ParkContextServiceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderDinePlanCartRepository provideRepository(@NotNull MobileOrderDinePlanCartRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderDinePlanUseCases provideUseCases(@NotNull DinePlanApplicabilityUseCase applicability, @NotNull BuildDinePlanViewModelUseCase buildModel, @NotNull DeleteProductUseCase deleteProduct, @Named(DINE_PLAN_CART_ORDER_TOTAL_USE_CASE) @NotNull MobileOrderDinePlanCartOrderTotalUseCase orderTotalUseCase, @Named(DINE_PLAN_CART_PROFILE_USE_CASE) @NotNull MobileOrderDinePlanCartFetchProfileUseCase fetchProfile, @Named(MobileOrderCartSharedModule.SYNCHRONOUS_INVENTORY_CHECK_USE_CASE) @NotNull InventoryCheckUseCase inventoryCheckUseCase, @NotNull GetAllCartEntriesIdUseCase getAllCartEntriesIdUseCase, @NotNull BuildHeaderWithCartSizeUseCase buildHeaderWithSizeUseCase, @NotNull GetCartEntryUseCase getCartEntryUseCase, @NotNull GetUpsellProductUseCase getUpsellUseCase, @NotNull BuildFacilityAndGuestCouponMapUseCase buildFacilityAndGuestCouponMapUseCase, @NotNull DisplayAllUnavailableUseCase allUnavailableUseCase, @NotNull CartOptimizationNeededUseCase pendingCartOptimizationUseCase) {
        Intrinsics.checkNotNullParameter(applicability, "applicability");
        Intrinsics.checkNotNullParameter(buildModel, "buildModel");
        Intrinsics.checkNotNullParameter(deleteProduct, "deleteProduct");
        Intrinsics.checkNotNullParameter(orderTotalUseCase, "orderTotalUseCase");
        Intrinsics.checkNotNullParameter(fetchProfile, "fetchProfile");
        Intrinsics.checkNotNullParameter(inventoryCheckUseCase, "inventoryCheckUseCase");
        Intrinsics.checkNotNullParameter(getAllCartEntriesIdUseCase, "getAllCartEntriesIdUseCase");
        Intrinsics.checkNotNullParameter(buildHeaderWithSizeUseCase, "buildHeaderWithSizeUseCase");
        Intrinsics.checkNotNullParameter(getCartEntryUseCase, "getCartEntryUseCase");
        Intrinsics.checkNotNullParameter(getUpsellUseCase, "getUpsellUseCase");
        Intrinsics.checkNotNullParameter(buildFacilityAndGuestCouponMapUseCase, "buildFacilityAndGuestCouponMapUseCase");
        Intrinsics.checkNotNullParameter(allUnavailableUseCase, "allUnavailableUseCase");
        Intrinsics.checkNotNullParameter(pendingCartOptimizationUseCase, "pendingCartOptimizationUseCase");
        return new MobileOrderDinePlanUseCases(applicability, buildModel, deleteProduct, fetchProfile, orderTotalUseCase, inventoryCheckUseCase, getAllCartEntriesIdUseCase, buildHeaderWithSizeUseCase, getCartEntryUseCase, getUpsellUseCase, buildFacilityAndGuestCouponMapUseCase, allUnavailableUseCase, pendingCartOptimizationUseCase);
    }
}
