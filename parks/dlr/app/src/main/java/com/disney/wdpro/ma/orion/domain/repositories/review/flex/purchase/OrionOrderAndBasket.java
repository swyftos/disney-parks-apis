package com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionOrderAndBasket;", "", "order", "Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionOrder;", "commerceInput", "", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionOrder;Ljava/lang/String;)V", "getOrder", "()Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionOrder;", "getCommerceInput", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionOrderAndBasket {

    @NotNull
    private final String commerceInput;

    @NotNull
    private final OrionOrder order;

    public OrionOrderAndBasket(@NotNull OrionOrder orionOrder, @NotNull String str) {
        Intrinsics.checkNotNullParameter(orionOrder, "order");
        Intrinsics.checkNotNullParameter(str, "commerceInput");
        this.order = orionOrder;
        this.commerceInput = str;
    }

    public static /* synthetic */ OrionOrderAndBasket copy$default(OrionOrderAndBasket orionOrderAndBasket, OrionOrder orionOrder, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            orionOrder = orionOrderAndBasket.order;
        }
        if ((i & 2) != 0) {
            str = orionOrderAndBasket.commerceInput;
        }
        return orionOrderAndBasket.copy(orionOrder, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionOrder getOrder() {
        return this.order;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCommerceInput() {
        return this.commerceInput;
    }

    @NotNull
    public final OrionOrderAndBasket copy(@NotNull OrionOrder order, @NotNull String commerceInput) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(commerceInput, "commerceInput");
        return new OrionOrderAndBasket(order, commerceInput);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionOrderAndBasket)) {
            return false;
        }
        OrionOrderAndBasket orionOrderAndBasket = (OrionOrderAndBasket) other;
        return Intrinsics.areEqual(this.order, orionOrderAndBasket.order) && Intrinsics.areEqual(this.commerceInput, orionOrderAndBasket.commerceInput);
    }

    @NotNull
    public final String getCommerceInput() {
        return this.commerceInput;
    }

    @NotNull
    public final OrionOrder getOrder() {
        return this.order;
    }

    public int hashCode() {
        return (this.order.hashCode() * 31) + this.commerceInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionOrderAndBasket(order=" + this.order + ", commerceInput=" + this.commerceInput + ")";
    }
}
