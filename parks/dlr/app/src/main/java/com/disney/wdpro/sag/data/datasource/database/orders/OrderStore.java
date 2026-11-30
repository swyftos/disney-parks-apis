package com.disney.wdpro.sag.data.datasource.database.orders;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderStore;", "", "facilityId", "", ServicesConstants.NAME, "ancestorName", "ancestorLand", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "getName", "getAncestorName", "getAncestorLand", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class OrderStore {
    public static final int $stable = 0;

    @Nullable
    private final String ancestorLand;

    @Nullable
    private final String ancestorName;

    @NotNull
    private final String facilityId;

    @Nullable
    private final String name;

    public OrderStore(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        this.facilityId = str;
        this.name = str2;
        this.ancestorName = str3;
        this.ancestorLand = str4;
    }

    public static /* synthetic */ OrderStore copy$default(OrderStore orderStore, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderStore.facilityId;
        }
        if ((i & 2) != 0) {
            str2 = orderStore.name;
        }
        if ((i & 4) != 0) {
            str3 = orderStore.ancestorName;
        }
        if ((i & 8) != 0) {
            str4 = orderStore.ancestorLand;
        }
        return orderStore.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAncestorName() {
        return this.ancestorName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAncestorLand() {
        return this.ancestorLand;
    }

    @NotNull
    public final OrderStore copy(@NotNull String facilityId, @Nullable String name, @Nullable String ancestorName, @Nullable String ancestorLand) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return new OrderStore(facilityId, name, ancestorName, ancestorLand);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderStore)) {
            return false;
        }
        OrderStore orderStore = (OrderStore) other;
        return Intrinsics.areEqual(this.facilityId, orderStore.facilityId) && Intrinsics.areEqual(this.name, orderStore.name) && Intrinsics.areEqual(this.ancestorName, orderStore.ancestorName) && Intrinsics.areEqual(this.ancestorLand, orderStore.ancestorLand);
    }

    @Nullable
    public final String getAncestorLand() {
        return this.ancestorLand;
    }

    @Nullable
    public final String getAncestorName() {
        return this.ancestorName;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = this.facilityId.hashCode() * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ancestorName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ancestorLand;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderStore(facilityId=" + this.facilityId + ", name=" + this.name + ", ancestorName=" + this.ancestorName + ", ancestorLand=" + this.ancestorLand + ")";
    }
}
