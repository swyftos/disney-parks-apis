package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Membership", "Voucher", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType$Membership;", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType$Voucher;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class ApplyOfferType {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType$Membership;", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType;", MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "copy", "(Ljava/lang/Boolean;)Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType$Membership;", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Membership extends ApplyOfferType {
        public static final int $stable = 0;
        private final Boolean isAppliedEntitlement;

        /* JADX WARN: Illegal instructions before constructor call */
        public Membership() {
            Boolean bool = null;
            this(bool, 1, bool);
        }

        public static /* synthetic */ Membership copy$default(Membership membership, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = membership.isAppliedEntitlement;
            }
            return membership.copy(bool);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getIsAppliedEntitlement() {
            return this.isAppliedEntitlement;
        }

        public final Membership copy(Boolean isAppliedEntitlement) {
            return new Membership(isAppliedEntitlement);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Membership) && Intrinsics.areEqual(this.isAppliedEntitlement, ((Membership) other).isAppliedEntitlement);
        }

        public int hashCode() {
            Boolean bool = this.isAppliedEntitlement;
            if (bool == null) {
                return 0;
            }
            return bool.hashCode();
        }

        public final Boolean isAppliedEntitlement() {
            return this.isAppliedEntitlement;
        }

        public String toString() {
            return "Membership(isAppliedEntitlement=" + this.isAppliedEntitlement + ")";
        }

        public Membership(Boolean bool) {
            super(null);
            this.isAppliedEntitlement = bool;
        }

        public /* synthetic */ Membership(Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bool);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType$Voucher;", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Voucher extends ApplyOfferType {
        public static final int $stable = 0;
        public static final Voucher INSTANCE = new Voucher();

        private Voucher() {
            super(null);
        }
    }

    public /* synthetic */ ApplyOfferType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ApplyOfferType() {
    }
}
