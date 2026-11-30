package com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.di;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.RemoveProductFromCartUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.RemoveProductFromCartUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total.OrderTotalApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total.OrderTotalApiImpl;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell.CartUpsellApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell.CartUpsellApiImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCaseImpl;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManagerImpl;
import com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0015H\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/di/MobileOrderCartSharedModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "provideOrderTotalApiClient", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/order_total/OrderTotalApi;", "impl", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/order_total/OrderTotalApiImpl;", "provideOppTrustDefenderManager", "Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;", "Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManagerImpl;", "provideTrustDefenderMobile", "Lcom/threatmetrix/TrustDefenderMobile/TrustDefenderMobile;", "provideInventoryCheckUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCaseImpl;", "provideRemoveProductFromCartUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/RemoveProductFromCartUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/RemoveProductFromCartUseCaseImpl;", "providerUpsellApiClient", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApi;", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApiImpl;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderCartSharedModule {
    public static final int $stable = 0;

    @NotNull
    public static final String CART_OPP_TRUST_DEFENDER = "CART_OPP_TRUST_DEFENDER";

    @NotNull
    public static final String OPP_DINE_TRUST_DEFENDER = "OppDineTrustDefender";

    @NotNull
    public static final String SYNCHRONOUS_INVENTORY_CHECK_USE_CASE = "SYNCHRONOUS_INVENTORY_CHECK_USE_CASE";

    @Named(SYNCHRONOUS_INVENTORY_CHECK_USE_CASE)
    @NotNull
    public final InventoryCheckUseCase provideInventoryCheckUseCase(@NotNull InventoryCheckUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(CART_OPP_TRUST_DEFENDER)
    @NotNull
    public final OppTrustDefenderManager provideOppTrustDefenderManager(@NotNull OppTrustDefenderManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final OrderTotalApi provideOrderTotalApiClient(@NotNull OrderTotalApiImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final RemoveProductFromCartUseCase provideRemoveProductFromCartUseCase(@NotNull RemoveProductFromCartUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named("OppDineTrustDefender")
    @NotNull
    public final TrustDefenderMobile provideTrustDefenderMobile() {
        return new TrustDefenderMobile();
    }

    @NotNull
    public final CartUpsellApi providerUpsellApiClient(@NotNull CartUpsellApiImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
