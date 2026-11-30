package com.disney.commerce.hkdlcommercelib.features.oneplatform.list;

import android.os.Bundle;
import androidx.navigation.m1;
import com.disney.commerce.hkdlcommercelib.R;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class OnePlatformListFragmentDirections {

    public static class ActionOnePlatformListFragmentToCheckoutFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionOnePlatformListFragmentToCheckoutFragment actionOnePlatformListFragmentToCheckoutFragment = (ActionOnePlatformListFragmentToCheckoutFragment) obj;
            if (this.arguments.containsKey("listingsId") != actionOnePlatformListFragmentToCheckoutFragment.arguments.containsKey("listingsId")) {
                return false;
            }
            if (getListingsId() == null ? actionOnePlatformListFragmentToCheckoutFragment.getListingsId() == null : getListingsId().equals(actionOnePlatformListFragmentToCheckoutFragment.getListingsId())) {
                return getActionId() == actionOnePlatformListFragmentToCheckoutFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_OnePlatformListFragment_to_CheckoutFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("listingsId")) {
                bundle.putString("listingsId", (String) this.arguments.get("listingsId"));
            }
            return bundle;
        }

        public String getListingsId() {
            return (String) this.arguments.get("listingsId");
        }

        public int hashCode() {
            return (((getListingsId() != null ? getListingsId().hashCode() : 0) + 31) * 31) + getActionId();
        }

        public ActionOnePlatformListFragmentToCheckoutFragment setListingsId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("listingsId", str);
            return this;
        }

        public String toString() {
            return "ActionOnePlatformListFragmentToCheckoutFragment(actionId=" + getActionId() + "){listingsId=" + getListingsId() + "}";
        }

        private ActionOnePlatformListFragmentToCheckoutFragment(String str) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
            }
            map.put("listingsId", str);
        }
    }

    public static class ActionOnePlatformListFragmentToProductDetailFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionOnePlatformListFragmentToProductDetailFragment actionOnePlatformListFragmentToProductDetailFragment = (ActionOnePlatformListFragmentToProductDetailFragment) obj;
            if (this.arguments.containsKey("productID") != actionOnePlatformListFragmentToProductDetailFragment.arguments.containsKey("productID")) {
                return false;
            }
            if (getProductID() == null ? actionOnePlatformListFragmentToProductDetailFragment.getProductID() != null : !getProductID().equals(actionOnePlatformListFragmentToProductDetailFragment.getProductID())) {
                return false;
            }
            if (this.arguments.containsKey("isDirectEntry") != actionOnePlatformListFragmentToProductDetailFragment.arguments.containsKey("isDirectEntry") || getIsDirectEntry() != actionOnePlatformListFragmentToProductDetailFragment.getIsDirectEntry() || this.arguments.containsKey("listingsId") != actionOnePlatformListFragmentToProductDetailFragment.arguments.containsKey("listingsId")) {
                return false;
            }
            if (getListingsId() == null ? actionOnePlatformListFragmentToProductDetailFragment.getListingsId() != null : !getListingsId().equals(actionOnePlatformListFragmentToProductDetailFragment.getListingsId())) {
                return false;
            }
            if (this.arguments.containsKey("basketIds") != actionOnePlatformListFragmentToProductDetailFragment.arguments.containsKey("basketIds")) {
                return false;
            }
            if (getBasketIds() == null ? actionOnePlatformListFragmentToProductDetailFragment.getBasketIds() == null : getBasketIds().equals(actionOnePlatformListFragmentToProductDetailFragment.getBasketIds())) {
                return getActionId() == actionOnePlatformListFragmentToProductDetailFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_OnePlatformListFragment_to_ProductDetailFragment;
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

        public ActionOnePlatformListFragmentToProductDetailFragment setBasketIds(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"basketIds\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("basketIds", str);
            return this;
        }

        public ActionOnePlatformListFragmentToProductDetailFragment setIsDirectEntry(boolean z) {
            this.arguments.put("isDirectEntry", Boolean.valueOf(z));
            return this;
        }

        public ActionOnePlatformListFragmentToProductDetailFragment setListingsId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("listingsId", str);
            return this;
        }

        public ActionOnePlatformListFragmentToProductDetailFragment setProductID(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"productID\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("productID", str);
            return this;
        }

        public String toString() {
            return "ActionOnePlatformListFragmentToProductDetailFragment(actionId=" + getActionId() + "){productID=" + getProductID() + ", isDirectEntry=" + getIsDirectEntry() + ", listingsId=" + getListingsId() + ", basketIds=" + getBasketIds() + "}";
        }

        private ActionOnePlatformListFragmentToProductDetailFragment(String str, boolean z, String str2, String str3) {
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

    public static class ActionOnePlatformListFragmentToProductDetailFragmentAsRoot implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionOnePlatformListFragmentToProductDetailFragmentAsRoot actionOnePlatformListFragmentToProductDetailFragmentAsRoot = (ActionOnePlatformListFragmentToProductDetailFragmentAsRoot) obj;
            if (this.arguments.containsKey("productID") != actionOnePlatformListFragmentToProductDetailFragmentAsRoot.arguments.containsKey("productID")) {
                return false;
            }
            if (getProductID() == null ? actionOnePlatformListFragmentToProductDetailFragmentAsRoot.getProductID() != null : !getProductID().equals(actionOnePlatformListFragmentToProductDetailFragmentAsRoot.getProductID())) {
                return false;
            }
            if (this.arguments.containsKey("isDirectEntry") != actionOnePlatformListFragmentToProductDetailFragmentAsRoot.arguments.containsKey("isDirectEntry") || getIsDirectEntry() != actionOnePlatformListFragmentToProductDetailFragmentAsRoot.getIsDirectEntry() || this.arguments.containsKey("listingsId") != actionOnePlatformListFragmentToProductDetailFragmentAsRoot.arguments.containsKey("listingsId")) {
                return false;
            }
            if (getListingsId() == null ? actionOnePlatformListFragmentToProductDetailFragmentAsRoot.getListingsId() != null : !getListingsId().equals(actionOnePlatformListFragmentToProductDetailFragmentAsRoot.getListingsId())) {
                return false;
            }
            if (this.arguments.containsKey("basketIds") != actionOnePlatformListFragmentToProductDetailFragmentAsRoot.arguments.containsKey("basketIds")) {
                return false;
            }
            if (getBasketIds() == null ? actionOnePlatformListFragmentToProductDetailFragmentAsRoot.getBasketIds() == null : getBasketIds().equals(actionOnePlatformListFragmentToProductDetailFragmentAsRoot.getBasketIds())) {
                return getActionId() == actionOnePlatformListFragmentToProductDetailFragmentAsRoot.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_OnePlatformListFragment_to_ProductDetailFragment_as_root;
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

        public ActionOnePlatformListFragmentToProductDetailFragmentAsRoot setBasketIds(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"basketIds\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("basketIds", str);
            return this;
        }

        public ActionOnePlatformListFragmentToProductDetailFragmentAsRoot setIsDirectEntry(boolean z) {
            this.arguments.put("isDirectEntry", Boolean.valueOf(z));
            return this;
        }

        public ActionOnePlatformListFragmentToProductDetailFragmentAsRoot setListingsId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("listingsId", str);
            return this;
        }

        public ActionOnePlatformListFragmentToProductDetailFragmentAsRoot setProductID(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"productID\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("productID", str);
            return this;
        }

        public String toString() {
            return "ActionOnePlatformListFragmentToProductDetailFragmentAsRoot(actionId=" + getActionId() + "){productID=" + getProductID() + ", isDirectEntry=" + getIsDirectEntry() + ", listingsId=" + getListingsId() + ", basketIds=" + getBasketIds() + "}";
        }

        private ActionOnePlatformListFragmentToProductDetailFragmentAsRoot(String str, boolean z, String str2, String str3) {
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

    private OnePlatformListFragmentDirections() {
    }

    public static ActionOnePlatformListFragmentToCheckoutFragment actionOnePlatformListFragmentToCheckoutFragment(String str) {
        return new ActionOnePlatformListFragmentToCheckoutFragment(str);
    }

    public static ActionOnePlatformListFragmentToProductDetailFragment actionOnePlatformListFragmentToProductDetailFragment(String str, boolean z, String str2, String str3) {
        return new ActionOnePlatformListFragmentToProductDetailFragment(str, z, str2, str3);
    }

    public static ActionOnePlatformListFragmentToProductDetailFragmentAsRoot actionOnePlatformListFragmentToProductDetailFragmentAsRoot(String str, boolean z, String str2, String str3) {
        return new ActionOnePlatformListFragmentToProductDetailFragmentAsRoot(str, z, str2, str3);
    }
}
