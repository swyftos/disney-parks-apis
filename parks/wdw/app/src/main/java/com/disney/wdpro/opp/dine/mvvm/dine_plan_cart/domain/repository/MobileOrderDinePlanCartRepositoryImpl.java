package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlan;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlanApplicability;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total.OrderTotalApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell.CartUpsellApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.di.MobileOrderCartSharedModule;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.OppResponse;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.data.api.applicability.ApplicabilityApi;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartViewModel;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManager;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager;
import com.disney.wdpro.opp.dine.ui.model.CouponPair;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import java.io.IOException;
import java.util.HashMap;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B]\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001fH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\"H\u0016¢\u0006\u0004\b*\u0010$J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\"H\u0016¢\u0006\u0004\b2\u0010$J\u000f\u00103\u001a\u00020\"H\u0016¢\u0006\u0004\b3\u0010$J\u0019\u00107\u001a\u0004\u0018\u0001062\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J\u001b\u0010;\u001a\u0004\u0018\u00010:2\b\u00109\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00020\u001f2\u0006\u00105\u001a\u0002042\u0006\u0010=\u001a\u000206H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020\"H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010@\u001a\u00020\"H\u0016¢\u0006\u0004\b@\u0010$J\u000f\u0010C\u001a\u00020\u0003H\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u000204H\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u000204H\u0016¢\u0006\u0004\bG\u0010FJ\u000f\u0010H\u001a\u00020\"H\u0016¢\u0006\u0004\bH\u0010$J\u000f\u0010I\u001a\u00020\u001fH\u0016¢\u0006\u0004\bI\u0010&J+\u0010L\u001a\u001e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002060Jj\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000206`KH\u0016¢\u0006\u0004\bL\u0010MR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010NR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010OR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010PR\u0016\u0010@\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010QR\u0018\u0010R\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR2\u0010T\u001a\u001e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002060Jj\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000206`K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006V"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/repository/MobileOrderBaseCartRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/data/api/applicability/ApplicabilityApi;", "applicabilityApi", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/service/manager/OppProfileManager;", "profileManager", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/order_total/OrderTotalApi;", "orderTotalApi", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;", "oppTrustDefenderManager", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "mobileOrderLiveConfigurations", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApi;", "upsellApi", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/data/api/applicability/ApplicabilityApi;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lcom/disney/wdpro/opp/dine/service/manager/OppProfileManager;Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/order_total/OrderTotalApi;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApi;)V", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DinePlanApplicability;", "requestApplicability-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestApplicability", "applicability", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "applyDinePlanApplicability", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DinePlanApplicability;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isCustomApplicability", "()Z", "clearDinePlanInfo", "()V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "getFacility", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "isCartEmpty", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "getCart", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;", "viewModel", "setDinePlanCartViewModel", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;)V", "isDoubleEntitlementFacility", "isGuestFacilityCouponMapEmpty", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "key", "Lcom/disney/wdpro/opp/dine/ui/model/CouponPair;", "getCouponPair", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/ui/model/CouponPair;", "id", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "removeCartEntry", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "couponPair", "addCouponToMap", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/ui/model/CouponPair;)V", "isInEditMode", "setIsInEditMode", "(Z)V", "getSession", "()Lcom/disney/wdpro/opp/dine/common/OppSession;", "getAppSessionId", "()Ljava/lang/String;", "getFacilityId", "isDinePlanOnly", "resetGuestFacilityCouponMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getGuestFacilityCouponMap", "()Ljava/util/HashMap;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/data/api/applicability/ApplicabilityApi;", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "Z", "dinePlanCartViewModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;", "guestFacilityCouponMap", "Ljava/util/HashMap;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderDinePlanCartRepositoryImpl extends MobileOrderBaseCartRepository implements MobileOrderDinePlanCartRepository {
    public static final int $stable = 8;

    @NotNull
    private final ApplicabilityApi applicabilityApi;

    @Nullable
    private DinePlanCartViewModel dinePlanCartViewModel;

    @NotNull
    private HashMap<String, CouponPair> guestFacilityCouponMap;
    private boolean isInEditMode;

    @NotNull
    private final OppSession oppSession;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MobileOrderDinePlanCartRepositoryImpl(@NotNull OppSession oppSession, @NotNull ApplicabilityApi applicabilityApi, @NotNull OppTimeFormatter oppTimeFormatter, @Named("MOBILE_ORDER_SYNCHRONOUS_OPP_PROFILE_MANAGER") @NotNull OppProfileManager oppProfileManager, @NotNull OrderTotalApi orderTotalApi, @NotNull x xVar, @NotNull AuthenticationManager authenticationManager, @Named(MobileOrderCartSharedModule.CART_OPP_TRUST_DEFENDER) @NotNull OppTrustDefenderManager oppTrustDefenderManager, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations, @NotNull CartUpsellApi cartUpsellApi) {
        super(oppProfileManager, oppSession, orderTotalApi, xVar, authenticationManager, oppTrustDefenderManager, mobileOrderLiveConfigurations, cartUpsellApi);
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(applicabilityApi, "applicabilityApi");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(oppProfileManager, "profileManager");
        Intrinsics.checkNotNullParameter(orderTotalApi, "orderTotalApi");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oppTrustDefenderManager, "oppTrustDefenderManager");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        Intrinsics.checkNotNullParameter(cartUpsellApi, "upsellApi");
        this.oppSession = oppSession;
        this.applicabilityApi = applicabilityApi;
        this.oppTimeFormatter = oppTimeFormatter;
        this.isInEditMode = true;
        this.guestFacilityCouponMap = new HashMap<>();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    public void addCouponToMap(@NotNull String key, @NotNull CouponPair couponPair) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(couponPair, "couponPair");
        this.guestFacilityCouponMap.put(key, couponPair);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    public void applyDinePlanApplicability(@Nullable DinePlanApplicability applicability) {
        this.oppSession.getCart().applyDinePlanApplicability(applicability);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    public void clearDinePlanInfo() {
        this.oppSession.getCart().clearDinePlanInfo();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    @NotNull
    public String getAppSessionId() {
        String appSessionId = this.oppSession.getAppSessionId();
        return appSessionId == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : appSessionId;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    @NotNull
    public Cart getCart() {
        Cart cart = this.oppSession.getCart();
        Intrinsics.checkNotNullExpressionValue(cart, "getCart(...)");
        return cart;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    @Nullable
    public CouponPair getCouponPair(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.guestFacilityCouponMap.get(key);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    @NotNull
    public Facility getFacility() {
        Facility facility = this.oppSession.getFacility();
        Intrinsics.checkNotNullExpressionValue(facility, "getFacility(...)");
        return facility;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    @NotNull
    public String getFacilityId() {
        String id = this.oppSession.getFacility().getId();
        return id == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : id;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    @NotNull
    public HashMap<String, CouponPair> getGuestFacilityCouponMap() {
        return this.guestFacilityCouponMap;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository, com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    @NotNull
    public OppSession getSession() {
        return super.getSession();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    public boolean isCartEmpty() {
        return this.oppSession.getCart().getCartEntryList().isEmpty();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    public boolean isCustomApplicability() {
        return this.oppSession.getCart().couponsModifiedByUser();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    public boolean isDinePlanOnly() {
        return this.oppSession.isDinePlanOnly();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    public boolean isDoubleEntitlementFacility() {
        return this.oppSession.getDinePlanStatus().isDoubleEntitlementFacility();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    public boolean isGuestFacilityCouponMapEmpty() {
        return this.guestFacilityCouponMap.isEmpty();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    /* JADX INFO: renamed from: isInEditMode, reason: from getter */
    public boolean getIsInEditMode() {
        return this.isInEditMode;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    @Nullable
    public CartEntry removeCartEntry(@Nullable String id) {
        if (id != null) {
            return this.oppSession.getCart().removeCartEntry(id);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    @Nullable
    /* JADX INFO: renamed from: requestApplicability-IoAF18A */
    public Object mo95requestApplicabilityIoAF18A(@NotNull Continuation<? super Result<? extends DinePlanApplicability>> continuation) {
        MobileOrderDinePlanCartRepositoryImpl$requestApplicability$1 mobileOrderDinePlanCartRepositoryImpl$requestApplicability$1;
        if (continuation instanceof MobileOrderDinePlanCartRepositoryImpl$requestApplicability$1) {
            mobileOrderDinePlanCartRepositoryImpl$requestApplicability$1 = (MobileOrderDinePlanCartRepositoryImpl$requestApplicability$1) continuation;
            int i = mobileOrderDinePlanCartRepositoryImpl$requestApplicability$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                mobileOrderDinePlanCartRepositoryImpl$requestApplicability$1.label = i - Integer.MIN_VALUE;
            } else {
                mobileOrderDinePlanCartRepositoryImpl$requestApplicability$1 = new MobileOrderDinePlanCartRepositoryImpl$requestApplicability$1(this, continuation);
            }
        } else {
            mobileOrderDinePlanCartRepositoryImpl$requestApplicability$1 = new MobileOrderDinePlanCartRepositoryImpl$requestApplicability$1(this, continuation);
        }
        MobileOrderDinePlanCartRepositoryImpl$requestApplicability$1 mobileOrderDinePlanCartRepositoryImpl$requestApplicability$2 = mobileOrderDinePlanCartRepositoryImpl$requestApplicability$1;
        Object objDdpApplicability = mobileOrderDinePlanCartRepositoryImpl$requestApplicability$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mobileOrderDinePlanCartRepositoryImpl$requestApplicability$2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDdpApplicability);
            ApplicabilityApi applicabilityApi = this.applicabilityApi;
            boolean zCouponsModifiedByUser = this.oppSession.getCart().couponsModifiedByUser();
            Cart cart = this.oppSession.getCart();
            Intrinsics.checkNotNullExpressionValue(cart, "getCart(...)");
            DinePlan dinePlan = this.oppSession.getDinePlanStatus().getDinePlan();
            Intrinsics.checkNotNullExpressionValue(dinePlan, "getDinePlan(...)");
            String offerStartTime = this.oppSession.getArrivalWindow().getOfferStartTime(this.oppTimeFormatter);
            Intrinsics.checkNotNullExpressionValue(offerStartTime, "getOfferStartTime(...)");
            mobileOrderDinePlanCartRepositoryImpl$requestApplicability$2.label = 1;
            objDdpApplicability = applicabilityApi.ddpApplicability(zCouponsModifiedByUser, cart, dinePlan, offerStartTime, mobileOrderDinePlanCartRepositoryImpl$requestApplicability$2);
            if (objDdpApplicability == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDdpApplicability);
        }
        OppResponse oppResponse = (OppResponse) objDdpApplicability;
        IOException error = oppResponse.getError();
        if (error != null) {
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(error));
        }
        Result.Companion companion2 = Result.Companion;
        return Result.constructor-impl(oppResponse.getPayload());
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    public void resetGuestFacilityCouponMap() {
        this.guestFacilityCouponMap.clear();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    public void setDinePlanCartViewModel(@NotNull DinePlanCartViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.dinePlanCartViewModel = viewModel;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository
    public void setIsInEditMode(boolean isInEditMode) {
        this.isInEditMode = isInEditMode;
    }
}
