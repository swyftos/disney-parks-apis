package com.disney.commerce.hkdlcommercelib.features.productdetail;

import android.os.Bundle;
import androidx.lifecycle.b1;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class ProductDetailFragmentArgs implements androidx.navigation.y {
    private final HashMap arguments;

    public static ProductDetailFragmentArgs fromBundle(Bundle bundle) {
        ProductDetailFragmentArgs productDetailFragmentArgs = new ProductDetailFragmentArgs();
        bundle.setClassLoader(ProductDetailFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("productID")) {
            throw new IllegalArgumentException("Required argument \"productID\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("productID");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"productID\" is marked as non-null but was passed a null value.");
        }
        productDetailFragmentArgs.arguments.put("productID", string);
        if (!bundle.containsKey("isDirectEntry")) {
            throw new IllegalArgumentException("Required argument \"isDirectEntry\" is missing and does not have an android:defaultValue");
        }
        productDetailFragmentArgs.arguments.put("isDirectEntry", Boolean.valueOf(bundle.getBoolean("isDirectEntry")));
        if (!bundle.containsKey("listingsId")) {
            throw new IllegalArgumentException("Required argument \"listingsId\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("listingsId");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
        }
        productDetailFragmentArgs.arguments.put("listingsId", string2);
        if (!bundle.containsKey("basketIds")) {
            throw new IllegalArgumentException("Required argument \"basketIds\" is missing and does not have an android:defaultValue");
        }
        String string3 = bundle.getString("basketIds");
        if (string3 == null) {
            throw new IllegalArgumentException("Argument \"basketIds\" is marked as non-null but was passed a null value.");
        }
        productDetailFragmentArgs.arguments.put("basketIds", string3);
        return productDetailFragmentArgs;
    }

    public static ProductDetailFragmentArgs fromSavedStateHandle(b1 b1Var) {
        ProductDetailFragmentArgs productDetailFragmentArgs = new ProductDetailFragmentArgs();
        if (!b1Var.a("productID")) {
            throw new IllegalArgumentException("Required argument \"productID\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b("productID");
        if (str == null) {
            throw new IllegalArgumentException("Argument \"productID\" is marked as non-null but was passed a null value.");
        }
        productDetailFragmentArgs.arguments.put("productID", str);
        if (!b1Var.a("isDirectEntry")) {
            throw new IllegalArgumentException("Required argument \"isDirectEntry\" is missing and does not have an android:defaultValue");
        }
        Boolean bool = (Boolean) b1Var.b("isDirectEntry");
        bool.booleanValue();
        productDetailFragmentArgs.arguments.put("isDirectEntry", bool);
        if (!b1Var.a("listingsId")) {
            throw new IllegalArgumentException("Required argument \"listingsId\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) b1Var.b("listingsId");
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
        }
        productDetailFragmentArgs.arguments.put("listingsId", str2);
        if (!b1Var.a("basketIds")) {
            throw new IllegalArgumentException("Required argument \"basketIds\" is missing and does not have an android:defaultValue");
        }
        String str3 = (String) b1Var.b("basketIds");
        if (str3 == null) {
            throw new IllegalArgumentException("Argument \"basketIds\" is marked as non-null but was passed a null value.");
        }
        productDetailFragmentArgs.arguments.put("basketIds", str3);
        return productDetailFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ProductDetailFragmentArgs productDetailFragmentArgs = (ProductDetailFragmentArgs) obj;
        if (this.arguments.containsKey("productID") != productDetailFragmentArgs.arguments.containsKey("productID")) {
            return false;
        }
        if (getProductID() == null ? productDetailFragmentArgs.getProductID() != null : !getProductID().equals(productDetailFragmentArgs.getProductID())) {
            return false;
        }
        if (this.arguments.containsKey("isDirectEntry") != productDetailFragmentArgs.arguments.containsKey("isDirectEntry") || getIsDirectEntry() != productDetailFragmentArgs.getIsDirectEntry() || this.arguments.containsKey("listingsId") != productDetailFragmentArgs.arguments.containsKey("listingsId")) {
            return false;
        }
        if (getListingsId() == null ? productDetailFragmentArgs.getListingsId() != null : !getListingsId().equals(productDetailFragmentArgs.getListingsId())) {
            return false;
        }
        if (this.arguments.containsKey("basketIds") != productDetailFragmentArgs.arguments.containsKey("basketIds")) {
            return false;
        }
        return getBasketIds() == null ? productDetailFragmentArgs.getBasketIds() == null : getBasketIds().equals(productDetailFragmentArgs.getBasketIds());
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
        return (((((((getProductID() != null ? getProductID().hashCode() : 0) + 31) * 31) + (getIsDirectEntry() ? 1 : 0)) * 31) + (getListingsId() != null ? getListingsId().hashCode() : 0)) * 31) + (getBasketIds() != null ? getBasketIds().hashCode() : 0);
    }

    public Bundle toBundle() {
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

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("productID")) {
            b1Var.d("productID", (String) this.arguments.get("productID"));
        }
        if (this.arguments.containsKey("isDirectEntry")) {
            Boolean bool = (Boolean) this.arguments.get("isDirectEntry");
            bool.booleanValue();
            b1Var.d("isDirectEntry", bool);
        }
        if (this.arguments.containsKey("listingsId")) {
            b1Var.d("listingsId", (String) this.arguments.get("listingsId"));
        }
        if (this.arguments.containsKey("basketIds")) {
            b1Var.d("basketIds", (String) this.arguments.get("basketIds"));
        }
        return b1Var;
    }

    public String toString() {
        return "ProductDetailFragmentArgs{productID=" + getProductID() + ", isDirectEntry=" + getIsDirectEntry() + ", listingsId=" + getListingsId() + ", basketIds=" + getBasketIds() + "}";
    }

    private ProductDetailFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(ProductDetailFragmentArgs productDetailFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(productDetailFragmentArgs.arguments);
        }

        public ProductDetailFragmentArgs build() {
            return new ProductDetailFragmentArgs(this.arguments);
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

        public Builder setBasketIds(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"basketIds\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("basketIds", str);
            return this;
        }

        public Builder setIsDirectEntry(boolean z) {
            this.arguments.put("isDirectEntry", Boolean.valueOf(z));
            return this;
        }

        public Builder setListingsId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("listingsId", str);
            return this;
        }

        public Builder setProductID(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"productID\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("productID", str);
            return this;
        }

        public Builder(String str, boolean z, String str2, String str3) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str != null) {
                map.put("productID", str);
                map.put("isDirectEntry", Boolean.valueOf(z));
                if (str2 != null) {
                    map.put("listingsId", str2);
                    if (str3 != null) {
                        map.put("basketIds", str3);
                        return;
                    }
                    throw new IllegalArgumentException("Argument \"basketIds\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Argument \"productID\" is marked as non-null but was passed a null value.");
        }
    }

    private ProductDetailFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
