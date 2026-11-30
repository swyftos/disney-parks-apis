package com.disney.commerce.hkdlcommercelib.features.collectable;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.b1;
import androidx.navigation.y;
import com.disney.commerce.hkdlcommercelib.features.collectable.model.CollectableListItem;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class CollectableDetailFragmentArgs implements y {
    private final HashMap arguments;

    public static CollectableDetailFragmentArgs fromBundle(Bundle bundle) {
        CollectableDetailFragmentArgs collectableDetailFragmentArgs = new CollectableDetailFragmentArgs();
        bundle.setClassLoader(CollectableDetailFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("model")) {
            throw new IllegalArgumentException("Required argument \"model\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(CollectableListItem.class) && !Serializable.class.isAssignableFrom(CollectableListItem.class)) {
            throw new UnsupportedOperationException(CollectableListItem.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        CollectableListItem collectableListItem = (CollectableListItem) bundle.get("model");
        if (collectableListItem == null) {
            throw new IllegalArgumentException("Argument \"model\" is marked as non-null but was passed a null value.");
        }
        collectableDetailFragmentArgs.arguments.put("model", collectableListItem);
        return collectableDetailFragmentArgs;
    }

    public static CollectableDetailFragmentArgs fromSavedStateHandle(b1 b1Var) {
        CollectableDetailFragmentArgs collectableDetailFragmentArgs = new CollectableDetailFragmentArgs();
        if (!b1Var.a("model")) {
            throw new IllegalArgumentException("Required argument \"model\" is missing and does not have an android:defaultValue");
        }
        CollectableListItem collectableListItem = (CollectableListItem) b1Var.b("model");
        if (collectableListItem == null) {
            throw new IllegalArgumentException("Argument \"model\" is marked as non-null but was passed a null value.");
        }
        collectableDetailFragmentArgs.arguments.put("model", collectableListItem);
        return collectableDetailFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CollectableDetailFragmentArgs collectableDetailFragmentArgs = (CollectableDetailFragmentArgs) obj;
        if (this.arguments.containsKey("model") != collectableDetailFragmentArgs.arguments.containsKey("model")) {
            return false;
        }
        return getModel() == null ? collectableDetailFragmentArgs.getModel() == null : getModel().equals(collectableDetailFragmentArgs.getModel());
    }

    public CollectableListItem getModel() {
        return (CollectableListItem) this.arguments.get("model");
    }

    public int hashCode() {
        return 31 + (getModel() != null ? getModel().hashCode() : 0);
    }

    public Bundle toBundle() {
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

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("model")) {
            CollectableListItem collectableListItem = (CollectableListItem) this.arguments.get("model");
            if (!Parcelable.class.isAssignableFrom(CollectableListItem.class) && collectableListItem != null) {
                if (Serializable.class.isAssignableFrom(CollectableListItem.class)) {
                    b1Var.d("model", (Serializable) Serializable.class.cast(collectableListItem));
                    return b1Var;
                }
                throw new UnsupportedOperationException(CollectableListItem.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            b1Var.d("model", (Parcelable) Parcelable.class.cast(collectableListItem));
        }
        return b1Var;
    }

    public String toString() {
        return "CollectableDetailFragmentArgs{model=" + getModel() + "}";
    }

    private CollectableDetailFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(CollectableDetailFragmentArgs collectableDetailFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(collectableDetailFragmentArgs.arguments);
        }

        public CollectableDetailFragmentArgs build() {
            return new CollectableDetailFragmentArgs(this.arguments);
        }

        public CollectableListItem getModel() {
            return (CollectableListItem) this.arguments.get("model");
        }

        public Builder setModel(CollectableListItem collectableListItem) {
            if (collectableListItem == null) {
                throw new IllegalArgumentException("Argument \"model\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("model", collectableListItem);
            return this;
        }

        public Builder(CollectableListItem collectableListItem) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (collectableListItem != null) {
                map.put("model", collectableListItem);
                return;
            }
            throw new IllegalArgumentException("Argument \"model\" is marked as non-null but was passed a null value.");
        }
    }

    private CollectableDetailFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
