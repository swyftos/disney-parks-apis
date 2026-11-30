package com.disney.wdpro.ma.orion.domain.repositories.order.model;

import com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2.OrionOrderWithItemsInformation;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionCommerceInput;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionPaymentsSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderCheckout;", "", "order", "Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation;", "commerceInput", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionCommerceInput;", "paymentSession", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionPaymentsSession;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionCommerceInput;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionPaymentsSession;)V", "getOrder", "()Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation;", "getCommerceInput", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionCommerceInput;", "getPaymentSession", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionPaymentsSession;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusOrderCheckout {

    @NotNull
    private final OrionCommerceInput commerceInput;

    @NotNull
    private final OrionOrderWithItemsInformation order;

    @NotNull
    private final OrionPaymentsSession paymentSession;

    public OrionGeniePlusOrderCheckout(@NotNull OrionOrderWithItemsInformation orionOrderWithItemsInformation, @NotNull OrionCommerceInput orionCommerceInput, @NotNull OrionPaymentsSession orionPaymentsSession) {
        Intrinsics.checkNotNullParameter(orionOrderWithItemsInformation, "order");
        Intrinsics.checkNotNullParameter(orionCommerceInput, "commerceInput");
        Intrinsics.checkNotNullParameter(orionPaymentsSession, "paymentSession");
        this.order = orionOrderWithItemsInformation;
        this.commerceInput = orionCommerceInput;
        this.paymentSession = orionPaymentsSession;
    }

    public static /* synthetic */ OrionGeniePlusOrderCheckout copy$default(OrionGeniePlusOrderCheckout orionGeniePlusOrderCheckout, OrionOrderWithItemsInformation orionOrderWithItemsInformation, OrionCommerceInput orionCommerceInput, OrionPaymentsSession orionPaymentsSession, int i, Object obj) {
        if ((i & 1) != 0) {
            orionOrderWithItemsInformation = orionGeniePlusOrderCheckout.order;
        }
        if ((i & 2) != 0) {
            orionCommerceInput = orionGeniePlusOrderCheckout.commerceInput;
        }
        if ((i & 4) != 0) {
            orionPaymentsSession = orionGeniePlusOrderCheckout.paymentSession;
        }
        return orionGeniePlusOrderCheckout.copy(orionOrderWithItemsInformation, orionCommerceInput, orionPaymentsSession);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionOrderWithItemsInformation getOrder() {
        return this.order;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionCommerceInput getCommerceInput() {
        return this.commerceInput;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionPaymentsSession getPaymentSession() {
        return this.paymentSession;
    }

    @NotNull
    public final OrionGeniePlusOrderCheckout copy(@NotNull OrionOrderWithItemsInformation order, @NotNull OrionCommerceInput commerceInput, @NotNull OrionPaymentsSession paymentSession) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(commerceInput, "commerceInput");
        Intrinsics.checkNotNullParameter(paymentSession, "paymentSession");
        return new OrionGeniePlusOrderCheckout(order, commerceInput, paymentSession);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusOrderCheckout)) {
            return false;
        }
        OrionGeniePlusOrderCheckout orionGeniePlusOrderCheckout = (OrionGeniePlusOrderCheckout) other;
        return Intrinsics.areEqual(this.order, orionGeniePlusOrderCheckout.order) && Intrinsics.areEqual(this.commerceInput, orionGeniePlusOrderCheckout.commerceInput) && Intrinsics.areEqual(this.paymentSession, orionGeniePlusOrderCheckout.paymentSession);
    }

    @NotNull
    public final OrionCommerceInput getCommerceInput() {
        return this.commerceInput;
    }

    @NotNull
    public final OrionOrderWithItemsInformation getOrder() {
        return this.order;
    }

    @NotNull
    public final OrionPaymentsSession getPaymentSession() {
        return this.paymentSession;
    }

    public int hashCode() {
        return (((this.order.hashCode() * 31) + this.commerceInput.hashCode()) * 31) + this.paymentSession.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusOrderCheckout(order=" + this.order + ", commerceInput=" + this.commerceInput + ", paymentSession=" + this.paymentSession + ")";
    }
}
