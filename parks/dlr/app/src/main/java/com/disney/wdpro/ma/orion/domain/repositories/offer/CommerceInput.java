package com.disney.wdpro.ma.orion.domain.repositories.offer;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/CommerceInput;", "Landroid/os/Parcelable;", "orderConfiguration", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderConfiguration;", "items", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderItem;", "businessContext", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/BusinessContext;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderConfiguration;Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/BusinessContext;)V", "getOrderConfiguration", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderConfiguration;", "getItems", "()Ljava/util/List;", "getBusinessContext", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/BusinessContext;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CommerceInput implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CommerceInput> CREATOR = new Creator();

    @NotNull
    private final BusinessContext businessContext;

    @NotNull
    private final List<OrderItem> items;

    @NotNull
    private final OrderConfiguration orderConfiguration;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CommerceInput> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CommerceInput createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            OrderConfiguration orderConfigurationCreateFromParcel = OrderConfiguration.CREATOR.createFromParcel(parcel);
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(OrderItem.CREATOR.createFromParcel(parcel));
            }
            return new CommerceInput(orderConfigurationCreateFromParcel, arrayList, BusinessContext.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CommerceInput[] newArray(int i) {
            return new CommerceInput[i];
        }
    }

    public CommerceInput(@NotNull OrderConfiguration orderConfiguration, @NotNull List<OrderItem> list, @NotNull BusinessContext businessContext) {
        Intrinsics.checkNotNullParameter(orderConfiguration, "orderConfiguration");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(businessContext, "businessContext");
        this.orderConfiguration = orderConfiguration;
        this.items = list;
        this.businessContext = businessContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CommerceInput copy$default(CommerceInput commerceInput, OrderConfiguration orderConfiguration, List list, BusinessContext businessContext, int i, Object obj) {
        if ((i & 1) != 0) {
            orderConfiguration = commerceInput.orderConfiguration;
        }
        if ((i & 2) != 0) {
            list = commerceInput.items;
        }
        if ((i & 4) != 0) {
            businessContext = commerceInput.businessContext;
        }
        return commerceInput.copy(orderConfiguration, list, businessContext);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrderConfiguration getOrderConfiguration() {
        return this.orderConfiguration;
    }

    @NotNull
    public final List<OrderItem> component2() {
        return this.items;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BusinessContext getBusinessContext() {
        return this.businessContext;
    }

    @NotNull
    public final CommerceInput copy(@NotNull OrderConfiguration orderConfiguration, @NotNull List<OrderItem> items, @NotNull BusinessContext businessContext) {
        Intrinsics.checkNotNullParameter(orderConfiguration, "orderConfiguration");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(businessContext, "businessContext");
        return new CommerceInput(orderConfiguration, items, businessContext);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommerceInput)) {
            return false;
        }
        CommerceInput commerceInput = (CommerceInput) other;
        return Intrinsics.areEqual(this.orderConfiguration, commerceInput.orderConfiguration) && Intrinsics.areEqual(this.items, commerceInput.items) && Intrinsics.areEqual(this.businessContext, commerceInput.businessContext);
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
        return (((this.orderConfiguration.hashCode() * 31) + this.items.hashCode()) * 31) + this.businessContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "CommerceInput(orderConfiguration=" + this.orderConfiguration + ", items=" + this.items + ", businessContext=" + this.businessContext + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.orderConfiguration.writeToParcel(dest, flags);
        List<OrderItem> list = this.items;
        dest.writeInt(list.size());
        Iterator<OrderItem> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        this.businessContext.writeToParcel(dest, flags);
    }
}
