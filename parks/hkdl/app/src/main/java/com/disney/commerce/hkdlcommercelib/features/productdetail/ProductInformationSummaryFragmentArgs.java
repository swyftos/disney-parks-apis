package com.disney.commerce.hkdlcommercelib.features.productdetail;

import android.os.Bundle;
import androidx.lifecycle.b1;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class ProductInformationSummaryFragmentArgs implements androidx.navigation.y {
    private final HashMap arguments;

    public static ProductInformationSummaryFragmentArgs fromBundle(Bundle bundle) {
        ProductInformationSummaryFragmentArgs productInformationSummaryFragmentArgs = new ProductInformationSummaryFragmentArgs();
        bundle.setClassLoader(ProductInformationSummaryFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("containerDisplayModelJsonString")) {
            throw new IllegalArgumentException("Required argument \"containerDisplayModelJsonString\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("containerDisplayModelJsonString");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"containerDisplayModelJsonString\" is marked as non-null but was passed a null value.");
        }
        productInformationSummaryFragmentArgs.arguments.put("containerDisplayModelJsonString", string);
        if (!bundle.containsKey("displayModelListJsonString")) {
            throw new IllegalArgumentException("Required argument \"displayModelListJsonString\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("displayModelListJsonString");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"displayModelListJsonString\" is marked as non-null but was passed a null value.");
        }
        productInformationSummaryFragmentArgs.arguments.put("displayModelListJsonString", string2);
        return productInformationSummaryFragmentArgs;
    }

    public static ProductInformationSummaryFragmentArgs fromSavedStateHandle(b1 b1Var) {
        ProductInformationSummaryFragmentArgs productInformationSummaryFragmentArgs = new ProductInformationSummaryFragmentArgs();
        if (!b1Var.a("containerDisplayModelJsonString")) {
            throw new IllegalArgumentException("Required argument \"containerDisplayModelJsonString\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b("containerDisplayModelJsonString");
        if (str == null) {
            throw new IllegalArgumentException("Argument \"containerDisplayModelJsonString\" is marked as non-null but was passed a null value.");
        }
        productInformationSummaryFragmentArgs.arguments.put("containerDisplayModelJsonString", str);
        if (!b1Var.a("displayModelListJsonString")) {
            throw new IllegalArgumentException("Required argument \"displayModelListJsonString\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) b1Var.b("displayModelListJsonString");
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"displayModelListJsonString\" is marked as non-null but was passed a null value.");
        }
        productInformationSummaryFragmentArgs.arguments.put("displayModelListJsonString", str2);
        return productInformationSummaryFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ProductInformationSummaryFragmentArgs productInformationSummaryFragmentArgs = (ProductInformationSummaryFragmentArgs) obj;
        if (this.arguments.containsKey("containerDisplayModelJsonString") != productInformationSummaryFragmentArgs.arguments.containsKey("containerDisplayModelJsonString")) {
            return false;
        }
        if (getContainerDisplayModelJsonString() == null ? productInformationSummaryFragmentArgs.getContainerDisplayModelJsonString() != null : !getContainerDisplayModelJsonString().equals(productInformationSummaryFragmentArgs.getContainerDisplayModelJsonString())) {
            return false;
        }
        if (this.arguments.containsKey("displayModelListJsonString") != productInformationSummaryFragmentArgs.arguments.containsKey("displayModelListJsonString")) {
            return false;
        }
        return getDisplayModelListJsonString() == null ? productInformationSummaryFragmentArgs.getDisplayModelListJsonString() == null : getDisplayModelListJsonString().equals(productInformationSummaryFragmentArgs.getDisplayModelListJsonString());
    }

    public String getContainerDisplayModelJsonString() {
        return (String) this.arguments.get("containerDisplayModelJsonString");
    }

    public String getDisplayModelListJsonString() {
        return (String) this.arguments.get("displayModelListJsonString");
    }

    public int hashCode() {
        return (((getContainerDisplayModelJsonString() != null ? getContainerDisplayModelJsonString().hashCode() : 0) + 31) * 31) + (getDisplayModelListJsonString() != null ? getDisplayModelListJsonString().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("containerDisplayModelJsonString")) {
            bundle.putString("containerDisplayModelJsonString", (String) this.arguments.get("containerDisplayModelJsonString"));
        }
        if (this.arguments.containsKey("displayModelListJsonString")) {
            bundle.putString("displayModelListJsonString", (String) this.arguments.get("displayModelListJsonString"));
        }
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("containerDisplayModelJsonString")) {
            b1Var.d("containerDisplayModelJsonString", (String) this.arguments.get("containerDisplayModelJsonString"));
        }
        if (this.arguments.containsKey("displayModelListJsonString")) {
            b1Var.d("displayModelListJsonString", (String) this.arguments.get("displayModelListJsonString"));
        }
        return b1Var;
    }

    public String toString() {
        return "ProductInformationSummaryFragmentArgs{containerDisplayModelJsonString=" + getContainerDisplayModelJsonString() + ", displayModelListJsonString=" + getDisplayModelListJsonString() + "}";
    }

    private ProductInformationSummaryFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(ProductInformationSummaryFragmentArgs productInformationSummaryFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(productInformationSummaryFragmentArgs.arguments);
        }

        public ProductInformationSummaryFragmentArgs build() {
            return new ProductInformationSummaryFragmentArgs(this.arguments);
        }

        public String getContainerDisplayModelJsonString() {
            return (String) this.arguments.get("containerDisplayModelJsonString");
        }

        public String getDisplayModelListJsonString() {
            return (String) this.arguments.get("displayModelListJsonString");
        }

        public Builder setContainerDisplayModelJsonString(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"containerDisplayModelJsonString\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("containerDisplayModelJsonString", str);
            return this;
        }

        public Builder setDisplayModelListJsonString(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"displayModelListJsonString\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("displayModelListJsonString", str);
            return this;
        }

        public Builder(String str, String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str != null) {
                map.put("containerDisplayModelJsonString", str);
                if (str2 != null) {
                    map.put("displayModelListJsonString", str2);
                    return;
                }
                throw new IllegalArgumentException("Argument \"displayModelListJsonString\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Argument \"containerDisplayModelJsonString\" is marked as non-null but was passed a null value.");
        }
    }

    private ProductInformationSummaryFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
