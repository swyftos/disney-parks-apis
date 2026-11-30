package com.disney.commerce.hkdlcommercelib.features.membership.data.response;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/ProfileRoleBenefitsResponse;", C4Constants.LogDomain.DEFAULT, "discounts", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/DiscountResponse;", "entitlements", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/EntitlementResponse;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getDiscounts", "()Ljava/util/List;", "getEntitlements", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProfileRoleBenefitsResponse {
    public static final int $stable = 8;
    private final List<DiscountResponse> discounts;
    private final List<EntitlementResponse> entitlements;

    public ProfileRoleBenefitsResponse(List<DiscountResponse> list, List<EntitlementResponse> list2) {
        Intrinsics.checkNotNullParameter(list, "discounts");
        Intrinsics.checkNotNullParameter(list2, "entitlements");
        this.discounts = list;
        this.entitlements = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileRoleBenefitsResponse copy$default(ProfileRoleBenefitsResponse profileRoleBenefitsResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = profileRoleBenefitsResponse.discounts;
        }
        if ((i & 2) != 0) {
            list2 = profileRoleBenefitsResponse.entitlements;
        }
        return profileRoleBenefitsResponse.copy(list, list2);
    }

    public final List<DiscountResponse> component1() {
        return this.discounts;
    }

    public final List<EntitlementResponse> component2() {
        return this.entitlements;
    }

    public final ProfileRoleBenefitsResponse copy(List<DiscountResponse> discounts, List<EntitlementResponse> entitlements) {
        Intrinsics.checkNotNullParameter(discounts, "discounts");
        Intrinsics.checkNotNullParameter(entitlements, "entitlements");
        return new ProfileRoleBenefitsResponse(discounts, entitlements);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileRoleBenefitsResponse)) {
            return false;
        }
        ProfileRoleBenefitsResponse profileRoleBenefitsResponse = (ProfileRoleBenefitsResponse) other;
        return Intrinsics.areEqual(this.discounts, profileRoleBenefitsResponse.discounts) && Intrinsics.areEqual(this.entitlements, profileRoleBenefitsResponse.entitlements);
    }

    public final List<DiscountResponse> getDiscounts() {
        return this.discounts;
    }

    public final List<EntitlementResponse> getEntitlements() {
        return this.entitlements;
    }

    public int hashCode() {
        return (this.discounts.hashCode() * 31) + this.entitlements.hashCode();
    }

    public String toString() {
        return "ProfileRoleBenefitsResponse(discounts=" + this.discounts + ", entitlements=" + this.entitlements + ")";
    }
}
