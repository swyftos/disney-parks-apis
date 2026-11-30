package com.disney.commerce.hkdlcommercelib.features.checkout;

import android.os.Bundle;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipFragment;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class CheckoutFragmentDirections {

    public static class ActionCheckoutFragmentToCameraTicketFragment implements androidx.navigation.m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionCheckoutFragmentToCameraTicketFragment actionCheckoutFragmentToCameraTicketFragment = (ActionCheckoutFragmentToCameraTicketFragment) obj;
            if (this.arguments.containsKey("scannerRegex") != actionCheckoutFragmentToCameraTicketFragment.arguments.containsKey("scannerRegex")) {
                return false;
            }
            if (getScannerRegex() == null ? actionCheckoutFragmentToCameraTicketFragment.getScannerRegex() != null : !getScannerRegex().equals(actionCheckoutFragmentToCameraTicketFragment.getScannerRegex())) {
                return false;
            }
            if (this.arguments.containsKey("manualInputRegex") != actionCheckoutFragmentToCameraTicketFragment.arguments.containsKey("manualInputRegex")) {
                return false;
            }
            if (getManualInputRegex() == null ? actionCheckoutFragmentToCameraTicketFragment.getManualInputRegex() != null : !getManualInputRegex().equals(actionCheckoutFragmentToCameraTicketFragment.getManualInputRegex())) {
                return false;
            }
            if (this.arguments.containsKey("poiLocationConfigUrl") != actionCheckoutFragmentToCameraTicketFragment.arguments.containsKey("poiLocationConfigUrl")) {
                return false;
            }
            if (getPoiLocationConfigUrl() == null ? actionCheckoutFragmentToCameraTicketFragment.getPoiLocationConfigUrl() == null : getPoiLocationConfigUrl().equals(actionCheckoutFragmentToCameraTicketFragment.getPoiLocationConfigUrl())) {
                return getActionId() == actionCheckoutFragmentToCameraTicketFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_CheckoutFragment_to_cameraTicketFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("scannerRegex")) {
                bundle.putString("scannerRegex", (String) this.arguments.get("scannerRegex"));
            }
            if (this.arguments.containsKey("manualInputRegex")) {
                bundle.putString("manualInputRegex", (String) this.arguments.get("manualInputRegex"));
            }
            if (this.arguments.containsKey("poiLocationConfigUrl")) {
                bundle.putString("poiLocationConfigUrl", (String) this.arguments.get("poiLocationConfigUrl"));
            }
            return bundle;
        }

        public String getManualInputRegex() {
            return (String) this.arguments.get("manualInputRegex");
        }

        public String getPoiLocationConfigUrl() {
            return (String) this.arguments.get("poiLocationConfigUrl");
        }

        public String getScannerRegex() {
            return (String) this.arguments.get("scannerRegex");
        }

        public int hashCode() {
            return (((((((getScannerRegex() != null ? getScannerRegex().hashCode() : 0) + 31) * 31) + (getManualInputRegex() != null ? getManualInputRegex().hashCode() : 0)) * 31) + (getPoiLocationConfigUrl() != null ? getPoiLocationConfigUrl().hashCode() : 0)) * 31) + getActionId();
        }

        public ActionCheckoutFragmentToCameraTicketFragment setManualInputRegex(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"manualInputRegex\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("manualInputRegex", str);
            return this;
        }

        public ActionCheckoutFragmentToCameraTicketFragment setPoiLocationConfigUrl(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"poiLocationConfigUrl\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("poiLocationConfigUrl", str);
            return this;
        }

        public ActionCheckoutFragmentToCameraTicketFragment setScannerRegex(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"scannerRegex\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("scannerRegex", str);
            return this;
        }

        public String toString() {
            return "ActionCheckoutFragmentToCameraTicketFragment(actionId=" + getActionId() + "){scannerRegex=" + getScannerRegex() + ", manualInputRegex=" + getManualInputRegex() + ", poiLocationConfigUrl=" + getPoiLocationConfigUrl() + "}";
        }

        private ActionCheckoutFragmentToCameraTicketFragment(String str, String str2, String str3) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"scannerRegex\" is marked as non-null but was passed a null value.");
            }
            map.put("scannerRegex", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"manualInputRegex\" is marked as non-null but was passed a null value.");
            }
            map.put("manualInputRegex", str2);
            if (str3 == null) {
                throw new IllegalArgumentException("Argument \"poiLocationConfigUrl\" is marked as non-null but was passed a null value.");
            }
            map.put("poiLocationConfigUrl", str3);
        }
    }

    public static class ActionCheckoutFragmentToMembershipFragment implements androidx.navigation.m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionCheckoutFragmentToMembershipFragment actionCheckoutFragmentToMembershipFragment = (ActionCheckoutFragmentToMembershipFragment) obj;
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID) != actionCheckoutFragmentToMembershipFragment.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
                return false;
            }
            if (getListingId() == null ? actionCheckoutFragmentToMembershipFragment.getListingId() == null : getListingId().equals(actionCheckoutFragmentToMembershipFragment.getListingId())) {
                return this.arguments.containsKey(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT) == actionCheckoutFragmentToMembershipFragment.arguments.containsKey(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT) && getIsAppliedEntitlement() == actionCheckoutFragmentToMembershipFragment.getIsAppliedEntitlement() && getActionId() == actionCheckoutFragmentToMembershipFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_CheckoutFragment_to_membershipFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
                bundle.putString(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID));
            }
            if (this.arguments.containsKey(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT)) {
                bundle.putBoolean(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT, ((Boolean) this.arguments.get(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT)).booleanValue());
            }
            return bundle;
        }

        public boolean getIsAppliedEntitlement() {
            return ((Boolean) this.arguments.get(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT)).booleanValue();
        }

        public String getListingId() {
            return (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        }

        public int hashCode() {
            return (((((getListingId() != null ? getListingId().hashCode() : 0) + 31) * 31) + (getIsAppliedEntitlement() ? 1 : 0)) * 31) + getActionId();
        }

        public ActionCheckoutFragmentToMembershipFragment setIsAppliedEntitlement(boolean z) {
            this.arguments.put(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT, Boolean.valueOf(z));
            return this;
        }

        public ActionCheckoutFragmentToMembershipFragment setListingId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
            return this;
        }

        public String toString() {
            return "ActionCheckoutFragmentToMembershipFragment(actionId=" + getActionId() + "){listingId=" + getListingId() + ", isAppliedEntitlement=" + getIsAppliedEntitlement() + "}";
        }

        private ActionCheckoutFragmentToMembershipFragment(String str, boolean z) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
            }
            map.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
            map.put(MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT, Boolean.valueOf(z));
        }
    }

    public static class ActionCheckoutFragmentToProductDetailFragment implements androidx.navigation.m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionCheckoutFragmentToProductDetailFragment actionCheckoutFragmentToProductDetailFragment = (ActionCheckoutFragmentToProductDetailFragment) obj;
            if (this.arguments.containsKey("productID") != actionCheckoutFragmentToProductDetailFragment.arguments.containsKey("productID")) {
                return false;
            }
            if (getProductID() == null ? actionCheckoutFragmentToProductDetailFragment.getProductID() != null : !getProductID().equals(actionCheckoutFragmentToProductDetailFragment.getProductID())) {
                return false;
            }
            if (this.arguments.containsKey("isDirectEntry") != actionCheckoutFragmentToProductDetailFragment.arguments.containsKey("isDirectEntry") || getIsDirectEntry() != actionCheckoutFragmentToProductDetailFragment.getIsDirectEntry() || this.arguments.containsKey("listingsId") != actionCheckoutFragmentToProductDetailFragment.arguments.containsKey("listingsId")) {
                return false;
            }
            if (getListingsId() == null ? actionCheckoutFragmentToProductDetailFragment.getListingsId() != null : !getListingsId().equals(actionCheckoutFragmentToProductDetailFragment.getListingsId())) {
                return false;
            }
            if (this.arguments.containsKey("basketIds") != actionCheckoutFragmentToProductDetailFragment.arguments.containsKey("basketIds")) {
                return false;
            }
            if (getBasketIds() == null ? actionCheckoutFragmentToProductDetailFragment.getBasketIds() == null : getBasketIds().equals(actionCheckoutFragmentToProductDetailFragment.getBasketIds())) {
                return getActionId() == actionCheckoutFragmentToProductDetailFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_CheckoutFragment_to_productDetailFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("productID")) {
                bundle.putString("productID", (String) this.arguments.get("productID"));
            }
            if (this.arguments.containsKey("isDirectEntry")) {
                bundle.putBoolean("isDirectEntry", ((Boolean) this.arguments.get("isDirectEntry")).booleanValue());
            }
            if (this.arguments.containsKey("listingsId")) {
                bundle.putString("listingsId", (String) this.arguments.get("listingsId"));
            }
            if (this.arguments.containsKey("basketIds")) {
                bundle.putString("basketIds", (String) this.arguments.get("basketIds"));
            }
            return bundle;
        }

        public String getBasketIds() {
            return (String) this.arguments.get("basketIds");
        }

        public boolean getIsDirectEntry() {
            return ((Boolean) this.arguments.get("isDirectEntry")).booleanValue();
        }

        public String getListingsId() {
            return (String) this.arguments.get("listingsId");
        }

        public String getProductID() {
            return (String) this.arguments.get("productID");
        }

        public int hashCode() {
            return (((((((((getProductID() != null ? getProductID().hashCode() : 0) + 31) * 31) + (getIsDirectEntry() ? 1 : 0)) * 31) + (getListingsId() != null ? getListingsId().hashCode() : 0)) * 31) + (getBasketIds() != null ? getBasketIds().hashCode() : 0)) * 31) + getActionId();
        }

        public ActionCheckoutFragmentToProductDetailFragment setBasketIds(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"basketIds\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("basketIds", str);
            return this;
        }

        public ActionCheckoutFragmentToProductDetailFragment setIsDirectEntry(boolean z) {
            this.arguments.put("isDirectEntry", Boolean.valueOf(z));
            return this;
        }

        public ActionCheckoutFragmentToProductDetailFragment setListingsId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("listingsId", str);
            return this;
        }

        public ActionCheckoutFragmentToProductDetailFragment setProductID(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"productID\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("productID", str);
            return this;
        }

        public String toString() {
            return "ActionCheckoutFragmentToProductDetailFragment(actionId=" + getActionId() + "){productID=" + getProductID() + ", isDirectEntry=" + getIsDirectEntry() + ", listingsId=" + getListingsId() + ", basketIds=" + getBasketIds() + "}";
        }

        private ActionCheckoutFragmentToProductDetailFragment(String str, boolean z, String str2, String str3) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"productID\" is marked as non-null but was passed a null value.");
            }
            map.put("productID", str);
            map.put("isDirectEntry", Boolean.valueOf(z));
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
            }
            map.put("listingsId", str2);
            if (str3 == null) {
                throw new IllegalArgumentException("Argument \"basketIds\" is marked as non-null but was passed a null value.");
            }
            map.put("basketIds", str3);
        }
    }

    public static class ActionCheckoutFragmentToTextIconListFragment implements androidx.navigation.m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionCheckoutFragmentToTextIconListFragment actionCheckoutFragmentToTextIconListFragment = (ActionCheckoutFragmentToTextIconListFragment) obj;
            if (this.arguments.containsKey("listOfTripleTitleNameContent") != actionCheckoutFragmentToTextIconListFragment.arguments.containsKey("listOfTripleTitleNameContent")) {
                return false;
            }
            if (getListOfTripleTitleNameContent() == null ? actionCheckoutFragmentToTextIconListFragment.getListOfTripleTitleNameContent() != null : !getListOfTripleTitleNameContent().equals(actionCheckoutFragmentToTextIconListFragment.getListOfTripleTitleNameContent())) {
                return false;
            }
            if (this.arguments.containsKey("title") != actionCheckoutFragmentToTextIconListFragment.arguments.containsKey("title")) {
                return false;
            }
            if (getTitle() == null ? actionCheckoutFragmentToTextIconListFragment.getTitle() != null : !getTitle().equals(actionCheckoutFragmentToTextIconListFragment.getTitle())) {
                return false;
            }
            if (this.arguments.containsKey("maintenanceDomain") != actionCheckoutFragmentToTextIconListFragment.arguments.containsKey("maintenanceDomain")) {
                return false;
            }
            if (getMaintenanceDomain() == null ? actionCheckoutFragmentToTextIconListFragment.getMaintenanceDomain() == null : getMaintenanceDomain().equals(actionCheckoutFragmentToTextIconListFragment.getMaintenanceDomain())) {
                return getActionId() == actionCheckoutFragmentToTextIconListFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_CheckoutFragment_to_textIconListFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("listOfTripleTitleNameContent")) {
                bundle.putString("listOfTripleTitleNameContent", (String) this.arguments.get("listOfTripleTitleNameContent"));
            }
            if (this.arguments.containsKey("title")) {
                bundle.putString("title", (String) this.arguments.get("title"));
            }
            if (this.arguments.containsKey("maintenanceDomain")) {
                bundle.putString("maintenanceDomain", (String) this.arguments.get("maintenanceDomain"));
            }
            return bundle;
        }

        public String getListOfTripleTitleNameContent() {
            return (String) this.arguments.get("listOfTripleTitleNameContent");
        }

        public String getMaintenanceDomain() {
            return (String) this.arguments.get("maintenanceDomain");
        }

        public String getTitle() {
            return (String) this.arguments.get("title");
        }

        public int hashCode() {
            return (((((((getListOfTripleTitleNameContent() != null ? getListOfTripleTitleNameContent().hashCode() : 0) + 31) * 31) + (getTitle() != null ? getTitle().hashCode() : 0)) * 31) + (getMaintenanceDomain() != null ? getMaintenanceDomain().hashCode() : 0)) * 31) + getActionId();
        }

        public ActionCheckoutFragmentToTextIconListFragment setListOfTripleTitleNameContent(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listOfTripleTitleNameContent\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("listOfTripleTitleNameContent", str);
            return this;
        }

        public ActionCheckoutFragmentToTextIconListFragment setMaintenanceDomain(String str) {
            this.arguments.put("maintenanceDomain", str);
            return this;
        }

        public ActionCheckoutFragmentToTextIconListFragment setTitle(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("title", str);
            return this;
        }

        public String toString() {
            return "ActionCheckoutFragmentToTextIconListFragment(actionId=" + getActionId() + "){listOfTripleTitleNameContent=" + getListOfTripleTitleNameContent() + ", title=" + getTitle() + ", maintenanceDomain=" + getMaintenanceDomain() + "}";
        }

        private ActionCheckoutFragmentToTextIconListFragment(String str, String str2, String str3) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listOfTripleTitleNameContent\" is marked as non-null but was passed a null value.");
            }
            map.put("listOfTripleTitleNameContent", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            map.put("title", str2);
            map.put("maintenanceDomain", str3);
        }
    }

    public static class ActionCheckoutFragmentToTextInstructionFragment implements androidx.navigation.m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionCheckoutFragmentToTextInstructionFragment actionCheckoutFragmentToTextInstructionFragment = (ActionCheckoutFragmentToTextInstructionFragment) obj;
            if (this.arguments.containsKey("title") != actionCheckoutFragmentToTextInstructionFragment.arguments.containsKey("title")) {
                return false;
            }
            if (getTitle() == null ? actionCheckoutFragmentToTextInstructionFragment.getTitle() != null : !getTitle().equals(actionCheckoutFragmentToTextInstructionFragment.getTitle())) {
                return false;
            }
            if (this.arguments.containsKey("contentUrl") != actionCheckoutFragmentToTextInstructionFragment.arguments.containsKey("contentUrl")) {
                return false;
            }
            if (getContentUrl() == null ? actionCheckoutFragmentToTextInstructionFragment.getContentUrl() != null : !getContentUrl().equals(actionCheckoutFragmentToTextInstructionFragment.getContentUrl())) {
                return false;
            }
            if (this.arguments.containsKey("maintenanceDomain") != actionCheckoutFragmentToTextInstructionFragment.arguments.containsKey("maintenanceDomain")) {
                return false;
            }
            if (getMaintenanceDomain() == null ? actionCheckoutFragmentToTextInstructionFragment.getMaintenanceDomain() == null : getMaintenanceDomain().equals(actionCheckoutFragmentToTextInstructionFragment.getMaintenanceDomain())) {
                return getActionId() == actionCheckoutFragmentToTextInstructionFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_CheckoutFragment_to_textInstructionFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("title")) {
                bundle.putString("title", (String) this.arguments.get("title"));
            }
            if (this.arguments.containsKey("contentUrl")) {
                bundle.putString("contentUrl", (String) this.arguments.get("contentUrl"));
            }
            if (this.arguments.containsKey("maintenanceDomain")) {
                bundle.putString("maintenanceDomain", (String) this.arguments.get("maintenanceDomain"));
            }
            return bundle;
        }

        public String getContentUrl() {
            return (String) this.arguments.get("contentUrl");
        }

        public String getMaintenanceDomain() {
            return (String) this.arguments.get("maintenanceDomain");
        }

        public String getTitle() {
            return (String) this.arguments.get("title");
        }

        public int hashCode() {
            return (((((((getTitle() != null ? getTitle().hashCode() : 0) + 31) * 31) + (getContentUrl() != null ? getContentUrl().hashCode() : 0)) * 31) + (getMaintenanceDomain() != null ? getMaintenanceDomain().hashCode() : 0)) * 31) + getActionId();
        }

        public ActionCheckoutFragmentToTextInstructionFragment setContentUrl(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"contentUrl\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("contentUrl", str);
            return this;
        }

        public ActionCheckoutFragmentToTextInstructionFragment setMaintenanceDomain(String str) {
            this.arguments.put("maintenanceDomain", str);
            return this;
        }

        public ActionCheckoutFragmentToTextInstructionFragment setTitle(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("title", str);
            return this;
        }

        public String toString() {
            return "ActionCheckoutFragmentToTextInstructionFragment(actionId=" + getActionId() + "){title=" + getTitle() + ", contentUrl=" + getContentUrl() + ", maintenanceDomain=" + getMaintenanceDomain() + "}";
        }

        private ActionCheckoutFragmentToTextInstructionFragment(String str, String str2, String str3) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            map.put("title", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"contentUrl\" is marked as non-null but was passed a null value.");
            }
            map.put("contentUrl", str2);
            map.put("maintenanceDomain", str3);
        }
    }

    public static class ActionCheckoutFragmentToVoucherFragmentV2 implements androidx.navigation.m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionCheckoutFragmentToVoucherFragmentV2 actionCheckoutFragmentToVoucherFragmentV2 = (ActionCheckoutFragmentToVoucherFragmentV2) obj;
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID) != actionCheckoutFragmentToVoucherFragmentV2.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
                return false;
            }
            if (getListingId() == null ? actionCheckoutFragmentToVoucherFragmentV2.getListingId() != null : !getListingId().equals(actionCheckoutFragmentToVoucherFragmentV2.getListingId())) {
                return false;
            }
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE) != actionCheckoutFragmentToVoucherFragmentV2.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE)) {
                return false;
            }
            if (getScanCode() == null ? actionCheckoutFragmentToVoucherFragmentV2.getScanCode() != null : !getScanCode().equals(actionCheckoutFragmentToVoucherFragmentV2.getScanCode())) {
                return false;
            }
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT) != actionCheckoutFragmentToVoucherFragmentV2.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
                return false;
            }
            if (getEntryPoint() == null ? actionCheckoutFragmentToVoucherFragmentV2.getEntryPoint() == null : getEntryPoint().equals(actionCheckoutFragmentToVoucherFragmentV2.getEntryPoint())) {
                return this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL) == actionCheckoutFragmentToVoucherFragmentV2.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL) && getIsManual() == actionCheckoutFragmentToVoucherFragmentV2.getIsManual() && getActionId() == actionCheckoutFragmentToVoucherFragmentV2.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_CheckoutFragment_to_voucherFragmentV2;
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

        public ActionCheckoutFragmentToVoucherFragmentV2 setEntryPoint(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, str);
            return this;
        }

        public ActionCheckoutFragmentToVoucherFragmentV2 setIsManual(boolean z) {
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL, Boolean.valueOf(z));
            return this;
        }

        public ActionCheckoutFragmentToVoucherFragmentV2 setListingId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
            return this;
        }

        public ActionCheckoutFragmentToVoucherFragmentV2 setScanCode(String str) {
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE, str);
            return this;
        }

        public String toString() {
            return "ActionCheckoutFragmentToVoucherFragmentV2(actionId=" + getActionId() + "){listingId=" + getListingId() + ", scanCode=" + getScanCode() + ", entryPoint=" + getEntryPoint() + ", isManual=" + getIsManual() + "}";
        }

        private ActionCheckoutFragmentToVoucherFragmentV2(String str, String str2, String str3, boolean z) {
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

    public static class ActionCheckoutFragmentToVoucherScanFragmentV2 implements androidx.navigation.m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionCheckoutFragmentToVoucherScanFragmentV2 actionCheckoutFragmentToVoucherScanFragmentV2 = (ActionCheckoutFragmentToVoucherScanFragmentV2) obj;
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID) != actionCheckoutFragmentToVoucherScanFragmentV2.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
                return false;
            }
            if (getListingId() == null ? actionCheckoutFragmentToVoucherScanFragmentV2.getListingId() != null : !getListingId().equals(actionCheckoutFragmentToVoucherScanFragmentV2.getListingId())) {
                return false;
            }
            if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT) != actionCheckoutFragmentToVoucherScanFragmentV2.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
                return false;
            }
            if (getEntryPoint() == null ? actionCheckoutFragmentToVoucherScanFragmentV2.getEntryPoint() == null : getEntryPoint().equals(actionCheckoutFragmentToVoucherScanFragmentV2.getEntryPoint())) {
                return getActionId() == actionCheckoutFragmentToVoucherScanFragmentV2.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_CheckoutFragment_to_voucherScanFragmentV2;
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

        public ActionCheckoutFragmentToVoucherScanFragmentV2 setEntryPoint(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, str);
            return this;
        }

        public ActionCheckoutFragmentToVoucherScanFragmentV2 setListingId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
            return this;
        }

        public String toString() {
            return "ActionCheckoutFragmentToVoucherScanFragmentV2(actionId=" + getActionId() + "){listingId=" + getListingId() + ", entryPoint=" + getEntryPoint() + "}";
        }

        private ActionCheckoutFragmentToVoucherScanFragmentV2(String str, String str2) {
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

    private CheckoutFragmentDirections() {
    }

    public static ActionCheckoutFragmentToCameraTicketFragment actionCheckoutFragmentToCameraTicketFragment(String str, String str2, String str3) {
        return new ActionCheckoutFragmentToCameraTicketFragment(str, str2, str3);
    }

    public static ActionCheckoutFragmentToMembershipFragment actionCheckoutFragmentToMembershipFragment(String str, boolean z) {
        return new ActionCheckoutFragmentToMembershipFragment(str, z);
    }

    public static ActionCheckoutFragmentToProductDetailFragment actionCheckoutFragmentToProductDetailFragment(String str, boolean z, String str2, String str3) {
        return new ActionCheckoutFragmentToProductDetailFragment(str, z, str2, str3);
    }

    public static ActionCheckoutFragmentToTextIconListFragment actionCheckoutFragmentToTextIconListFragment(String str, String str2, String str3) {
        return new ActionCheckoutFragmentToTextIconListFragment(str, str2, str3);
    }

    public static ActionCheckoutFragmentToTextInstructionFragment actionCheckoutFragmentToTextInstructionFragment(String str, String str2, String str3) {
        return new ActionCheckoutFragmentToTextInstructionFragment(str, str2, str3);
    }

    public static ActionCheckoutFragmentToVoucherFragmentV2 actionCheckoutFragmentToVoucherFragmentV2(String str, String str2, String str3, boolean z) {
        return new ActionCheckoutFragmentToVoucherFragmentV2(str, str2, str3, z);
    }

    public static ActionCheckoutFragmentToVoucherScanFragmentV2 actionCheckoutFragmentToVoucherScanFragmentV2(String str, String str2) {
        return new ActionCheckoutFragmentToVoucherScanFragmentV2(str, str2);
    }
}
