package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import android.os.Bundle;
import androidx.lifecycle.b1;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class MembershipFragmentArgs implements androidx.navigation.y {
    private final HashMap arguments;

    public static MembershipFragmentArgs fromBundle(Bundle bundle) {
        MembershipFragmentArgs membershipFragmentArgs = new MembershipFragmentArgs();
        bundle.setClassLoader(MembershipFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
            throw new IllegalArgumentException("Required argument \"listingId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        if (string == null) {
            throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
        }
        membershipFragmentArgs.arguments.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, string);
        if (!bundle.containsKey(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT)) {
            throw new IllegalArgumentException("Required argument \"isAppliedEntitlement\" is missing and does not have an android:defaultValue");
        }
        membershipFragmentArgs.arguments.put(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT, Boolean.valueOf(bundle.getBoolean(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT)));
        return membershipFragmentArgs;
    }

    public static MembershipFragmentArgs fromSavedStateHandle(b1 b1Var) {
        MembershipFragmentArgs membershipFragmentArgs = new MembershipFragmentArgs();
        if (!b1Var.a(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
            throw new IllegalArgumentException("Required argument \"listingId\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        if (str == null) {
            throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
        }
        membershipFragmentArgs.arguments.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
        if (!b1Var.a(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT)) {
            throw new IllegalArgumentException("Required argument \"isAppliedEntitlement\" is missing and does not have an android:defaultValue");
        }
        Boolean bool = (Boolean) b1Var.b(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT);
        bool.booleanValue();
        membershipFragmentArgs.arguments.put(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT, bool);
        return membershipFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MembershipFragmentArgs membershipFragmentArgs = (MembershipFragmentArgs) obj;
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID) != membershipFragmentArgs.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
            return false;
        }
        if (getListingId() == null ? membershipFragmentArgs.getListingId() == null : getListingId().equals(membershipFragmentArgs.getListingId())) {
            return this.arguments.containsKey(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT) == membershipFragmentArgs.arguments.containsKey(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT) && getIsAppliedEntitlement() == membershipFragmentArgs.getIsAppliedEntitlement();
        }
        return false;
    }

    public boolean getIsAppliedEntitlement() {
        return ((Boolean) this.arguments.get(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT)).booleanValue();
    }

    public String getListingId() {
        return (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
    }

    public int hashCode() {
        return (((getListingId() != null ? getListingId().hashCode() : 0) + 31) * 31) + (getIsAppliedEntitlement() ? 1 : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
            bundle.putString(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID));
        }
        if (this.arguments.containsKey(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT)) {
            bundle.putBoolean(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT, ((Boolean) this.arguments.get(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT)).booleanValue());
        }
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
            b1Var.d(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID));
        }
        if (this.arguments.containsKey(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT)) {
            Boolean bool = (Boolean) this.arguments.get(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT);
            bool.booleanValue();
            b1Var.d(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT, bool);
        }
        return b1Var;
    }

    public String toString() {
        return "MembershipFragmentArgs{listingId=" + getListingId() + ", isAppliedEntitlement=" + getIsAppliedEntitlement() + "}";
    }

    private MembershipFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(MembershipFragmentArgs membershipFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(membershipFragmentArgs.arguments);
        }

        public MembershipFragmentArgs build() {
            return new MembershipFragmentArgs(this.arguments);
        }

        public boolean getIsAppliedEntitlement() {
            return ((Boolean) this.arguments.get(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT)).booleanValue();
        }

        public String getListingId() {
            return (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        }

        public Builder setIsAppliedEntitlement(boolean z) {
            this.arguments.put(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT, Boolean.valueOf(z));
            return this;
        }

        public Builder setListingId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
            return this;
        }

        public Builder(String str, boolean z) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str != null) {
                map.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
                map.put(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT, Boolean.valueOf(z));
                return;
            }
            throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
        }
    }

    private MembershipFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
