package com.disney.wdpro.ma.orion.domain.repositories.payment;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionCommerceInput;", "Landroid/os/Parcelable;", "businessContext", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionBusinessContext;", "orderConfiguration", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionSalesType;", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderConfiguration;", "items", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderItem;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionBusinessContext;Ljava/util/Map;Ljava/util/List;)V", "getBusinessContext", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionBusinessContext;", "getOrderConfiguration", "()Ljava/util/Map;", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCommerceInput implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionCommerceInput> CREATOR = new Creator();

    @NotNull
    private final OrionBusinessContext businessContext;

    @NotNull
    private final List<OrionOrderItem> items;

    @NotNull
    private final Map<OrionSalesType, OrionOrderConfiguration> orderConfiguration;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionCommerceInput> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionCommerceInput createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            OrionBusinessContext orionBusinessContextCreateFromParcel = OrionBusinessContext.CREATOR.createFromParcel(parcel);
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(OrionSalesType.CREATOR.createFromParcel(parcel), OrionOrderConfiguration.CREATOR.createFromParcel(parcel));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(OrionOrderItem.CREATOR.createFromParcel(parcel));
            }
            return new OrionCommerceInput(orionBusinessContextCreateFromParcel, linkedHashMap, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionCommerceInput[] newArray(int i) {
            return new OrionCommerceInput[i];
        }
    }

    public OrionCommerceInput(@NotNull OrionBusinessContext orionBusinessContext, @NotNull Map<OrionSalesType, OrionOrderConfiguration> map, @NotNull List<OrionOrderItem> list) {
        Intrinsics.checkNotNullParameter(orionBusinessContext, "businessContext");
        Intrinsics.checkNotNullParameter(map, "orderConfiguration");
        Intrinsics.checkNotNullParameter(list, "items");
        this.businessContext = orionBusinessContext;
        this.orderConfiguration = map;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionCommerceInput copy$default(OrionCommerceInput orionCommerceInput, OrionBusinessContext orionBusinessContext, Map map, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            orionBusinessContext = orionCommerceInput.businessContext;
        }
        if ((i & 2) != 0) {
            map = orionCommerceInput.orderConfiguration;
        }
        if ((i & 4) != 0) {
            list = orionCommerceInput.items;
        }
        return orionCommerceInput.copy(orionBusinessContext, map, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionBusinessContext getBusinessContext() {
        return this.businessContext;
    }

    @NotNull
    public final Map<OrionSalesType, OrionOrderConfiguration> component2() {
        return this.orderConfiguration;
    }

    @NotNull
    public final List<OrionOrderItem> component3() {
        return this.items;
    }

    @NotNull
    public final OrionCommerceInput copy(@NotNull OrionBusinessContext businessContext, @NotNull Map<OrionSalesType, OrionOrderConfiguration> orderConfiguration, @NotNull List<OrionOrderItem> items) {
        Intrinsics.checkNotNullParameter(businessContext, "businessContext");
        Intrinsics.checkNotNullParameter(orderConfiguration, "orderConfiguration");
        Intrinsics.checkNotNullParameter(items, "items");
        return new OrionCommerceInput(businessContext, orderConfiguration, items);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionCommerceInput)) {
            return false;
        }
        OrionCommerceInput orionCommerceInput = (OrionCommerceInput) other;
        return Intrinsics.areEqual(this.businessContext, orionCommerceInput.businessContext) && Intrinsics.areEqual(this.orderConfiguration, orionCommerceInput.orderConfiguration) && Intrinsics.areEqual(this.items, orionCommerceInput.items);
    }

    @NotNull
    public final OrionBusinessContext getBusinessContext() {
        return this.businessContext;
    }

    @NotNull
    public final List<OrionOrderItem> getItems() {
        return this.items;
    }

    @NotNull
    public final Map<OrionSalesType, OrionOrderConfiguration> getOrderConfiguration() {
        return this.orderConfiguration;
    }

    public int hashCode() {
        return (((this.businessContext.hashCode() * 31) + this.orderConfiguration.hashCode()) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionCommerceInput(businessContext=" + this.businessContext + ", orderConfiguration=" + this.orderConfiguration + ", items=" + this.items + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.businessContext.writeToParcel(dest, flags);
        Map<OrionSalesType, OrionOrderConfiguration> map = this.orderConfiguration;
        dest.writeInt(map.size());
        for (Map.Entry<OrionSalesType, OrionOrderConfiguration> entry : map.entrySet()) {
            entry.getKey().writeToParcel(dest, flags);
            entry.getValue().writeToParcel(dest, flags);
        }
        List<OrionOrderItem> list = this.items;
        dest.writeInt(list.size());
        Iterator<OrionOrderItem> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
