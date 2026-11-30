package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total.OrderTotalApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total.OrderTotalApiImpl;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell.CartUpsellApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell.CartUpsellApiImpl;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.di.MobileOrderCartSharedModule;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.data.api.applicability.ApplicabilityApi;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.data.api.applicability.ApplicabilityApiImpl;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepositoryImpl;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityAsyncInvoker;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityAsyncInvokerImpl;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di.MobileOrderDinePlanCartFragmentModule;
import com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenterImpl;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager;
import java.util.Set;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0013H\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u0018H\u0007J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/di/ReviewAndPurchaseDinePlanModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "provideOrderTotalApi", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/order_total/OrderTotalApi;", "impl", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/order_total/OrderTotalApiImpl;", "provideCartUpsellApi", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApi;", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApiImpl;", "provideCartOppTrustDefenderManager", "Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;", "oppTrustDefenderManager", "provideApplicabilityApi", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/data/api/applicability/ApplicabilityApi;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/data/api/applicability/ApplicabilityApiImpl;", "provideMobileOrderDinePlanCartRepository", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepositoryImpl;", "provideBaseCartRepository", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/repository/MobileOrderBaseCartRepository;", "provideDinePlanApplicabilityAsyncInvoker", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DinePlanApplicabilityAsyncInvoker;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DinePlanApplicabilityAsyncInvokerImpl;", "provideReviewAndPurchaseStickyListenerIds", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewAndPurchaseDinePlanModule {
    public static final int $stable = 0;

    @NotNull
    public static final String REVIEW_AND_PURCHASE_DINE_PLAN_APPLICABILITY_ASYNC_INVOKER = "REVIEW_AND_PURCHASE_DINE_PLAN_APPLICABILITY_ASYNC_INVOKER";

    @NotNull
    public static final String REVIEW_AND_PURCHASE_STICKY_LISTENER_IDS = "REVIEW_AND_PURCHASE_STICKY_LISTENER_IDS";

    @NotNull
    public final ApplicabilityApi provideApplicabilityApi(@NotNull ApplicabilityApiImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(MobileOrderDinePlanCartFragmentModule.DINE_PLAN_CART_BASE_REPOSITORY)
    @NotNull
    public final MobileOrderBaseCartRepository provideBaseCartRepository(@NotNull MobileOrderDinePlanCartRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(MobileOrderCartSharedModule.CART_OPP_TRUST_DEFENDER)
    @NotNull
    public final OppTrustDefenderManager provideCartOppTrustDefenderManager(@NotNull OppTrustDefenderManager oppTrustDefenderManager) {
        Intrinsics.checkNotNullParameter(oppTrustDefenderManager, "oppTrustDefenderManager");
        return oppTrustDefenderManager;
    }

    @NotNull
    public final CartUpsellApi provideCartUpsellApi(@NotNull CartUpsellApiImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(REVIEW_AND_PURCHASE_DINE_PLAN_APPLICABILITY_ASYNC_INVOKER)
    @NotNull
    public final DinePlanApplicabilityAsyncInvoker provideDinePlanApplicabilityAsyncInvoker(@NotNull DinePlanApplicabilityAsyncInvokerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MobileOrderDinePlanCartRepository provideMobileOrderDinePlanCartRepository(@NotNull MobileOrderDinePlanCartRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final OrderTotalApi provideOrderTotalApi(@NotNull OrderTotalApiImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(REVIEW_AND_PURCHASE_STICKY_LISTENER_IDS)
    @NotNull
    public final Set<String> provideReviewAndPurchaseStickyListenerIds() {
        return SetsKt.setOf(ReviewAndPurchasePresenterImpl.class.getName());
    }
}
