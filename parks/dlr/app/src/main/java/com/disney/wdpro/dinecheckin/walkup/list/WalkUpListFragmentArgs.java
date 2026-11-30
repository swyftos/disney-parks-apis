package com.disney.wdpro.dinecheckin.walkup.list;

import android.os.Bundle;
import androidx.lifecycle.b1;
import java.util.HashMap;
import u8.y;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class WalkUpListFragmentArgs implements y {
    private final HashMap arguments;

    public static WalkUpListFragmentArgs fromBundle(Bundle bundle) {
        WalkUpListFragmentArgs walkUpListFragmentArgs = new WalkUpListFragmentArgs();
        bundle.setClassLoader(WalkUpListFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("partySize")) {
            throw new IllegalArgumentException("Required argument \"partySize\" is missing and does not have an android:defaultValue");
        }
        walkUpListFragmentArgs.arguments.put("partySize", Integer.valueOf(bundle.getInt("partySize")));
        return walkUpListFragmentArgs;
    }

    public static WalkUpListFragmentArgs fromSavedStateHandle(b1 b1Var) {
        WalkUpListFragmentArgs walkUpListFragmentArgs = new WalkUpListFragmentArgs();
        if (!b1Var.a("partySize")) {
            throw new IllegalArgumentException("Required argument \"partySize\" is missing and does not have an android:defaultValue");
        }
        Integer num = (Integer) b1Var.b("partySize");
        num.intValue();
        walkUpListFragmentArgs.arguments.put("partySize", num);
        return walkUpListFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WalkUpListFragmentArgs walkUpListFragmentArgs = (WalkUpListFragmentArgs) obj;
        return this.arguments.containsKey("partySize") == walkUpListFragmentArgs.arguments.containsKey("partySize") && getPartySize() == walkUpListFragmentArgs.getPartySize();
    }

    public int getPartySize() {
        return ((Integer) this.arguments.get("partySize")).intValue();
    }

    public int hashCode() {
        return 31 + getPartySize();
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("partySize")) {
            bundle.putInt("partySize", ((Integer) this.arguments.get("partySize")).intValue());
        }
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("partySize")) {
            Integer num = (Integer) this.arguments.get("partySize");
            num.intValue();
            b1Var.d("partySize", num);
        }
        return b1Var;
    }

    public String toString() {
        return "WalkUpListFragmentArgs{partySize=" + getPartySize() + "}";
    }

    private WalkUpListFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(WalkUpListFragmentArgs walkUpListFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(walkUpListFragmentArgs.arguments);
        }

        public WalkUpListFragmentArgs build() {
            return new WalkUpListFragmentArgs(this.arguments);
        }

        public int getPartySize() {
            return ((Integer) this.arguments.get("partySize")).intValue();
        }

        public Builder setPartySize(int i) {
            this.arguments.put("partySize", Integer.valueOf(i));
            return this;
        }

        public Builder(int i) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.put("partySize", Integer.valueOf(i));
        }
    }

    private WalkUpListFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
