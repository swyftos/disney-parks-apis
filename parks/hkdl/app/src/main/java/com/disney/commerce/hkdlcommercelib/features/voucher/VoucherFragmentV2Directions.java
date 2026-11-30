package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.os.Bundle;
import com.disney.commerce.hkdlcommercelib.R;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class VoucherFragmentV2Directions {

    public static class ActionVoucherFragmentV2ToVoucherScanFragmentV2 implements androidx.navigation.m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionVoucherFragmentV2ToVoucherScanFragmentV2 actionVoucherFragmentV2ToVoucherScanFragmentV2 = (ActionVoucherFragmentV2ToVoucherScanFragmentV2) obj;
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID) != actionVoucherFragmentV2ToVoucherScanFragmentV2.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
                return false;
            }
            if (getListingId() == null ? actionVoucherFragmentV2ToVoucherScanFragmentV2.getListingId() != null : !getListingId().equals(actionVoucherFragmentV2ToVoucherScanFragmentV2.getListingId())) {
                return false;
            }
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT) != actionVoucherFragmentV2ToVoucherScanFragmentV2.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
                return false;
            }
            if (getEntryPoint() == null ? actionVoucherFragmentV2ToVoucherScanFragmentV2.getEntryPoint() == null : getEntryPoint().equals(actionVoucherFragmentV2ToVoucherScanFragmentV2.getEntryPoint())) {
                return getActionId() == actionVoucherFragmentV2ToVoucherScanFragmentV2.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_voucherFragmentV2_to_voucherScanFragmentV2;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
                bundle.putString(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID));
            }
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
                bundle.putString(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT));
            }
            return bundle;
        }

        public String getEntryPoint() {
            return (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        }

        public String getListingId() {
            return (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        }

        public int hashCode() {
            return (((((getListingId() != null ? getListingId().hashCode() : 0) + 31) * 31) + (getEntryPoint() != null ? getEntryPoint().hashCode() : 0)) * 31) + getActionId();
        }

        public ActionVoucherFragmentV2ToVoucherScanFragmentV2 setEntryPoint(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, str);
            return this;
        }

        public ActionVoucherFragmentV2ToVoucherScanFragmentV2 setListingId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
            return this;
        }

        public String toString() {
            return "ActionVoucherFragmentV2ToVoucherScanFragmentV2(actionId=" + getActionId() + "){listingId=" + getListingId() + ", entryPoint=" + getEntryPoint() + "}";
        }

        private ActionVoucherFragmentV2ToVoucherScanFragmentV2(String str, String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
            }
            map.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
            }
            map.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, str2);
        }
    }

    private VoucherFragmentV2Directions() {
    }

    public static ActionVoucherFragmentV2ToVoucherScanFragmentV2 actionVoucherFragmentV2ToVoucherScanFragmentV2(String str, String str2) {
        return new ActionVoucherFragmentV2ToVoucherScanFragmentV2(str, str2);
    }
}
