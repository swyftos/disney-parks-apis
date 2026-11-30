package com.disney.hkdlcore.views.textIconList;

import android.os.Bundle;
import androidx.navigation.m1;
import com.disney.hkdlcore.R;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class TextIconListFragmentDirections {

    public static class ActionTextIconListFragmentToTextInstructionFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionTextIconListFragmentToTextInstructionFragment actionTextIconListFragmentToTextInstructionFragment = (ActionTextIconListFragmentToTextInstructionFragment) obj;
            if (this.arguments.containsKey("title") != actionTextIconListFragmentToTextInstructionFragment.arguments.containsKey("title")) {
                return false;
            }
            if (getTitle() == null ? actionTextIconListFragmentToTextInstructionFragment.getTitle() != null : !getTitle().equals(actionTextIconListFragmentToTextInstructionFragment.getTitle())) {
                return false;
            }
            if (this.arguments.containsKey("contentUrl") != actionTextIconListFragmentToTextInstructionFragment.arguments.containsKey("contentUrl")) {
                return false;
            }
            if (getContentUrl() == null ? actionTextIconListFragmentToTextInstructionFragment.getContentUrl() != null : !getContentUrl().equals(actionTextIconListFragmentToTextInstructionFragment.getContentUrl())) {
                return false;
            }
            if (this.arguments.containsKey("maintenanceDomain") != actionTextIconListFragmentToTextInstructionFragment.arguments.containsKey("maintenanceDomain")) {
                return false;
            }
            if (getMaintenanceDomain() == null ? actionTextIconListFragmentToTextInstructionFragment.getMaintenanceDomain() == null : getMaintenanceDomain().equals(actionTextIconListFragmentToTextInstructionFragment.getMaintenanceDomain())) {
                return getActionId() == actionTextIconListFragmentToTextInstructionFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_textIconListFragment_to_textInstructionFragment;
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

        public ActionTextIconListFragmentToTextInstructionFragment setContentUrl(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"contentUrl\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("contentUrl", str);
            return this;
        }

        public ActionTextIconListFragmentToTextInstructionFragment setMaintenanceDomain(String str) {
            this.arguments.put("maintenanceDomain", str);
            return this;
        }

        public ActionTextIconListFragmentToTextInstructionFragment setTitle(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("title", str);
            return this;
        }

        public String toString() {
            return "ActionTextIconListFragmentToTextInstructionFragment(actionId=" + getActionId() + "){title=" + getTitle() + ", contentUrl=" + getContentUrl() + ", maintenanceDomain=" + getMaintenanceDomain() + "}";
        }

        private ActionTextIconListFragmentToTextInstructionFragment(String str, String str2, String str3) {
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

    private TextIconListFragmentDirections() {
    }

    public static ActionTextIconListFragmentToTextInstructionFragment actionTextIconListFragmentToTextInstructionFragment(String str, String str2, String str3) {
        return new ActionTextIconListFragmentToTextInstructionFragment(str, str2, str3);
    }
}
