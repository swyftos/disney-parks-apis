package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipDisplayModel;", C4Constants.LogDomain.DEFAULT, "discountSectionDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipDiscountSectionDisplayModel;", "entitlementDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipEntitlementSectionDisplayModel;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipDiscountSectionDisplayModel;Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipEntitlementSectionDisplayModel;)V", "getDiscountSectionDisplayModel", "()Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipDiscountSectionDisplayModel;", "getEntitlementDisplayModel", "()Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipEntitlementSectionDisplayModel;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MembershipDisplayModel {
    public static final int $stable = 8;
    private final MembershipDiscountSectionDisplayModel discountSectionDisplayModel;
    private final MembershipEntitlementSectionDisplayModel entitlementDisplayModel;

    public MembershipDisplayModel(MembershipDiscountSectionDisplayModel membershipDiscountSectionDisplayModel, MembershipEntitlementSectionDisplayModel membershipEntitlementSectionDisplayModel) {
        Intrinsics.checkNotNullParameter(membershipDiscountSectionDisplayModel, "discountSectionDisplayModel");
        Intrinsics.checkNotNullParameter(membershipEntitlementSectionDisplayModel, "entitlementDisplayModel");
        this.discountSectionDisplayModel = membershipDiscountSectionDisplayModel;
        this.entitlementDisplayModel = membershipEntitlementSectionDisplayModel;
    }

    public static /* synthetic */ MembershipDisplayModel copy$default(MembershipDisplayModel membershipDisplayModel, MembershipDiscountSectionDisplayModel membershipDiscountSectionDisplayModel, MembershipEntitlementSectionDisplayModel membershipEntitlementSectionDisplayModel, int i, Object obj) {
        if ((i & 1) != 0) {
            membershipDiscountSectionDisplayModel = membershipDisplayModel.discountSectionDisplayModel;
        }
        if ((i & 2) != 0) {
            membershipEntitlementSectionDisplayModel = membershipDisplayModel.entitlementDisplayModel;
        }
        return membershipDisplayModel.copy(membershipDiscountSectionDisplayModel, membershipEntitlementSectionDisplayModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MembershipDiscountSectionDisplayModel getDiscountSectionDisplayModel() {
        return this.discountSectionDisplayModel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MembershipEntitlementSectionDisplayModel getEntitlementDisplayModel() {
        return this.entitlementDisplayModel;
    }

    public final MembershipDisplayModel copy(MembershipDiscountSectionDisplayModel discountSectionDisplayModel, MembershipEntitlementSectionDisplayModel entitlementDisplayModel) {
        Intrinsics.checkNotNullParameter(discountSectionDisplayModel, "discountSectionDisplayModel");
        Intrinsics.checkNotNullParameter(entitlementDisplayModel, "entitlementDisplayModel");
        return new MembershipDisplayModel(discountSectionDisplayModel, entitlementDisplayModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MembershipDisplayModel)) {
            return false;
        }
        MembershipDisplayModel membershipDisplayModel = (MembershipDisplayModel) other;
        return Intrinsics.areEqual(this.discountSectionDisplayModel, membershipDisplayModel.discountSectionDisplayModel) && Intrinsics.areEqual(this.entitlementDisplayModel, membershipDisplayModel.entitlementDisplayModel);
    }

    public final MembershipDiscountSectionDisplayModel getDiscountSectionDisplayModel() {
        return this.discountSectionDisplayModel;
    }

    public final MembershipEntitlementSectionDisplayModel getEntitlementDisplayModel() {
        return this.entitlementDisplayModel;
    }

    public int hashCode() {
        return (this.discountSectionDisplayModel.hashCode() * 31) + this.entitlementDisplayModel.hashCode();
    }

    public String toString() {
        return "MembershipDisplayModel(discountSectionDisplayModel=" + this.discountSectionDisplayModel + ", entitlementDisplayModel=" + this.entitlementDisplayModel + ")";
    }
}
