package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J>\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/hkdlcore/data/model/OrderOptions;", C4Constants.LogDomain.DEFAULT, "NO_OF_GUEST", C4Constants.LogDomain.DEFAULT, "SERVE_METHOD", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "PICKUP_METHOD", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;)V", "getNO_OF_GUEST", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSERVE_METHOD", "()Ljava/util/List;", "getPICKUP_METHOD", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;)Lcom/disney/hkdlcore/data/model/OrderOptions;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderOptions {
    public static final int $stable = 8;
    private final Boolean NO_OF_GUEST;
    private final List<String> PICKUP_METHOD;
    private final List<String> SERVE_METHOD;

    public OrderOptions() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderOptions copy$default(OrderOptions orderOptions, Boolean bool, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = orderOptions.NO_OF_GUEST;
        }
        if ((i & 2) != 0) {
            list = orderOptions.SERVE_METHOD;
        }
        if ((i & 4) != 0) {
            list2 = orderOptions.PICKUP_METHOD;
        }
        return orderOptions.copy(bool, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getNO_OF_GUEST() {
        return this.NO_OF_GUEST;
    }

    public final List<String> component2() {
        return this.SERVE_METHOD;
    }

    public final List<String> component3() {
        return this.PICKUP_METHOD;
    }

    public final OrderOptions copy(Boolean NO_OF_GUEST, List<String> SERVE_METHOD, List<String> PICKUP_METHOD) {
        return new OrderOptions(NO_OF_GUEST, SERVE_METHOD, PICKUP_METHOD);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderOptions)) {
            return false;
        }
        OrderOptions orderOptions = (OrderOptions) other;
        return Intrinsics.areEqual(this.NO_OF_GUEST, orderOptions.NO_OF_GUEST) && Intrinsics.areEqual(this.SERVE_METHOD, orderOptions.SERVE_METHOD) && Intrinsics.areEqual(this.PICKUP_METHOD, orderOptions.PICKUP_METHOD);
    }

    public final Boolean getNO_OF_GUEST() {
        return this.NO_OF_GUEST;
    }

    public final List<String> getPICKUP_METHOD() {
        return this.PICKUP_METHOD;
    }

    public final List<String> getSERVE_METHOD() {
        return this.SERVE_METHOD;
    }

    public int hashCode() {
        Boolean bool = this.NO_OF_GUEST;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.SERVE_METHOD;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.PICKUP_METHOD;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "OrderOptions(NO_OF_GUEST=" + this.NO_OF_GUEST + ", SERVE_METHOD=" + this.SERVE_METHOD + ", PICKUP_METHOD=" + this.PICKUP_METHOD + ")";
    }

    public OrderOptions(Boolean bool, List<String> list, List<String> list2) {
        this.NO_OF_GUEST = bool;
        this.SERVE_METHOD = list;
        this.PICKUP_METHOD = list2;
    }

    public /* synthetic */ OrderOptions(Boolean bool, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2);
    }
}
