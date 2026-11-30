package com.disney.commerce.hkdlcommercelib.features.collectable;

import android.os.Bundle;
import androidx.navigation.m1;
import com.disney.commerce.hkdlcommercelib.R;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class CollectableDetailFragmentDirections {

    public static class ActionCollectableDetailFragmentToCollectableRewardFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionCollectableDetailFragmentToCollectableRewardFragment actionCollectableDetailFragmentToCollectableRewardFragment = (ActionCollectableDetailFragmentToCollectableRewardFragment) obj;
            if (this.arguments.containsKey("collectableId") != actionCollectableDetailFragmentToCollectableRewardFragment.arguments.containsKey("collectableId")) {
                return false;
            }
            if (getCollectableId() == null ? actionCollectableDetailFragmentToCollectableRewardFragment.getCollectableId() != null : !getCollectableId().equals(actionCollectableDetailFragmentToCollectableRewardFragment.getCollectableId())) {
                return false;
            }
            if (this.arguments.containsKey("createdDatetime") != actionCollectableDetailFragmentToCollectableRewardFragment.arguments.containsKey("createdDatetime")) {
                return false;
            }
            if (getCreatedDatetime() == null ? actionCollectableDetailFragmentToCollectableRewardFragment.getCreatedDatetime() == null : getCreatedDatetime().equals(actionCollectableDetailFragmentToCollectableRewardFragment.getCreatedDatetime())) {
                return getActionId() == actionCollectableDetailFragmentToCollectableRewardFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_collectableDetailFragment_to_collectableRewardFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("collectableId")) {
                bundle.putString("collectableId", (String) this.arguments.get("collectableId"));
            }
            if (this.arguments.containsKey("createdDatetime")) {
                bundle.putString("createdDatetime", (String) this.arguments.get("createdDatetime"));
            }
            return bundle;
        }

        public String getCollectableId() {
            return (String) this.arguments.get("collectableId");
        }

        public String getCreatedDatetime() {
            return (String) this.arguments.get("createdDatetime");
        }

        public int hashCode() {
            return (((((getCollectableId() != null ? getCollectableId().hashCode() : 0) + 31) * 31) + (getCreatedDatetime() != null ? getCreatedDatetime().hashCode() : 0)) * 31) + getActionId();
        }

        public ActionCollectableDetailFragmentToCollectableRewardFragment setCollectableId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"collectableId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("collectableId", str);
            return this;
        }

        public ActionCollectableDetailFragmentToCollectableRewardFragment setCreatedDatetime(String str) {
            this.arguments.put("createdDatetime", str);
            return this;
        }

        public String toString() {
            return "ActionCollectableDetailFragmentToCollectableRewardFragment(actionId=" + getActionId() + "){collectableId=" + getCollectableId() + ", createdDatetime=" + getCreatedDatetime() + "}";
        }

        private ActionCollectableDetailFragmentToCollectableRewardFragment(String str, String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"collectableId\" is marked as non-null but was passed a null value.");
            }
            map.put("collectableId", str);
            map.put("createdDatetime", str2);
        }
    }

    private CollectableDetailFragmentDirections() {
    }

    public static ActionCollectableDetailFragmentToCollectableRewardFragment actionCollectableDetailFragmentToCollectableRewardFragment(String str, String str2) {
        return new ActionCollectableDetailFragmentToCollectableRewardFragment(str, str2);
    }
}
