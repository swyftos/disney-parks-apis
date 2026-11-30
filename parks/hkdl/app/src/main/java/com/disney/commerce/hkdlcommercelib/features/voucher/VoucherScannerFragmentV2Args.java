package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class VoucherScannerFragmentV2Args implements androidx.navigation.y {
    private final HashMap arguments;

    public static VoucherScannerFragmentV2Args fromBundle(Bundle bundle) {
        VoucherScannerFragmentV2Args voucherScannerFragmentV2Args = new VoucherScannerFragmentV2Args();
        bundle.setClassLoader(VoucherScannerFragmentV2Args.class.getClassLoader());
        if (!bundle.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
            throw new IllegalArgumentException("Required argument \"listingId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        if (string == null) {
            throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
        }
        voucherScannerFragmentV2Args.arguments.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, string);
        if (!bundle.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
            throw new IllegalArgumentException("Required argument \"entryPoint\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
        }
        voucherScannerFragmentV2Args.arguments.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, string2);
        return voucherScannerFragmentV2Args;
    }

    public static VoucherScannerFragmentV2Args fromSavedStateHandle(androidx.lifecycle.b1 b1Var) {
        VoucherScannerFragmentV2Args voucherScannerFragmentV2Args = new VoucherScannerFragmentV2Args();
        if (!b1Var.a(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
            throw new IllegalArgumentException("Required argument \"listingId\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        if (str == null) {
            throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
        }
        voucherScannerFragmentV2Args.arguments.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
        if (!b1Var.a(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
            throw new IllegalArgumentException("Required argument \"entryPoint\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) b1Var.b(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
        }
        voucherScannerFragmentV2Args.arguments.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, str2);
        return voucherScannerFragmentV2Args;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VoucherScannerFragmentV2Args voucherScannerFragmentV2Args = (VoucherScannerFragmentV2Args) obj;
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID) != voucherScannerFragmentV2Args.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
            return false;
        }
        if (getListingId() == null ? voucherScannerFragmentV2Args.getListingId() != null : !getListingId().equals(voucherScannerFragmentV2Args.getListingId())) {
            return false;
        }
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT) != voucherScannerFragmentV2Args.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
            return false;
        }
        return getEntryPoint() == null ? voucherScannerFragmentV2Args.getEntryPoint() == null : getEntryPoint().equals(voucherScannerFragmentV2Args.getEntryPoint());
    }

    public String getEntryPoint() {
        return (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
    }

    public String getListingId() {
        return (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
    }

    public int hashCode() {
        return (((getListingId() != null ? getListingId().hashCode() : 0) + 31) * 31) + (getEntryPoint() != null ? getEntryPoint().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
            bundle.putString(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID));
        }
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
            bundle.putString(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT));
        }
        return bundle;
    }

    public androidx.lifecycle.b1 toSavedStateHandle() {
        androidx.lifecycle.b1 b1Var = new androidx.lifecycle.b1();
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID)) {
            b1Var.d(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID));
        }
        if (this.arguments.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
            b1Var.d(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT));
        }
        return b1Var;
    }

    public String toString() {
        return "VoucherScannerFragmentV2Args{listingId=" + getListingId() + ", entryPoint=" + getEntryPoint() + "}";
    }

    private VoucherScannerFragmentV2Args() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(VoucherScannerFragmentV2Args voucherScannerFragmentV2Args) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(voucherScannerFragmentV2Args.arguments);
        }

        public VoucherScannerFragmentV2Args build() {
            return new VoucherScannerFragmentV2Args(this.arguments);
        }

        public String getEntryPoint() {
            return (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        }

        public String getListingId() {
            return (String) this.arguments.get(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        }

        public Builder setEntryPoint(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, str);
            return this;
        }

        public Builder setListingId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
            return this;
        }

        public Builder(String str, String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str != null) {
                map.put(VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, str);
                if (str2 != null) {
                    map.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, str2);
                    return;
                }
                throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Argument \"listingId\" is marked as non-null but was passed a null value.");
        }
    }

    private VoucherScannerFragmentV2Args(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
