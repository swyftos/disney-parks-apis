package com.disney.commerce.hkdlcommercelib.features.voucher;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.views.bases.route.IRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherRoute;", "Lcom/disney/hkdlcore/views/bases/route/IRoute;", VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, C4Constants.LogDomain.DEFAULT, "isVoucherEmpty", C4Constants.LogDomain.DEFAULT, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getListingId", "()Ljava/lang/String;", "()Z", "getEntryPoint", "component1", "component2", "component3", "copy", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class VoucherRoute implements IRoute {
    public static final int $stable = 0;
    private final String entryPoint;
    private final boolean isVoucherEmpty;
    private final String listingId;

    public VoucherRoute(String str, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(str, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        Intrinsics.checkNotNullParameter(str2, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        this.listingId = str;
        this.isVoucherEmpty = z;
        this.entryPoint = str2;
    }

    public static /* synthetic */ VoucherRoute copy$default(VoucherRoute voucherRoute, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = voucherRoute.listingId;
        }
        if ((i & 2) != 0) {
            z = voucherRoute.isVoucherEmpty;
        }
        if ((i & 4) != 0) {
            str2 = voucherRoute.entryPoint;
        }
        return voucherRoute.copy(str, z, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getListingId() {
        return this.listingId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsVoucherEmpty() {
        return this.isVoucherEmpty;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEntryPoint() {
        return this.entryPoint;
    }

    public final VoucherRoute copy(String listingId, boolean isVoucherEmpty, String entryPoint) {
        Intrinsics.checkNotNullParameter(listingId, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        Intrinsics.checkNotNullParameter(entryPoint, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        return new VoucherRoute(listingId, isVoucherEmpty, entryPoint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoucherRoute)) {
            return false;
        }
        VoucherRoute voucherRoute = (VoucherRoute) other;
        return Intrinsics.areEqual(this.listingId, voucherRoute.listingId) && this.isVoucherEmpty == voucherRoute.isVoucherEmpty && Intrinsics.areEqual(this.entryPoint, voucherRoute.entryPoint);
    }

    public final String getEntryPoint() {
        return this.entryPoint;
    }

    public final String getListingId() {
        return this.listingId;
    }

    public int hashCode() {
        return (((this.listingId.hashCode() * 31) + Boolean.hashCode(this.isVoucherEmpty)) * 31) + this.entryPoint.hashCode();
    }

    public final boolean isVoucherEmpty() {
        return this.isVoucherEmpty;
    }

    public String toString() {
        return "VoucherRoute(listingId=" + this.listingId + ", isVoucherEmpty=" + this.isVoucherEmpty + ", entryPoint=" + this.entryPoint + ")";
    }
}
