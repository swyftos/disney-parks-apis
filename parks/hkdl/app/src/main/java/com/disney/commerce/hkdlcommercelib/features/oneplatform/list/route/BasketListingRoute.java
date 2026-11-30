package com.disney.commerce.hkdlcommercelib.features.oneplatform.list.route;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.views.bases.route.IRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/route/BasketListingRoute;", "Lcom/disney/hkdlcore/views/bases/route/IRoute;", "listingsId", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getListingsId", "()Ljava/lang/String;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BasketListingRoute implements IRoute {
    public static final int $stable = 0;
    private final String listingsId;

    public BasketListingRoute(String str) {
        Intrinsics.checkNotNullParameter(str, "listingsId");
        this.listingsId = str;
    }

    public static /* synthetic */ BasketListingRoute copy$default(BasketListingRoute basketListingRoute, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = basketListingRoute.listingsId;
        }
        return basketListingRoute.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getListingsId() {
        return this.listingsId;
    }

    public final BasketListingRoute copy(String listingsId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        return new BasketListingRoute(listingsId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BasketListingRoute) && Intrinsics.areEqual(this.listingsId, ((BasketListingRoute) other).listingsId);
    }

    public final String getListingsId() {
        return this.listingsId;
    }

    public int hashCode() {
        return this.listingsId.hashCode();
    }

    public String toString() {
        return "BasketListingRoute(listingsId=" + this.listingsId + ")";
    }
}
