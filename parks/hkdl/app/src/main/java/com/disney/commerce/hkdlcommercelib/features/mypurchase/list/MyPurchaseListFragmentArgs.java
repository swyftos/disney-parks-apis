package com.disney.commerce.hkdlcommercelib.features.mypurchase.list;

import android.os.Bundle;
import androidx.lifecycle.b1;
import androidx.navigation.y;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class MyPurchaseListFragmentArgs implements y {
    private final HashMap arguments;

    public static MyPurchaseListFragmentArgs fromBundle(Bundle bundle) {
        MyPurchaseListFragmentArgs myPurchaseListFragmentArgs = new MyPurchaseListFragmentArgs();
        bundle.setClassLoader(MyPurchaseListFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("listingsId")) {
            myPurchaseListFragmentArgs.arguments.put("listingsId", C4Constants.LogDomain.DEFAULT);
            return myPurchaseListFragmentArgs;
        }
        myPurchaseListFragmentArgs.arguments.put("listingsId", bundle.getString("listingsId"));
        return myPurchaseListFragmentArgs;
    }

    public static MyPurchaseListFragmentArgs fromSavedStateHandle(b1 b1Var) {
        MyPurchaseListFragmentArgs myPurchaseListFragmentArgs = new MyPurchaseListFragmentArgs();
        if (!b1Var.a("listingsId")) {
            myPurchaseListFragmentArgs.arguments.put("listingsId", C4Constants.LogDomain.DEFAULT);
            return myPurchaseListFragmentArgs;
        }
        myPurchaseListFragmentArgs.arguments.put("listingsId", (String) b1Var.b("listingsId"));
        return myPurchaseListFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MyPurchaseListFragmentArgs myPurchaseListFragmentArgs = (MyPurchaseListFragmentArgs) obj;
        if (this.arguments.containsKey("listingsId") != myPurchaseListFragmentArgs.arguments.containsKey("listingsId")) {
            return false;
        }
        return getListingsId() == null ? myPurchaseListFragmentArgs.getListingsId() == null : getListingsId().equals(myPurchaseListFragmentArgs.getListingsId());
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
        return "MyPurchaseListFragmentArgs{listingsId=" + getListingsId() + "}";
    }

    private MyPurchaseListFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(MyPurchaseListFragmentArgs myPurchaseListFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(myPurchaseListFragmentArgs.arguments);
        }

        public MyPurchaseListFragmentArgs build() {
            return new MyPurchaseListFragmentArgs(this.arguments);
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

    private MyPurchaseListFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
