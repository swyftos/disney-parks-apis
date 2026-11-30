package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003JC\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/hkdlcore/data/model/OnePlatformOrders;", C4Constants.LogDomain.DEFAULT, "daysSinceCreation", C4Constants.LogDomain.DEFAULT, "salesChannel", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "productType", "productSubType", "<init>", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;)V", "getDaysSinceCreation", "()I", "getSalesChannel", "()Ljava/util/List;", "getProductType", "getProductSubType", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OnePlatformOrders {
    public static final int $stable = 8;
    private final int daysSinceCreation;
    private final List<String> productSubType;
    private final List<String> productType;
    private final List<String> salesChannel;

    public OnePlatformOrders(int i, List<String> list, List<String> list2, List<String> list3) {
        Intrinsics.checkNotNullParameter(list, "salesChannel");
        Intrinsics.checkNotNullParameter(list2, "productType");
        Intrinsics.checkNotNullParameter(list3, "productSubType");
        this.daysSinceCreation = i;
        this.salesChannel = list;
        this.productType = list2;
        this.productSubType = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OnePlatformOrders copy$default(OnePlatformOrders onePlatformOrders, int i, List list, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = onePlatformOrders.daysSinceCreation;
        }
        if ((i2 & 2) != 0) {
            list = onePlatformOrders.salesChannel;
        }
        if ((i2 & 4) != 0) {
            list2 = onePlatformOrders.productType;
        }
        if ((i2 & 8) != 0) {
            list3 = onePlatformOrders.productSubType;
        }
        return onePlatformOrders.copy(i, list, list2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDaysSinceCreation() {
        return this.daysSinceCreation;
    }

    public final List<String> component2() {
        return this.salesChannel;
    }

    public final List<String> component3() {
        return this.productType;
    }

    public final List<String> component4() {
        return this.productSubType;
    }

    public final OnePlatformOrders copy(int daysSinceCreation, List<String> salesChannel, List<String> productType, List<String> productSubType) {
        Intrinsics.checkNotNullParameter(salesChannel, "salesChannel");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(productSubType, "productSubType");
        return new OnePlatformOrders(daysSinceCreation, salesChannel, productType, productSubType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnePlatformOrders)) {
            return false;
        }
        OnePlatformOrders onePlatformOrders = (OnePlatformOrders) other;
        return this.daysSinceCreation == onePlatformOrders.daysSinceCreation && Intrinsics.areEqual(this.salesChannel, onePlatformOrders.salesChannel) && Intrinsics.areEqual(this.productType, onePlatformOrders.productType) && Intrinsics.areEqual(this.productSubType, onePlatformOrders.productSubType);
    }

    public final int getDaysSinceCreation() {
        return this.daysSinceCreation;
    }

    public final List<String> getProductSubType() {
        return this.productSubType;
    }

    public final List<String> getProductType() {
        return this.productType;
    }

    public final List<String> getSalesChannel() {
        return this.salesChannel;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.daysSinceCreation) * 31) + this.salesChannel.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.productSubType.hashCode();
    }

    public String toString() {
        return "OnePlatformOrders(daysSinceCreation=" + this.daysSinceCreation + ", salesChannel=" + this.salesChannel + ", productType=" + this.productType + ", productSubType=" + this.productSubType + ")";
    }
}
