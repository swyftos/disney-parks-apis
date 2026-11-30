package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlanApplicability;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartViewModel;
import com.disney.wdpro.opp.dine.ui.model.CouponPair;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\bH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u000bH&J\b\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u000bH&J\b\u0010\u0016\u001a\u00020\u000bH&J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0019H&J\u0010\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\u000bH&J\b\u0010!\u001a\u00020\u000bH&J\b\u0010\"\u001a\u00020\u0019H&J\b\u0010#\u001a\u00020\u0019H&J\b\u0010$\u001a\u00020\u000bH&J\b\u0010%\u001a\u00020&H&J\b\u0010'\u001a\u00020\bH&J$\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001b0)j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001b`*H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006+À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "requestApplicability", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DinePlanApplicability;", "requestApplicability-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyDinePlanApplicability", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "applicability", "isCustomApplicability", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "clearDinePlanInfo", "getFacility", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "isCartEmpty", "getCart", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "setDinePlanCartViewModel", "viewModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;", "isDoubleEntitlementFacility", "isGuestFacilityCouponMapEmpty", "addCouponToMap", "key", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "couponPair", "Lcom/disney/wdpro/opp/dine/ui/model/CouponPair;", "getCouponPair", "removeCartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "id", "setIsInEditMode", "isInEditMode", "getFacilityId", "getAppSessionId", "isDinePlanOnly", "getSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "resetGuestFacilityCouponMap", "getGuestFacilityCouponMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderDinePlanCartRepository {
    void addCouponToMap(@NotNull String key, @NotNull CouponPair couponPair);

    void applyDinePlanApplicability(@Nullable DinePlanApplicability applicability);

    void clearDinePlanInfo();

    @NotNull
    String getAppSessionId();

    @NotNull
    Cart getCart();

    @Nullable
    CouponPair getCouponPair(@NotNull String key);

    @NotNull
    Facility getFacility();

    @NotNull
    String getFacilityId();

    @NotNull
    HashMap<String, CouponPair> getGuestFacilityCouponMap();

    @NotNull
    OppSession getSession();

    boolean isCartEmpty();

    boolean isCustomApplicability();

    boolean isDinePlanOnly();

    boolean isDoubleEntitlementFacility();

    boolean isGuestFacilityCouponMapEmpty();

    boolean isInEditMode();

    @Nullable
    CartEntry removeCartEntry(@Nullable String id);

    @Nullable
    /* JADX INFO: renamed from: requestApplicability-IoAF18A, reason: not valid java name */
    Object mo95requestApplicabilityIoAF18A(@NotNull Continuation<? super Result<? extends DinePlanApplicability>> continuation);

    void resetGuestFacilityCouponMap();

    void setDinePlanCartViewModel(@NotNull DinePlanCartViewModel viewModel);

    void setIsInEditMode(boolean isInEditMode);
}
