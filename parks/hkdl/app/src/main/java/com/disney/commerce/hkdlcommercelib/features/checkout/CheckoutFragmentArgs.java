package com.disney.commerce.hkdlcommercelib.features.checkout;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class CheckoutFragmentArgs implements androidx.navigation.y {
    private final HashMap arguments;

    public static CheckoutFragmentArgs fromBundle(Bundle bundle) {
        CheckoutFragmentArgs checkoutFragmentArgs = new CheckoutFragmentArgs();
        bundle.setClassLoader(CheckoutFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("listingsId")) {
            throw new IllegalArgumentException("Required argument \"listingsId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("listingsId");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
        }
        checkoutFragmentArgs.arguments.put("listingsId", string);
        return checkoutFragmentArgs;
    }

    public static CheckoutFragmentArgs fromSavedStateHandle(androidx.lifecycle.b1 b1Var) {
        CheckoutFragmentArgs checkoutFragmentArgs = new CheckoutFragmentArgs();
        if (!b1Var.a("listingsId")) {
            throw new IllegalArgumentException("Required argument \"listingsId\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b("listingsId");
        if (str == null) {
            throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
        }
        checkoutFragmentArgs.arguments.put("listingsId", str);
        return checkoutFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CheckoutFragmentArgs checkoutFragmentArgs = (CheckoutFragmentArgs) obj;
        if (this.arguments.containsKey("listingsId") != checkoutFragmentArgs.arguments.containsKey("listingsId")) {
            return false;
        }
        return getListingsId() == null ? checkoutFragmentArgs.getListingsId() == null : getListingsId().equals(checkoutFragmentArgs.getListingsId());
    }

    public String getListingsId() {
        return (String) this.arguments.get("listingsId");
    }

    public int hashCode() {
        return 31 + (getListingsId() != null ? getListingsId().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("listingsId")) {
            bundle.putString("listingsId", (String) this.arguments.get("listingsId"));
        }
        return bundle;
    }

    public androidx.lifecycle.b1 toSavedStateHandle() {
        androidx.lifecycle.b1 b1Var = new androidx.lifecycle.b1();
        if (this.arguments.containsKey("listingsId")) {
            b1Var.d("listingsId", (String) this.arguments.get("listingsId"));
        }
        return b1Var;
    }

    public String toString() {
        return "CheckoutFragmentArgs{listingsId=" + getListingsId() + "}";
    }

    private CheckoutFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(CheckoutFragmentArgs checkoutFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(checkoutFragmentArgs.arguments);
        }

        public CheckoutFragmentArgs build() {
            return new CheckoutFragmentArgs(this.arguments);
        }

        public String getListingsId() {
            return (String) this.arguments.get("listingsId");
        }

        public Builder setListingsId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("listingsId", str);
            return this;
        }

        public Builder(String str) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str != null) {
                map.put("listingsId", str);
                return;
            }
            throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
        }
    }

    private CheckoutFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
