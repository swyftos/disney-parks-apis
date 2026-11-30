package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorderImpl;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepositoryImpl;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.AnalyticsDataUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.AnalyticsDataUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.BuildCartFacilityHeaderUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.BuildProductListUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.BuildProductListUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CartItemsSorterUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CloneAndAddProductToCartUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CloneAndAddProductToCartUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartEntryUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartEntryUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.MobileOrderCartFetchProfileUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.MobileOrderCartOrderTotalUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.MobileOrderCartUseCases;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.RemoveProductFromCartUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.di.MobileOrderCartSharedModule;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository;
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
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 K2\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u001fH\u0007¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%Jm\u00106\u001a\u0002052\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u00112\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u00192\b\b\u0001\u0010-\u001a\u00020\u001c2\b\b\u0001\u0010.\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020#2\b\b\u0001\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u0002092\u0006\u0010\u0005\u001a\u000208H\u0007¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020=2\u0006\u0010\u0005\u001a\u00020<H\u0007¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020A2\u0006\u0010\u0005\u001a\u00020@H\u0007¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0007¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020H2\u0006\u0010\u0005\u001a\u00020GH\u0007¢\u0006\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/di/MobileOrderCartFragmentModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepositoryImpl;", "impl", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", "provideCartRepository", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepositoryImpl;)Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/repository/MobileOrderBaseCartRepository;", "provideBaseCartRepository", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepositoryImpl;)Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/repository/MobileOrderBaseCartRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildProductListUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildProductListUseCase;", "provideProductListUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildProductListUseCaseImpl;)Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildProductListUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CloneAndAddProductToCartUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CloneAndAddProductToCartUseCase;", "provideCloneAndAddProductToCartUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CloneAndAddProductToCartUseCaseImpl;)Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CloneAndAddProductToCartUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartEntryUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartEntryUseCase;", "provideEditCartProductUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartEntryUseCaseImpl;)Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartEntryUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase;", "providesCartUpsellUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCaseImpl;)Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartFetchProfileUseCase;", "provideFetchProfileUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartFetchProfileUseCase;)Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartFetchProfileUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartOrderTotalUseCase;", "provideOrderTotalUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartOrderTotalUseCase;)Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartOrderTotalUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/AnalyticsDataUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/AnalyticsDataUseCase;", "provideAnalyticsDataUseCase", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/AnalyticsDataUseCaseImpl;)Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/AnalyticsDataUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildCartFacilityHeaderUseCaseImpl;", "buildFacilityHeaderUseCase", "buildCartItemsUseCase", "cloneAndAddProductToCartUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/RemoveProductFromCartUseCase;", "removeProductFromCartUseCase", "cartUpsellUseCase", "fetchProfileUseCase", "orderTotalUseCase", "getCartEntryUseCase", "analyticsDataUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase;", "inventoryCheckUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/DisplayAllUnavailableUseCase;", "displayAllUnavailableUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartUseCases;", "provideCartUseCases", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildCartFacilityHeaderUseCaseImpl;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildProductListUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CloneAndAddProductToCartUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/RemoveProductFromCartUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartFetchProfileUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartOrderTotalUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartEntryUseCase;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/AnalyticsDataUseCase;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/DisplayAllUnavailableUseCase;)Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartUseCases;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder;", "provideMobileOrderCartEventRecorder", "(Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorderImpl;)Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder;", "Lcom/disney/wdpro/opp/dine/analytics/ParkContextServiceImpl;", "Ljp/c;", "provideParkContextService", "(Lcom/disney/wdpro/opp/dine/analytics/ParkContextServiceImpl;)Ljp/c;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApiImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApi;", "provideInventoryCheckApi", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApiImpl;)Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApi;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryBodyBuilder;", "provideInventoryCheckBodyBuilder", "()Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryBodyBuilder;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepository;", "provideInventoryCheckRepository", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepositoryImpl;)Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepository;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderCartFragmentModule {
    public static final int $stable = 0;

    @NotNull
    public static final String CART_BASE_REPOSITORY = "CART_BASE_REPOSITORY";

    @NotNull
    public static final String CART_ORDER_TOTAL_USE_CASE = "CART_ORDER_TOTAL_USE_CASE";

    @NotNull
    public static final String CART_PROFILE_USE_CASE = "CART_PROFILE_USE_CASE";

    @NotNull
    public final AnalyticsDataUseCase provideAnalyticsDataUseCase(@NotNull AnalyticsDataUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(CART_BASE_REPOSITORY)
    @NotNull
    public final MobileOrderBaseCartRepository provideBaseCartRepository(@NotNull MobileOrderCartRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderCartRepository provideCartRepository(@NotNull MobileOrderCartRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderCartUseCases provideCartUseCases(@NotNull BuildCartFacilityHeaderUseCaseImpl buildFacilityHeaderUseCase, @NotNull BuildProductListUseCase buildCartItemsUseCase, @NotNull CloneAndAddProductToCartUseCase cloneAndAddProductToCartUseCase, @NotNull RemoveProductFromCartUseCase removeProductFromCartUseCase, @NotNull GetCartUpsellUseCase cartUpsellUseCase, @Named(CART_PROFILE_USE_CASE) @NotNull MobileOrderCartFetchProfileUseCase fetchProfileUseCase, @Named(CART_ORDER_TOTAL_USE_CASE) @NotNull MobileOrderCartOrderTotalUseCase orderTotalUseCase, @NotNull GetCartEntryUseCase getCartEntryUseCase, @NotNull AnalyticsDataUseCase analyticsDataUseCase, @Named(MobileOrderCartSharedModule.SYNCHRONOUS_INVENTORY_CHECK_USE_CASE) @NotNull InventoryCheckUseCase inventoryCheckUseCase, @NotNull DisplayAllUnavailableUseCase displayAllUnavailableUseCase) {
        Intrinsics.checkNotNullParameter(buildFacilityHeaderUseCase, "buildFacilityHeaderUseCase");
        Intrinsics.checkNotNullParameter(buildCartItemsUseCase, "buildCartItemsUseCase");
        Intrinsics.checkNotNullParameter(cloneAndAddProductToCartUseCase, "cloneAndAddProductToCartUseCase");
        Intrinsics.checkNotNullParameter(removeProductFromCartUseCase, "removeProductFromCartUseCase");
        Intrinsics.checkNotNullParameter(cartUpsellUseCase, "cartUpsellUseCase");
        Intrinsics.checkNotNullParameter(fetchProfileUseCase, "fetchProfileUseCase");
        Intrinsics.checkNotNullParameter(orderTotalUseCase, "orderTotalUseCase");
        Intrinsics.checkNotNullParameter(getCartEntryUseCase, "getCartEntryUseCase");
        Intrinsics.checkNotNullParameter(analyticsDataUseCase, "analyticsDataUseCase");
        Intrinsics.checkNotNullParameter(inventoryCheckUseCase, "inventoryCheckUseCase");
        Intrinsics.checkNotNullParameter(displayAllUnavailableUseCase, "displayAllUnavailableUseCase");
        return new MobileOrderCartUseCases(buildFacilityHeaderUseCase, buildCartItemsUseCase, cartUpsellUseCase, cloneAndAddProductToCartUseCase, removeProductFromCartUseCase, fetchProfileUseCase, orderTotalUseCase, getCartEntryUseCase, analyticsDataUseCase, new CartItemsSorterUseCaseImpl(), inventoryCheckUseCase, displayAllUnavailableUseCase);
    }

    @NotNull
    public final CloneAndAddProductToCartUseCase provideCloneAndAddProductToCartUseCase(@NotNull CloneAndAddProductToCartUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final GetCartEntryUseCase provideEditCartProductUseCase(@NotNull GetCartEntryUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(CART_PROFILE_USE_CASE)
    @NotNull
    public final MobileOrderCartFetchProfileUseCase provideFetchProfileUseCase(@NotNull MobileOrderCartFetchProfileUseCase impl) {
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

    @Named(CART_ORDER_TOTAL_USE_CASE)
    @NotNull
    public final MobileOrderCartOrderTotalUseCase provideOrderTotalUseCase(@NotNull MobileOrderCartOrderTotalUseCase impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final c provideParkContextService(@NotNull ParkContextServiceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final BuildProductListUseCase provideProductListUseCase(@NotNull BuildProductListUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final GetCartUpsellUseCase providesCartUpsellUseCase(@NotNull GetCartUpsellUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
