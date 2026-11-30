package com.disney.commerce.hkdlcommercelib.features.productdetail;

import android.os.Bundle;
import androidx.navigation.m1;
import com.disney.commerce.hkdlcommercelib.R;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class ProductDetailFragmentDirections {

    public static class ActionProductDetailFragmentToCheckoutFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionProductDetailFragmentToCheckoutFragment actionProductDetailFragmentToCheckoutFragment = (ActionProductDetailFragmentToCheckoutFragment) obj;
            if (this.arguments.containsKey("listingsId") != actionProductDetailFragmentToCheckoutFragment.arguments.containsKey("listingsId")) {
                return false;
            }
            if (getListingsId() == null ? actionProductDetailFragmentToCheckoutFragment.getListingsId() == null : getListingsId().equals(actionProductDetailFragmentToCheckoutFragment.getListingsId())) {
                return getActionId() == actionProductDetailFragmentToCheckoutFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_ProductDetailFragment_to_CheckoutFragment;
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

        public ActionProductDetailFragmentToCheckoutFragment setListingsId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("listingsId", str);
            return this;
        }

        public String toString() {
            return "ActionProductDetailFragmentToCheckoutFragment(actionId=" + getActionId() + "){listingsId=" + getListingsId() + "}";
        }

        private ActionProductDetailFragmentToCheckoutFragment(String str) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listingsId\" is marked as non-null but was passed a null value.");
            }
            map.put("listingsId", str);
        }
    }

    public static class ActionProductDetailFragmentToProductInformationSummaryFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionProductDetailFragmentToProductInformationSummaryFragment actionProductDetailFragmentToProductInformationSummaryFragment = (ActionProductDetailFragmentToProductInformationSummaryFragment) obj;
            if (this.arguments.containsKey("containerDisplayModelJsonString") != actionProductDetailFragmentToProductInformationSummaryFragment.arguments.containsKey("containerDisplayModelJsonString")) {
                return false;
            }
            if (getContainerDisplayModelJsonString() == null ? actionProductDetailFragmentToProductInformationSummaryFragment.getContainerDisplayModelJsonString() != null : !getContainerDisplayModelJsonString().equals(actionProductDetailFragmentToProductInformationSummaryFragment.getContainerDisplayModelJsonString())) {
                return false;
            }
            if (this.arguments.containsKey("displayModelListJsonString") != actionProductDetailFragmentToProductInformationSummaryFragment.arguments.containsKey("displayModelListJsonString")) {
                return false;
            }
            if (getDisplayModelListJsonString() == null ? actionProductDetailFragmentToProductInformationSummaryFragment.getDisplayModelListJsonString() == null : getDisplayModelListJsonString().equals(actionProductDetailFragmentToProductInformationSummaryFragment.getDisplayModelListJsonString())) {
                return getActionId() == actionProductDetailFragmentToProductInformationSummaryFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_ProductDetailFragment_to_ProductInformationSummaryFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("containerDisplayModelJsonString")) {
                bundle.putString("containerDisplayModelJsonString", (String) this.arguments.get("containerDisplayModelJsonString"));
            }
            if (this.arguments.containsKey("displayModelListJsonString")) {
                bundle.putString("displayModelListJsonString", (String) this.arguments.get("displayModelListJsonString"));
            }
            return bundle;
        }

        public String getContainerDisplayModelJsonString() {
            return (String) this.arguments.get("containerDisplayModelJsonString");
        }

        public String getDisplayModelListJsonString() {
            return (String) this.arguments.get("displayModelListJsonString");
        }

        public int hashCode() {
            return (((((getContainerDisplayModelJsonString() != null ? getContainerDisplayModelJsonString().hashCode() : 0) + 31) * 31) + (getDisplayModelListJsonString() != null ? getDisplayModelListJsonString().hashCode() : 0)) * 31) + getActionId();
        }

        public ActionProductDetailFragmentToProductInformationSummaryFragment setContainerDisplayModelJsonString(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"containerDisplayModelJsonString\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("containerDisplayModelJsonString", str);
            return this;
        }

        public ActionProductDetailFragmentToProductInformationSummaryFragment setDisplayModelListJsonString(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"displayModelListJsonString\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("displayModelListJsonString", str);
            return this;
        }

        public String toString() {
            return "ActionProductDetailFragmentToProductInformationSummaryFragment(actionId=" + getActionId() + "){containerDisplayModelJsonString=" + getContainerDisplayModelJsonString() + ", displayModelListJsonString=" + getDisplayModelListJsonString() + "}";
        }

        private ActionProductDetailFragmentToProductInformationSummaryFragment(String str, String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"containerDisplayModelJsonString\" is marked as non-null but was passed a null value.");
            }
            map.put("containerDisplayModelJsonString", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"displayModelListJsonString\" is marked as non-null but was passed a null value.");
            }
            map.put("displayModelListJsonString", str2);
        }
    }

    public static class ActionProductDetailFragmentToTextInstructionFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionProductDetailFragmentToTextInstructionFragment actionProductDetailFragmentToTextInstructionFragment = (ActionProductDetailFragmentToTextInstructionFragment) obj;
            if (this.arguments.containsKey("title") != actionProductDetailFragmentToTextInstructionFragment.arguments.containsKey("title")) {
                return false;
            }
            if (getTitle() == null ? actionProductDetailFragmentToTextInstructionFragment.getTitle() != null : !getTitle().equals(actionProductDetailFragmentToTextInstructionFragment.getTitle())) {
                return false;
            }
            if (this.arguments.containsKey("contentUrl") != actionProductDetailFragmentToTextInstructionFragment.arguments.containsKey("contentUrl")) {
                return false;
            }
            if (getContentUrl() == null ? actionProductDetailFragmentToTextInstructionFragment.getContentUrl() != null : !getContentUrl().equals(actionProductDetailFragmentToTextInstructionFragment.getContentUrl())) {
                return false;
            }
            if (this.arguments.containsKey("maintenanceDomain") != actionProductDetailFragmentToTextInstructionFragment.arguments.containsKey("maintenanceDomain")) {
                return false;
            }
            if (getMaintenanceDomain() == null ? actionProductDetailFragmentToTextInstructionFragment.getMaintenanceDomain() == null : getMaintenanceDomain().equals(actionProductDetailFragmentToTextInstructionFragment.getMaintenanceDomain())) {
                return getActionId() == actionProductDetailFragmentToTextInstructionFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_ProductDetailFragment_to_TextInstructionFragment;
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

        public ActionProductDetailFragmentToTextInstructionFragment setContentUrl(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"contentUrl\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("contentUrl", str);
            return this;
        }

        public ActionProductDetailFragmentToTextInstructionFragment setMaintenanceDomain(String str) {
            this.arguments.put("maintenanceDomain", str);
            return this;
        }

        public ActionProductDetailFragmentToTextInstructionFragment setTitle(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("title", str);
            return this;
        }

        public String toString() {
            return "ActionProductDetailFragmentToTextInstructionFragment(actionId=" + getActionId() + "){title=" + getTitle() + ", contentUrl=" + getContentUrl() + ", maintenanceDomain=" + getMaintenanceDomain() + "}";
        }

        private ActionProductDetailFragmentToTextInstructionFragment(String str, String str2, String str3) {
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

    private ProductDetailFragmentDirections() {
    }

    public static ActionProductDetailFragmentToCheckoutFragment actionProductDetailFragmentToCheckoutFragment(String str) {
        return new ActionProductDetailFragmentToCheckoutFragment(str);
    }

    public static ActionProductDetailFragmentToProductInformationSummaryFragment actionProductDetailFragmentToProductInformationSummaryFragment(String str, String str2) {
        return new ActionProductDetailFragmentToProductInformationSummaryFragment(str, str2);
    }

    public static ActionProductDetailFragmentToTextInstructionFragment actionProductDetailFragmentToTextInstructionFragment(String str, String str2, String str3) {
        return new ActionProductDetailFragmentToTextInstructionFragment(str, str2, str3);
    }
}
