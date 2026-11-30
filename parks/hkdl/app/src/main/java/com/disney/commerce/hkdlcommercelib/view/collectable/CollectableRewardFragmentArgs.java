package com.disney.commerce.hkdlcommercelib.view.collectable;

import android.os.Bundle;
import androidx.lifecycle.b1;
import androidx.navigation.y;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class CollectableRewardFragmentArgs implements y {
    private final HashMap arguments;

    public static CollectableRewardFragmentArgs fromBundle(Bundle bundle) {
        CollectableRewardFragmentArgs collectableRewardFragmentArgs = new CollectableRewardFragmentArgs();
        bundle.setClassLoader(CollectableRewardFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("collectableId")) {
            throw new IllegalArgumentException("Required argument \"collectableId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("collectableId");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"collectableId\" is marked as non-null but was passed a null value.");
        }
        collectableRewardFragmentArgs.arguments.put("collectableId", string);
        if (!bundle.containsKey("createdDatetime")) {
            throw new IllegalArgumentException("Required argument \"createdDatetime\" is missing and does not have an android:defaultValue");
        }
        collectableRewardFragmentArgs.arguments.put("createdDatetime", bundle.getString("createdDatetime"));
        return collectableRewardFragmentArgs;
    }

    public static CollectableRewardFragmentArgs fromSavedStateHandle(b1 b1Var) {
        CollectableRewardFragmentArgs collectableRewardFragmentArgs = new CollectableRewardFragmentArgs();
        if (!b1Var.a("collectableId")) {
            throw new IllegalArgumentException("Required argument \"collectableId\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b("collectableId");
        if (str == null) {
            throw new IllegalArgumentException("Argument \"collectableId\" is marked as non-null but was passed a null value.");
        }
        collectableRewardFragmentArgs.arguments.put("collectableId", str);
        if (!b1Var.a("createdDatetime")) {
            throw new IllegalArgumentException("Required argument \"createdDatetime\" is missing and does not have an android:defaultValue");
        }
        collectableRewardFragmentArgs.arguments.put("createdDatetime", (String) b1Var.b("createdDatetime"));
        return collectableRewardFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CollectableRewardFragmentArgs collectableRewardFragmentArgs = (CollectableRewardFragmentArgs) obj;
        if (this.arguments.containsKey("collectableId") != collectableRewardFragmentArgs.arguments.containsKey("collectableId")) {
            return false;
        }
        if (getCollectableId() == null ? collectableRewardFragmentArgs.getCollectableId() != null : !getCollectableId().equals(collectableRewardFragmentArgs.getCollectableId())) {
            return false;
        }
        if (this.arguments.containsKey("createdDatetime") != collectableRewardFragmentArgs.arguments.containsKey("createdDatetime")) {
            return false;
        }
        return getCreatedDatetime() == null ? collectableRewardFragmentArgs.getCreatedDatetime() == null : getCreatedDatetime().equals(collectableRewardFragmentArgs.getCreatedDatetime());
    }

    public String getCollectableId() {
        return (String) this.arguments.get("collectableId");
    }

    public String getCreatedDatetime() {
        return (String) this.arguments.get("createdDatetime");
    }

    public int hashCode() {
        return (((getCollectableId() != null ? getCollectableId().hashCode() : 0) + 31) * 31) + (getCreatedDatetime() != null ? getCreatedDatetime().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("collectableId")) {
            bundle.putString("collectableId", (String) this.arguments.get("collectableId"));
        }
        if (this.arguments.containsKey("createdDatetime")) {
            bundle.putString("createdDatetime", (String) this.arguments.get("createdDatetime"));
        }
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("collectableId")) {
            b1Var.d("collectableId", (String) this.arguments.get("collectableId"));
        }
        if (this.arguments.containsKey("createdDatetime")) {
            b1Var.d("createdDatetime", (String) this.arguments.get("createdDatetime"));
        }
        return b1Var;
    }

    public String toString() {
        return "CollectableRewardFragmentArgs{collectableId=" + getCollectableId() + ", createdDatetime=" + getCreatedDatetime() + "}";
    }

    private CollectableRewardFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(CollectableRewardFragmentArgs collectableRewardFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(collectableRewardFragmentArgs.arguments);
        }

        public CollectableRewardFragmentArgs build() {
            return new CollectableRewardFragmentArgs(this.arguments);
        }

        public String getCollectableId() {
            return (String) this.arguments.get("collectableId");
        }

        public String getCreatedDatetime() {
            return (String) this.arguments.get("createdDatetime");
        }

        public Builder setCollectableId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"collectableId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("collectableId", str);
            return this;
        }

        public Builder setCreatedDatetime(String str) {
            this.arguments.put("createdDatetime", str);
            return this;
        }

        public Builder(String str, String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str != null) {
                map.put("collectableId", str);
                map.put("createdDatetime", str2);
                return;
            }
            throw new IllegalArgumentException("Argument \"collectableId\" is marked as non-null but was passed a null value.");
        }
    }

    private CollectableRewardFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
