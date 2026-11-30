package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/AddToCartRequest;", "", "facilityId", "", "newItem", "items", "", "Lcom/disney/wdpro/sag/data/service/model/CartItem;", "applyDiscounts", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getFacilityId", "()Ljava/lang/String;", "getNewItem", "getItems", "()Ljava/util/List;", "getApplyDiscounts", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class AddToCartRequest {
    public static final int $stable = 8;
    private final boolean applyDiscounts;

    @NotNull
    private final String facilityId;

    @NotNull
    private final List<CartItem> items;

    @Nullable
    private final String newItem;

    public AddToCartRequest(@NotNull String str, @Nullable String str2, @NotNull List<CartItem> list, boolean z) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(list, "items");
        this.facilityId = str;
        this.newItem = str2;
        this.items = list;
        this.applyDiscounts = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddToCartRequest copy$default(AddToCartRequest addToCartRequest, String str, String str2, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = addToCartRequest.facilityId;
        }
        if ((i & 2) != 0) {
            str2 = addToCartRequest.newItem;
        }
        if ((i & 4) != 0) {
            list = addToCartRequest.items;
        }
        if ((i & 8) != 0) {
            z = addToCartRequest.applyDiscounts;
        }
        return addToCartRequest.copy(str, str2, list, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNewItem() {
        return this.newItem;
    }

    @NotNull
    public final List<CartItem> component3() {
        return this.items;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getApplyDiscounts() {
        return this.applyDiscounts;
    }

    @NotNull
    public final AddToCartRequest copy(@NotNull String facilityId, @Nullable String newItem, @NotNull List<CartItem> items, boolean applyDiscounts) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(items, "items");
        return new AddToCartRequest(facilityId, newItem, items, applyDiscounts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddToCartRequest)) {
            return false;
        }
        AddToCartRequest addToCartRequest = (AddToCartRequest) other;
        return Intrinsics.areEqual(this.facilityId, addToCartRequest.facilityId) && Intrinsics.areEqual(this.newItem, addToCartRequest.newItem) && Intrinsics.areEqual(this.items, addToCartRequest.items) && this.applyDiscounts == addToCartRequest.applyDiscounts;
    }

    public final boolean getApplyDiscounts() {
        return this.applyDiscounts;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final List<CartItem> getItems() {
        return this.items;
    }

    @Nullable
    public final String getNewItem() {
        return this.newItem;
    }

    public int hashCode() {
        int iHashCode = this.facilityId.hashCode() * 31;
        String str = this.newItem;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.items.hashCode()) * 31) + Boolean.hashCode(this.applyDiscounts);
    }

    @NotNull
    public String toString() {
        return "AddToCartRequest(facilityId=" + this.facilityId + ", newItem=" + this.newItem + ", items=" + this.items + ", applyDiscounts=" + this.applyDiscounts + ")";
    }

    public /* synthetic */ AddToCartRequest(String str, String str2, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, list, z);
    }
}
