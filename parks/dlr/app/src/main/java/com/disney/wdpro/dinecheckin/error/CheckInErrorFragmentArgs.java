package com.disney.wdpro.dinecheckin.error;

import android.os.Bundle;
import androidx.lifecycle.b1;
import java.util.HashMap;
import u8.y;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class CheckInErrorFragmentArgs implements y {
    private final HashMap arguments;

    public static CheckInErrorFragmentArgs fromBundle(Bundle bundle) {
        CheckInErrorFragmentArgs checkInErrorFragmentArgs = new CheckInErrorFragmentArgs();
        bundle.setClassLoader(CheckInErrorFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("errorSubtitle")) {
            throw new IllegalArgumentException("Required argument \"errorSubtitle\" is missing and does not have an android:defaultValue");
        }
        checkInErrorFragmentArgs.arguments.put("errorSubtitle", bundle.getString("errorSubtitle"));
        if (!bundle.containsKey("errorTitle")) {
            throw new IllegalArgumentException("Required argument \"errorTitle\" is missing and does not have an android:defaultValue");
        }
        checkInErrorFragmentArgs.arguments.put("errorTitle", bundle.getString("errorTitle"));
        return checkInErrorFragmentArgs;
    }

    public static CheckInErrorFragmentArgs fromSavedStateHandle(b1 b1Var) {
        CheckInErrorFragmentArgs checkInErrorFragmentArgs = new CheckInErrorFragmentArgs();
        if (!b1Var.a("errorSubtitle")) {
            throw new IllegalArgumentException("Required argument \"errorSubtitle\" is missing and does not have an android:defaultValue");
        }
        checkInErrorFragmentArgs.arguments.put("errorSubtitle", (String) b1Var.b("errorSubtitle"));
        if (!b1Var.a("errorTitle")) {
            throw new IllegalArgumentException("Required argument \"errorTitle\" is missing and does not have an android:defaultValue");
        }
        checkInErrorFragmentArgs.arguments.put("errorTitle", (String) b1Var.b("errorTitle"));
        return checkInErrorFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CheckInErrorFragmentArgs checkInErrorFragmentArgs = (CheckInErrorFragmentArgs) obj;
        if (this.arguments.containsKey("errorSubtitle") != checkInErrorFragmentArgs.arguments.containsKey("errorSubtitle")) {
            return false;
        }
        if (getErrorSubtitle() == null ? checkInErrorFragmentArgs.getErrorSubtitle() != null : !getErrorSubtitle().equals(checkInErrorFragmentArgs.getErrorSubtitle())) {
            return false;
        }
        if (this.arguments.containsKey("errorTitle") != checkInErrorFragmentArgs.arguments.containsKey("errorTitle")) {
            return false;
        }
        return getErrorTitle() == null ? checkInErrorFragmentArgs.getErrorTitle() == null : getErrorTitle().equals(checkInErrorFragmentArgs.getErrorTitle());
    }

    public String getErrorSubtitle() {
        return (String) this.arguments.get("errorSubtitle");
    }

    public String getErrorTitle() {
        return (String) this.arguments.get("errorTitle");
    }

    public int hashCode() {
        return (((getErrorSubtitle() != null ? getErrorSubtitle().hashCode() : 0) + 31) * 31) + (getErrorTitle() != null ? getErrorTitle().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("errorSubtitle")) {
            bundle.putString("errorSubtitle", (String) this.arguments.get("errorSubtitle"));
        }
        if (this.arguments.containsKey("errorTitle")) {
            bundle.putString("errorTitle", (String) this.arguments.get("errorTitle"));
        }
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("errorSubtitle")) {
            b1Var.d("errorSubtitle", (String) this.arguments.get("errorSubtitle"));
        }
        if (this.arguments.containsKey("errorTitle")) {
            b1Var.d("errorTitle", (String) this.arguments.get("errorTitle"));
        }
        return b1Var;
    }

    public String toString() {
        return "CheckInErrorFragmentArgs{errorSubtitle=" + getErrorSubtitle() + ", errorTitle=" + getErrorTitle() + "}";
    }

    private CheckInErrorFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(CheckInErrorFragmentArgs checkInErrorFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(checkInErrorFragmentArgs.arguments);
        }

        public CheckInErrorFragmentArgs build() {
            return new CheckInErrorFragmentArgs(this.arguments);
        }

        public String getErrorSubtitle() {
            return (String) this.arguments.get("errorSubtitle");
        }

        public String getErrorTitle() {
            return (String) this.arguments.get("errorTitle");
        }

        public Builder setErrorSubtitle(String str) {
            this.arguments.put("errorSubtitle", str);
            return this;
        }

        public Builder setErrorTitle(String str) {
            this.arguments.put("errorTitle", str);
            return this;
        }

        public Builder(String str, String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.put("errorSubtitle", str);
            map.put("errorTitle", str2);
        }
    }

    private CheckInErrorFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
