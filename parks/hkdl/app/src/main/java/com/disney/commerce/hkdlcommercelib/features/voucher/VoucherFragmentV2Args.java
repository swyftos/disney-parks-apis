package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class VoucherFragmentV2Args implements androidx.navigation.y {
    private final HashMap arguments;

    public static VoucherFragmentV2Args fromBundle(Bundle bundle) {
        VoucherFragmentV2Args voucherFragmentV2Args = new VoucherFragmentV2Args();
        bundle.setClassLoader(VoucherFragmentV2Args.class.getClassLoader());
        if (!bundle.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
            throw new IllegalArgumentException("Required argument \"listingId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        if (string == null) {
            throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
        }
        voucherFragmentV2Args.arguments.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, string);
        if (!bundle.containsKey(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE)) {
            throw new IllegalArgumentException("Required argument \"scanCode\" is missing and does not have an android:defaultValue");
        }
        voucherFragmentV2Args.arguments.put(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE, bundle.getString(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE));
        if (!bundle.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
            throw new IllegalArgumentException("Required argument \"entryPoint\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
        }
        voucherFragmentV2Args.arguments.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, string2);
        if (!bundle.containsKey(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL)) {
            throw new IllegalArgumentException("Required argument \"isManual\" is missing and does not have an android:defaultValue");
        }
        voucherFragmentV2Args.arguments.put(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL, Boolean.valueOf(bundle.getBoolean(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL)));
        return voucherFragmentV2Args;
    }

    public static VoucherFragmentV2Args fromSavedStateHandle(androidx.lifecycle.b1 b1Var) {
        VoucherFragmentV2Args voucherFragmentV2Args = new VoucherFragmentV2Args();
        if (!b1Var.a(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
            throw new IllegalArgumentException("Required argument \"listingId\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        if (str == null) {
            throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
        }
        voucherFragmentV2Args.arguments.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
        if (!b1Var.a(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE)) {
            throw new IllegalArgumentException("Required argument \"scanCode\" is missing and does not have an android:defaultValue");
        }
        voucherFragmentV2Args.arguments.put(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE, (String) b1Var.b(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE));
        if (!b1Var.a(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
            throw new IllegalArgumentException("Required argument \"entryPoint\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) b1Var.b(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
        }
        voucherFragmentV2Args.arguments.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, str2);
        if (!b1Var.a(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL)) {
            throw new IllegalArgumentException("Required argument \"isManual\" is missing and does not have an android:defaultValue");
        }
        Boolean bool = (Boolean) b1Var.b(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL);
        bool.booleanValue();
        voucherFragmentV2Args.arguments.put(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL, bool);
        return voucherFragmentV2Args;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VoucherFragmentV2Args voucherFragmentV2Args = (VoucherFragmentV2Args) obj;
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID) != voucherFragmentV2Args.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
            return false;
        }
        if (getListingId() == null ? voucherFragmentV2Args.getListingId() != null : !getListingId().equals(voucherFragmentV2Args.getListingId())) {
            return false;
        }
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE) != voucherFragmentV2Args.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE)) {
            return false;
        }
        if (getScanCode() == null ? voucherFragmentV2Args.getScanCode() != null : !getScanCode().equals(voucherFragmentV2Args.getScanCode())) {
            return false;
        }
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT) != voucherFragmentV2Args.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
            return false;
        }
        if (getEntryPoint() == null ? voucherFragmentV2Args.getEntryPoint() == null : getEntryPoint().equals(voucherFragmentV2Args.getEntryPoint())) {
            return this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL) == voucherFragmentV2Args.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL) && getIsManual() == voucherFragmentV2Args.getIsManual();
        }
        return false;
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
        return (((((((getListingId() != null ? getListingId().hashCode() : 0) + 31) * 31) + (getScanCode() != null ? getScanCode().hashCode() : 0)) * 31) + (getEntryPoint() != null ? getEntryPoint().hashCode() : 0)) * 31) + (getIsManual() ? 1 : 0);
    }

    public Bundle toBundle() {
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

    public androidx.lifecycle.b1 toSavedStateHandle() {
        androidx.lifecycle.b1 b1Var = new androidx.lifecycle.b1();
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
            b1Var.d(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID));
        }
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE)) {
            b1Var.d(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE));
        }
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
            b1Var.d(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT));
        }
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL)) {
            Boolean bool = (Boolean) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL);
            bool.booleanValue();
            b1Var.d(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL, bool);
        }
        return b1Var;
    }

    public String toString() {
        return "VoucherFragmentV2Args{listingId=" + getListingId() + ", scanCode=" + getScanCode() + ", entryPoint=" + getEntryPoint() + ", isManual=" + getIsManual() + "}";
    }

    private VoucherFragmentV2Args() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(VoucherFragmentV2Args voucherFragmentV2Args) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(voucherFragmentV2Args.arguments);
        }

        public VoucherFragmentV2Args build() {
            return new VoucherFragmentV2Args(this.arguments);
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

        public Builder setEntryPoint(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, str);
            return this;
        }

        public Builder setIsManual(boolean z) {
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL, Boolean.valueOf(z));
            return this;
        }

        public Builder setListingId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
            return this;
        }

        public Builder setScanCode(String str) {
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE, str);
            return this;
        }

        public Builder(String str, String str2, String str3, boolean z) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str != null) {
                map.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
                map.put(VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE, str2);
                if (str3 != null) {
                    map.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, str3);
                    map.put(VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL, Boolean.valueOf(z));
                    return;
                }
                throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
        }
    }

    private VoucherFragmentV2Args(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
