package com.disney.commerce.hkdlcommercelib.features.collectable;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.m1;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.features.collectable.model.CollectableListItem;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class CollectableListFragmentDirections {

    public static class ActionCollectibleListFragmentToCollectableDetailFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionCollectibleListFragmentToCollectableDetailFragment actionCollectibleListFragmentToCollectableDetailFragment = (ActionCollectibleListFragmentToCollectableDetailFragment) obj;
            if (this.arguments.containsKey("model") != actionCollectibleListFragmentToCollectableDetailFragment.arguments.containsKey("model")) {
                return false;
            }
            if (getModel() == null ? actionCollectibleListFragmentToCollectableDetailFragment.getModel() == null : getModel().equals(actionCollectibleListFragmentToCollectableDetailFragment.getModel())) {
                return getActionId() == actionCollectibleListFragmentToCollectableDetailFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_collectibleListFragment_to_collectableDetailFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("model")) {
                CollectableListItem collectableListItem = (CollectableListItem) this.arguments.get("model");
                if (!Parcelable.class.isAssignableFrom(CollectableListItem.class) && collectableListItem != null) {
                    if (Serializable.class.isAssignableFrom(CollectableListItem.class)) {
                        bundle.putSerializable("model", (Serializable) Serializable.class.cast(collectableListItem));
                        return bundle;
                    }
                    throw new UnsupportedOperationException(CollectableListItem.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                bundle.putParcelable("model", (Parcelable) Parcelable.class.cast(collectableListItem));
            }
            return bundle;
        }

        public CollectableListItem getModel() {
            return (CollectableListItem) this.arguments.get("model");
        }

        public int hashCode() {
            return (((getModel() != null ? getModel().hashCode() : 0) + 31) * 31) + getActionId();
        }

        public ActionCollectibleListFragmentToCollectableDetailFragment setModel(CollectableListItem collectableListItem) {
            if (collectableListItem == null) {
                throw new IllegalArgumentException("Argument \"model\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("model", collectableListItem);
            return this;
        }

        public String toString() {
            return "ActionCollectibleListFragmentToCollectableDetailFragment(actionId=" + getActionId() + "){model=" + getModel() + "}";
        }

        private ActionCollectibleListFragmentToCollectableDetailFragment(CollectableListItem collectableListItem) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (collectableListItem == null) {
                throw new IllegalArgumentException("Argument \"model\" is marked as non-null but was passed a null value.");
            }
            map.put("model", collectableListItem);
        }
    }

    private CollectableListFragmentDirections() {
    }

    public static ActionCollectibleListFragmentToCollectableDetailFragment actionCollectibleListFragmentToCollectableDetailFragment(CollectableListItem collectableListItem) {
        return new ActionCollectibleListFragmentToCollectableDetailFragment(collectableListItem);
    }
}
