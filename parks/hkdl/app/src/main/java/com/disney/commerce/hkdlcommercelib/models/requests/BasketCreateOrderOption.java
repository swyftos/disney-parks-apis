package com.disney.commerce.hkdlcommercelib.models.requests;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ>\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateOrderOption;", C4Constants.LogDomain.DEFAULT, "SERVE_METHOD", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "PICKUP_METHOD", "NO_OF_GUEST", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "getSERVE_METHOD", "()Ljava/util/List;", "getPICKUP_METHOD", "getNO_OF_GUEST", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateOrderOption;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BasketCreateOrderOption {
    public static final int $stable = 8;
    private final Integer NO_OF_GUEST;
    private final List<String> PICKUP_METHOD;
    private final List<String> SERVE_METHOD;

    public BasketCreateOrderOption() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BasketCreateOrderOption copy$default(BasketCreateOrderOption basketCreateOrderOption, List list, List list2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            list = basketCreateOrderOption.SERVE_METHOD;
        }
        if ((i & 2) != 0) {
            list2 = basketCreateOrderOption.PICKUP_METHOD;
        }
        if ((i & 4) != 0) {
            num = basketCreateOrderOption.NO_OF_GUEST;
        }
        return basketCreateOrderOption.copy(list, list2, num);
    }

    public final List<String> component1() {
        return this.SERVE_METHOD;
    }

    public final List<String> component2() {
        return this.PICKUP_METHOD;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getNO_OF_GUEST() {
        return this.NO_OF_GUEST;
    }

    public final BasketCreateOrderOption copy(List<String> SERVE_METHOD, List<String> PICKUP_METHOD, Integer NO_OF_GUEST) {
        return new BasketCreateOrderOption(SERVE_METHOD, PICKUP_METHOD, NO_OF_GUEST);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasketCreateOrderOption)) {
            return false;
        }
        BasketCreateOrderOption basketCreateOrderOption = (BasketCreateOrderOption) other;
        return Intrinsics.areEqual(this.SERVE_METHOD, basketCreateOrderOption.SERVE_METHOD) && Intrinsics.areEqual(this.PICKUP_METHOD, basketCreateOrderOption.PICKUP_METHOD) && Intrinsics.areEqual(this.NO_OF_GUEST, basketCreateOrderOption.NO_OF_GUEST);
    }

    public final Integer getNO_OF_GUEST() {
        return this.NO_OF_GUEST;
    }

    public final List<String> getPICKUP_METHOD() {
        return this.PICKUP_METHOD;
    }

    public final List<String> getSERVE_METHOD() {
        return this.SERVE_METHOD;
    }

    public int hashCode() {
        List<String> list = this.SERVE_METHOD;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.PICKUP_METHOD;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.NO_OF_GUEST;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "BasketCreateOrderOption(SERVE_METHOD=" + this.SERVE_METHOD + ", PICKUP_METHOD=" + this.PICKUP_METHOD + ", NO_OF_GUEST=" + this.NO_OF_GUEST + ")";
    }

    public BasketCreateOrderOption(List<String> list, List<String> list2, Integer num) {
        this.SERVE_METHOD = list;
        this.PICKUP_METHOD = list2;
        this.NO_OF_GUEST = num;
    }

    public /* synthetic */ BasketCreateOrderOption(List list, List list2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2, (i & 4) != 0 ? null : num);
    }
}
