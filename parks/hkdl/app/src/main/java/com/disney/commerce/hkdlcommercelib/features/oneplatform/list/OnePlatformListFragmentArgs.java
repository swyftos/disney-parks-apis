package com.disney.commerce.hkdlcommercelib.features.oneplatform.list;

import android.os.Bundle;
import androidx.lifecycle.b1;
import androidx.navigation.y;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class OnePlatformListFragmentArgs implements y {
    private final HashMap arguments;

    public static OnePlatformListFragmentArgs fromBundle(Bundle bundle) {
        OnePlatformListFragmentArgs onePlatformListFragmentArgs = new OnePlatformListFragmentArgs();
        bundle.setClassLoader(OnePlatformListFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("listingsId")) {
            onePlatformListFragmentArgs.arguments.put("listingsId", C4Constants.LogDomain.DEFAULT);
            return onePlatformListFragmentArgs;
        }
        onePlatformListFragmentArgs.arguments.put("listingsId", bundle.getString("listingsId"));
        return onePlatformListFragmentArgs;
    }

    public static OnePlatformListFragmentArgs fromSavedStateHandle(b1 b1Var) {
        OnePlatformListFragmentArgs onePlatformListFragmentArgs = new OnePlatformListFragmentArgs();
        if (!b1Var.a("listingsId")) {
            onePlatformListFragmentArgs.arguments.put("listingsId", C4Constants.LogDomain.DEFAULT);
            return onePlatformListFragmentArgs;
        }
        onePlatformListFragmentArgs.arguments.put("listingsId", (String) b1Var.b("listingsId"));
        return onePlatformListFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OnePlatformListFragmentArgs onePlatformListFragmentArgs = (OnePlatformListFragmentArgs) obj;
        if (this.arguments.containsKey("listingsId") != onePlatformListFragmentArgs.arguments.containsKey("listingsId")) {
            return false;
        }
        return getListingsId() == null ? onePlatformListFragmentArgs.getListingsId() == null : getListingsId().equals(onePlatformListFragmentArgs.getListingsId());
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
            return bundle;
        }
        bundle.putString("listingsId", C4Constants.LogDomain.DEFAULT);
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("listingsId")) {
            b1Var.d("listingsId", (String) this.arguments.get("listingsId"));
            return b1Var;
        }
        b1Var.d("listingsId", C4Constants.LogDomain.DEFAULT);
        return b1Var;
    }

    public String toString() {
        return "OnePlatformListFragmentArgs{listingsId=" + getListingsId() + "}";
    }

    private OnePlatformListFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(OnePlatformListFragmentArgs onePlatformListFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(onePlatformListFragmentArgs.arguments);
        }

        public OnePlatformListFragmentArgs build() {
            return new OnePlatformListFragmentArgs(this.arguments);
        }

        public String getListingsId() {
            return (String) this.arguments.get("listingsId");
        }

        public Builder setListingsId(String str) {
            this.arguments.put("listingsId", str);
            return this;
        }

        public Builder() {
            this.arguments = new HashMap();
        }
    }

    private OnePlatformListFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
