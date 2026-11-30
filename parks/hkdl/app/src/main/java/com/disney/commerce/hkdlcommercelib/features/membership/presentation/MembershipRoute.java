package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.hkdlcore.views.bases.route.IRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipRoute;", "Lcom/disney/hkdlcore/views/bases/route/IRoute;", VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, C4Constants.LogDomain.DEFAULT, MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Z)V", "getListingId", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MembershipRoute implements IRoute {
    public static final int $stable = 0;
    private final boolean isAppliedEntitlement;
    private final String listingId;

    public MembershipRoute(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        this.listingId = str;
        this.isAppliedEntitlement = z;
    }

    public static /* synthetic */ MembershipRoute copy$default(MembershipRoute membershipRoute, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = membershipRoute.listingId;
        }
        if ((i & 2) != 0) {
            z = membershipRoute.isAppliedEntitlement;
        }
        return membershipRoute.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getListingId() {
        return this.listingId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsAppliedEntitlement() {
        return this.isAppliedEntitlement;
    }

    public final MembershipRoute copy(String listingId, boolean isAppliedEntitlement) {
        Intrinsics.checkNotNullParameter(listingId, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        return new MembershipRoute(listingId, isAppliedEntitlement);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MembershipRoute)) {
            return false;
        }
        MembershipRoute membershipRoute = (MembershipRoute) other;
        return Intrinsics.areEqual(this.listingId, membershipRoute.listingId) && this.isAppliedEntitlement == membershipRoute.isAppliedEntitlement;
    }

    public final String getListingId() {
        return this.listingId;
    }

    public int hashCode() {
        return (this.listingId.hashCode() * 31) + Boolean.hashCode(this.isAppliedEntitlement);
    }

    public final boolean isAppliedEntitlement() {
        return this.isAppliedEntitlement;
    }

    public String toString() {
        return "MembershipRoute(listingId=" + this.listingId + ", isAppliedEntitlement=" + this.isAppliedEntitlement + ")";
    }
}
