package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/CommerceInput;", "", "businessContext", "Lcom/disney/wdpro/ma/orion/services/ea/models/BusinessContext;", "orderConfiguration", "Lcom/disney/wdpro/ma/orion/services/ea/models/OrderConfiguration;", "items", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/OrderItem;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/BusinessContext;Lcom/disney/wdpro/ma/orion/services/ea/models/OrderConfiguration;Ljava/util/List;)V", "getBusinessContext", "()Lcom/disney/wdpro/ma/orion/services/ea/models/BusinessContext;", "getOrderConfiguration", "()Lcom/disney/wdpro/ma/orion/services/ea/models/OrderConfiguration;", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CommerceInput {

    @NotNull
    private final BusinessContext businessContext;

    @NotNull
    private final List<OrderItem> items;

    @NotNull
    private final OrderConfiguration orderConfiguration;

    public CommerceInput(@NotNull BusinessContext businessContext, @NotNull OrderConfiguration orderConfiguration, @NotNull List<OrderItem> list) {
        Intrinsics.checkNotNullParameter(businessContext, "businessContext");
        Intrinsics.checkNotNullParameter(orderConfiguration, "orderConfiguration");
        Intrinsics.checkNotNullParameter(list, "items");
        this.businessContext = businessContext;
        this.orderConfiguration = orderConfiguration;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CommerceInput copy$default(CommerceInput commerceInput, BusinessContext businessContext, OrderConfiguration orderConfiguration, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            businessContext = commerceInput.businessContext;
        }
        if ((i & 2) != 0) {
            orderConfiguration = commerceInput.orderConfiguration;
        }
        if ((i & 4) != 0) {
            list = commerceInput.items;
        }
        return commerceInput.copy(businessContext, orderConfiguration, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BusinessContext getBusinessContext() {
        return this.businessContext;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrderConfiguration getOrderConfiguration() {
        return this.orderConfiguration;
    }

    @NotNull
    public final List<OrderItem> component3() {
        return this.items;
    }

    @NotNull
    public final CommerceInput copy(@NotNull BusinessContext businessContext, @NotNull OrderConfiguration orderConfiguration, @NotNull List<OrderItem> items) {
        Intrinsics.checkNotNullParameter(businessContext, "businessContext");
        Intrinsics.checkNotNullParameter(orderConfiguration, "orderConfiguration");
        Intrinsics.checkNotNullParameter(items, "items");
        return new CommerceInput(businessContext, orderConfiguration, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommerceInput)) {
            return false;
        }
        CommerceInput commerceInput = (CommerceInput) other;
        return Intrinsics.areEqual(this.businessContext, commerceInput.businessContext) && Intrinsics.areEqual(this.orderConfiguration, commerceInput.orderConfiguration) && Intrinsics.areEqual(this.items, commerceInput.items);
    }

    @NotNull
    public final BusinessContext getBusinessContext() {
        return this.businessContext;
    }

    @NotNull
    public final List<OrderItem> getItems() {
        return this.items;
    }

    @NotNull
    public final OrderConfiguration getOrderConfiguration() {
        return this.orderConfiguration;
    }

    public int hashCode() {
        return (((this.businessContext.hashCode() * 31) + this.orderConfiguration.hashCode()) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "CommerceInput(businessContext=" + this.businessContext + ", orderConfiguration=" + this.orderConfiguration + ", items=" + this.items + ")";
    }
}
