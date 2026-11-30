package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderResponse;", "", "order", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Order;", "basket", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Basket;", "commerceInput", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/CommerceInput;", "paymentSession", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentSession;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/Order;Lcom/disney/wdpro/ma/orion/services/ea/models/response/Basket;Lcom/disney/wdpro/ma/orion/services/ea/models/response/CommerceInput;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentSession;)V", "getOrder", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Order;", "getBasket", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Basket;", "getCommerceInput", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/CommerceInput;", "getPaymentSession", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentSession;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderResponse {

    @Nullable
    private final Basket basket;

    @Nullable
    private final CommerceInput commerceInput;

    @Nullable
    private final Order order;

    @Nullable
    private final PaymentSession paymentSession;

    public OrderResponse(@Nullable Order order, @Nullable Basket basket, @Nullable CommerceInput commerceInput, @Nullable PaymentSession paymentSession) {
        this.order = order;
        this.basket = basket;
        this.commerceInput = commerceInput;
        this.paymentSession = paymentSession;
    }

    public static /* synthetic */ OrderResponse copy$default(OrderResponse orderResponse, Order order, Basket basket, CommerceInput commerceInput, PaymentSession paymentSession, int i, Object obj) {
        if ((i & 1) != 0) {
            order = orderResponse.order;
        }
        if ((i & 2) != 0) {
            basket = orderResponse.basket;
        }
        if ((i & 4) != 0) {
            commerceInput = orderResponse.commerceInput;
        }
        if ((i & 8) != 0) {
            paymentSession = orderResponse.paymentSession;
        }
        return orderResponse.copy(order, basket, commerceInput, paymentSession);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Order getOrder() {
        return this.order;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Basket getBasket() {
        return this.basket;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CommerceInput getCommerceInput() {
        return this.commerceInput;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    @NotNull
    public final OrderResponse copy(@Nullable Order order, @Nullable Basket basket, @Nullable CommerceInput commerceInput, @Nullable PaymentSession paymentSession) {
        return new OrderResponse(order, basket, commerceInput, paymentSession);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderResponse)) {
            return false;
        }
        OrderResponse orderResponse = (OrderResponse) other;
        return Intrinsics.areEqual(this.order, orderResponse.order) && Intrinsics.areEqual(this.basket, orderResponse.basket) && Intrinsics.areEqual(this.commerceInput, orderResponse.commerceInput) && Intrinsics.areEqual(this.paymentSession, orderResponse.paymentSession);
    }

    @Nullable
    public final Basket getBasket() {
        return this.basket;
    }

    @Nullable
    public final CommerceInput getCommerceInput() {
        return this.commerceInput;
    }

    @Nullable
    public final Order getOrder() {
        return this.order;
    }

    @Nullable
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    public int hashCode() {
        Order order = this.order;
        int iHashCode = (order == null ? 0 : order.hashCode()) * 31;
        Basket basket = this.basket;
        int iHashCode2 = (iHashCode + (basket == null ? 0 : basket.hashCode())) * 31;
        CommerceInput commerceInput = this.commerceInput;
        int iHashCode3 = (iHashCode2 + (commerceInput == null ? 0 : commerceInput.hashCode())) * 31;
        PaymentSession paymentSession = this.paymentSession;
        return iHashCode3 + (paymentSession != null ? paymentSession.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderResponse(order=" + this.order + ", basket=" + this.basket + ", commerceInput=" + this.commerceInput + ", paymentSession=" + this.paymentSession + ")";
    }
}
