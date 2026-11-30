package com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderTotalRequestWrapper;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderTotal;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.OrderTotalRequestPromo;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.entity.CartUpsellWrapper;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total.OrderTotalApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell.CartUpsellApi;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.OppResponse;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImageConstants;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManager;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.util.OrderTotalRequestUtilsKt;
import com.disney.wdpro.service.model.Profile;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0017\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0014H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J&\u0010\u001c\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\f\u0012\n\u0018\u00010\u001aj\u0004\u0018\u0001`\u001b0\u0014H\u0086@¢\u0006\u0004\b\u001c\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\u001dH\u0086@¢\u0006\u0004\b\u001e\u0010\u0018J\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010&R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010'R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/repository/MobileOrderBaseCartRepository;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/service/manager/OppProfileManager;", "profileManager", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "session", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/order_total/OrderTotalApi;", "orderTotalApi", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;", "oppTrustDefenderManager", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "mobileOrderLiveConfigurations", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApi;", "cartUpsellApi", "<init>", "(Lcom/disney/wdpro/opp/dine/service/manager/OppProfileManager;Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/order_total/OrderTotalApi;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApi;)V", "Lkotlin/Pair;", "Lcom/disney/wdpro/service/model/Profile;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fetchProfile", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotal;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "calculateOrderTotal", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/CartUpsellWrapper;", "getUpsellProduct", "getSession", "()Lcom/disney/wdpro/opp/dine/common/OppSession;", "Lcom/disney/wdpro/opp/dine/service/manager/OppProfileManager;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/order_total/OrderTotalApi;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApi;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MobileOrderBaseCartRepository {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final CartUpsellApi cartUpsellApi;

    @NotNull
    private final MobileOrderLiveConfigurations mobileOrderLiveConfigurations;

    @NotNull
    private final OppTrustDefenderManager oppTrustDefenderManager;

    @NotNull
    private final OrderTotalApi orderTotalApi;

    @NotNull
    private final OppProfileManager profileManager;

    @NotNull
    private final OppSession session;

    @NotNull
    private final x time;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository$calculateOrderTotal$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository", f = "MobileOrderBaseCartRepository.kt", i = {0}, l = {54}, m = "calculateOrderTotal", n = {"orderTotalRequest"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MobileOrderBaseCartRepository.this.calculateOrderTotal(this);
        }
    }

    public MobileOrderBaseCartRepository(@NotNull OppProfileManager oppProfileManager, @NotNull OppSession oppSession, @NotNull OrderTotalApi orderTotalApi, @NotNull x xVar, @NotNull AuthenticationManager authenticationManager, @NotNull OppTrustDefenderManager oppTrustDefenderManager, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations, @NotNull CartUpsellApi cartUpsellApi) {
        Intrinsics.checkNotNullParameter(oppProfileManager, "profileManager");
        Intrinsics.checkNotNullParameter(oppSession, "session");
        Intrinsics.checkNotNullParameter(orderTotalApi, "orderTotalApi");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oppTrustDefenderManager, "oppTrustDefenderManager");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        Intrinsics.checkNotNullParameter(cartUpsellApi, "cartUpsellApi");
        this.profileManager = oppProfileManager;
        this.session = oppSession;
        this.orderTotalApi = orderTotalApi;
        this.time = xVar;
        this.authenticationManager = authenticationManager;
        this.oppTrustDefenderManager = oppTrustDefenderManager;
        this.mobileOrderLiveConfigurations = mobileOrderLiveConfigurations;
        this.cartUpsellApi = cartUpsellApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object calculateOrderTotal(@NotNull Continuation<? super Pair<OrderTotal, ? extends Exception>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object orderTotal = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(orderTotal);
            OrderTotalRequestWrapper orderTotalRequestWrapperCreateRequestWrapper$default = OrderTotalRequestUtilsKt.createRequestWrapper$default(this.session, (OrderTotalRequestPromo) null, this.time, this.authenticationManager, this.oppTrustDefenderManager, this.mobileOrderLiveConfigurations, false, (String) null, MediaStoryImageConstants.DRAG_TAP_MAX_TIME, (Object) null);
            OrderTotalApi orderTotalApi = this.orderTotalApi;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(orderTotalRequestWrapperCreateRequestWrapper$default);
            anonymousClass1.label = 1;
            orderTotal = orderTotalApi.getOrderTotal(orderTotalRequestWrapperCreateRequestWrapper$default, anonymousClass1);
            if (orderTotal == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(orderTotal);
        }
        OppResponse oppResponse = (OppResponse) orderTotal;
        OrderTotal orderTotal2 = (OrderTotal) oppResponse.getPayload();
        if (orderTotal2 != null) {
            this.session.setOrderTotal(orderTotal2);
        }
        return new Pair(orderTotal2, oppResponse.getError());
    }

    @Nullable
    public final Object fetchProfile(@NotNull Continuation<? super Pair<Profile, ? extends Throwable>> continuation) {
        OppProfileManager.ProfileEvent profileEventFetchProfile = this.profileManager.fetchProfile();
        Profile profile = (Profile) profileEventFetchProfile.getPayload();
        if (profile != null) {
            this.session.setProfile((Profile) profileEventFetchProfile.getPayload());
        }
        return new Pair(profile, profileEventFetchProfile.getThrowable());
    }

    @NotNull
    public OppSession getSession() {
        return this.session;
    }

    @Nullable
    public final Object getUpsellProduct(@NotNull Continuation<? super CartUpsellWrapper> continuation) {
        CartUpsellApi cartUpsellApi = this.cartUpsellApi;
        Facility facility = this.session.getFacility();
        Intrinsics.checkNotNullExpressionValue(facility, "getFacility(...)");
        Cart cart = this.session.getCart();
        Intrinsics.checkNotNullExpressionValue(cart, "getCart(...)");
        return cartUpsellApi.getCartUpsell(facility, cart, false, continuation);
    }
}
