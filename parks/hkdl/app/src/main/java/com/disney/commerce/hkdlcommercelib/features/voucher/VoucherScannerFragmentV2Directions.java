package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.os.Bundle;
import com.disney.commerce.hkdlcommercelib.R;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class VoucherScannerFragmentV2Directions {

    public static class ActionVoucherScanFragmentV2ToVoucherFragmentV2 implements androidx.navigation.m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionVoucherScanFragmentV2ToVoucherFragmentV2 actionVoucherScanFragmentV2ToVoucherFragmentV2 = (ActionVoucherScanFragmentV2ToVoucherFragmentV2) obj;
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID) != actionVoucherScanFragmentV2ToVoucherFragmentV2.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
                return false;
            }
            if (getListingId() == null ? actionVoucherScanFragmentV2ToVoucherFragmentV2.getListingId() != null : !getListingId().equals(actionVoucherScanFragmentV2ToVoucherFragmentV2.getListingId())) {
                return false;
            }
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE) != actionVoucherScanFragmentV2ToVoucherFragmentV2.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE)) {
                return false;
            }
            if (getScanCode() == null ? actionVoucherScanFragmentV2ToVoucherFragmentV2.getScanCode() != null : !getScanCode().equals(actionVoucherScanFragmentV2ToVoucherFragmentV2.getScanCode())) {
                return false;
            }
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT) != actionVoucherScanFragmentV2ToVoucherFragmentV2.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
                return false;
            }
            if (getEntryPoint() == null ? actionVoucherScanFragmentV2ToVoucherFragmentV2.getEntryPoint() == null : getEntryPoint().equals(actionVoucherScanFragmentV2ToVoucherFragmentV2.getEntryPoint())) {
                return this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL) == actionVoucherScanFragmentV2ToVoucherFragmentV2.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL) && getIsManual() == actionVoucherScanFragmentV2ToVoucherFragmentV2.getIsManual() && getActionId() == actionVoucherScanFragmentV2ToVoucherFragmentV2.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_voucherScanFragmentV2_to_voucherFragmentV2;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
                bundle.putString(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID));
            }
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE)) {
                bundle.putString(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE));
            }
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
                bundle.putString(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT));
            }
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL)) {
                bundle.putBoolean(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL, ((Boolean) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL)).booleanValue());
            }
            return bundle;
        }

        public String getEntryPoint() {
            return (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        }

        public boolean getIsManual() {
            return ((Boolean) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL)).booleanValue();
        }

        public String getListingId() {
            return (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        }

        public String getScanCode() {
            return (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE);
        }

        public int hashCode() {
            return (((((((((getListingId() != null ? getListingId().hashCode() : 0) + 31) * 31) + (getScanCode() != null ? getScanCode().hashCode() : 0)) * 31) + (getEntryPoint() != null ? getEntryPoint().hashCode() : 0)) * 31) + (getIsManual() ? 1 : 0)) * 31) + getActionId();
        }

        public ActionVoucherScanFragmentV2ToVoucherFragmentV2 setEntryPoint(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, str);
            return this;
        }

        public ActionVoucherScanFragmentV2ToVoucherFragmentV2 setIsManual(boolean z) {
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL, Boolean.valueOf(z));
            return this;
        }

        public ActionVoucherScanFragmentV2ToVoucherFragmentV2 setListingId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
            return this;
        }

        public ActionVoucherScanFragmentV2ToVoucherFragmentV2 setScanCode(String str) {
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE, str);
            return this;
        }

        public String toString() {
            return "ActionVoucherScanFragmentV2ToVoucherFragmentV2(actionId=" + getActionId() + "){listingId=" + getListingId() + ", scanCode=" + getScanCode() + ", entryPoint=" + getEntryPoint() + ", isManual=" + getIsManual() + "}";
        }

        private ActionVoucherScanFragmentV2ToVoucherFragmentV2(String str, String str2, String str3, boolean z) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
            }
            map.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
            map.put(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE, str2);
            if (str3 == null) {
                throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
            }
            map.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, str3);
            map.put(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL, Boolean.valueOf(z));
        }
    }

    private VoucherScannerFragmentV2Directions() {
    }

    public static ActionVoucherScanFragmentV2ToVoucherFragmentV2 actionVoucherScanFragmentV2ToVoucherFragmentV2(String str, String str2, String str3, boolean z) {
        return new ActionVoucherScanFragmentV2ToVoucherFragmentV2(str, str2, str3, z);
    }
}
