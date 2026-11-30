package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderCheckoutResponse;", "", "order", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderWithItems;", "commerceInput", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/CommerceInput;", "paymentSession", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentSession;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderWithItems;Lcom/disney/wdpro/ma/orion/services/ea/models/response/CommerceInput;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentSession;)V", "getOrder", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderWithItems;", "getCommerceInput", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/CommerceInput;", "getPaymentSession", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentSession;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderCheckoutResponse {

    @Nullable
    private final CommerceInput commerceInput;

    @Nullable
    private final OrderWithItems order;

    @Nullable
    private final PaymentSession paymentSession;

    public OrderCheckoutResponse(@Nullable OrderWithItems orderWithItems, @Nullable CommerceInput commerceInput, @Nullable PaymentSession paymentSession) {
        this.order = orderWithItems;
        this.commerceInput = commerceInput;
        this.paymentSession = paymentSession;
    }

    public static /* synthetic */ OrderCheckoutResponse copy$default(OrderCheckoutResponse orderCheckoutResponse, OrderWithItems orderWithItems, CommerceInput commerceInput, PaymentSession paymentSession, int i, Object obj) {
        if ((i & 1) != 0) {
            orderWithItems = orderCheckoutResponse.order;
        }
        if ((i & 2) != 0) {
            commerceInput = orderCheckoutResponse.commerceInput;
        }
        if ((i & 4) != 0) {
            paymentSession = orderCheckoutResponse.paymentSession;
        }
        return orderCheckoutResponse.copy(orderWithItems, commerceInput, paymentSession);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrderWithItems getOrder() {
        return this.order;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CommerceInput getCommerceInput() {
        return this.commerceInput;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    @NotNull
    public final OrderCheckoutResponse copy(@Nullable OrderWithItems order, @Nullable CommerceInput commerceInput, @Nullable PaymentSession paymentSession) {
        return new OrderCheckoutResponse(order, commerceInput, paymentSession);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderCheckoutResponse)) {
            return false;
        }
        OrderCheckoutResponse orderCheckoutResponse = (OrderCheckoutResponse) other;
        return Intrinsics.areEqual(this.order, orderCheckoutResponse.order) && Intrinsics.areEqual(this.commerceInput, orderCheckoutResponse.commerceInput) && Intrinsics.areEqual(this.paymentSession, orderCheckoutResponse.paymentSession);
    }

    @Nullable
    public final CommerceInput getCommerceInput() {
        return this.commerceInput;
    }

    @Nullable
    public final OrderWithItems getOrder() {
        return this.order;
    }

    @Nullable
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    public int hashCode() {
        OrderWithItems orderWithItems = this.order;
        int iHashCode = (orderWithItems == null ? 0 : orderWithItems.hashCode()) * 31;
        CommerceInput commerceInput = this.commerceInput;
        int iHashCode2 = (iHashCode + (commerceInput == null ? 0 : commerceInput.hashCode())) * 31;
        PaymentSession paymentSession = this.paymentSession;
        return iHashCode2 + (paymentSession != null ? paymentSession.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderCheckoutResponse(order=" + this.order + ", commerceInput=" + this.commerceInput + ", paymentSession=" + this.paymentSession + ")";
    }
}
