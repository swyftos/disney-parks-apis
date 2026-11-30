package com.disney.wdpro.dinecheckin.precheckin.error;

import android.os.Bundle;
import androidx.lifecycle.b1;
import java.util.HashMap;
import u8.y;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class PreCheckInErrorFragmentArgs implements y {
    private final HashMap arguments;

    public static PreCheckInErrorFragmentArgs fromBundle(Bundle bundle) {
        PreCheckInErrorFragmentArgs preCheckInErrorFragmentArgs = new PreCheckInErrorFragmentArgs();
        bundle.setClassLoader(PreCheckInErrorFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("errorMessage")) {
            preCheckInErrorFragmentArgs.arguments.put("errorMessage", null);
            return preCheckInErrorFragmentArgs;
        }
        preCheckInErrorFragmentArgs.arguments.put("errorMessage", bundle.getString("errorMessage"));
        return preCheckInErrorFragmentArgs;
    }

    public static PreCheckInErrorFragmentArgs fromSavedStateHandle(b1 b1Var) {
        PreCheckInErrorFragmentArgs preCheckInErrorFragmentArgs = new PreCheckInErrorFragmentArgs();
        if (!b1Var.a("errorMessage")) {
            preCheckInErrorFragmentArgs.arguments.put("errorMessage", null);
            return preCheckInErrorFragmentArgs;
        }
        preCheckInErrorFragmentArgs.arguments.put("errorMessage", (String) b1Var.b("errorMessage"));
        return preCheckInErrorFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PreCheckInErrorFragmentArgs preCheckInErrorFragmentArgs = (PreCheckInErrorFragmentArgs) obj;
        if (this.arguments.containsKey("errorMessage") != preCheckInErrorFragmentArgs.arguments.containsKey("errorMessage")) {
            return false;
        }
        return getErrorMessage() == null ? preCheckInErrorFragmentArgs.getErrorMessage() == null : getErrorMessage().equals(preCheckInErrorFragmentArgs.getErrorMessage());
    }

    public String getErrorMessage() {
        return (String) this.arguments.get("errorMessage");
    }

    public int hashCode() {
        return 31 + (getErrorMessage() != null ? getErrorMessage().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("errorMessage")) {
            bundle.putString("errorMessage", (String) this.arguments.get("errorMessage"));
            return bundle;
        }
        bundle.putString("errorMessage", null);
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("errorMessage")) {
            b1Var.d("errorMessage", (String) this.arguments.get("errorMessage"));
            return b1Var;
        }
        b1Var.d("errorMessage", (Object) null);
        return b1Var;
    }

    public String toString() {
        return "PreCheckInErrorFragmentArgs{errorMessage=" + getErrorMessage() + "}";
    }

    private PreCheckInErrorFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(PreCheckInErrorFragmentArgs preCheckInErrorFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(preCheckInErrorFragmentArgs.arguments);
        }

        public PreCheckInErrorFragmentArgs build() {
            return new PreCheckInErrorFragmentArgs(this.arguments);
        }

        public String getErrorMessage() {
            return (String) this.arguments.get("errorMessage");
        }

        public Builder setErrorMessage(String str) {
            this.arguments.put("errorMessage", str);
            return this;
        }

        public Builder() {
            this.arguments = new HashMap();
        }
    }

    private PreCheckInErrorFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
