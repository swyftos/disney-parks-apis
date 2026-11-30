package com.disney.hkdlprofile.forgotpassword.views;

import android.os.Bundle;
import androidx.lifecycle.b1;
import androidx.navigation.y;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ForgotPasswordSuccessFragmentArgs implements y {
    private final HashMap arguments;

    public static ForgotPasswordSuccessFragmentArgs fromBundle(Bundle bundle) {
        ForgotPasswordSuccessFragmentArgs forgotPasswordSuccessFragmentArgs = new ForgotPasswordSuccessFragmentArgs();
        bundle.setClassLoader(ForgotPasswordSuccessFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("otpTo")) {
            throw new IllegalArgumentException("Required argument \"otpTo\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("otpTo");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
        }
        forgotPasswordSuccessFragmentArgs.arguments.put("otpTo", string);
        return forgotPasswordSuccessFragmentArgs;
    }

    public static ForgotPasswordSuccessFragmentArgs fromSavedStateHandle(b1 b1Var) {
        ForgotPasswordSuccessFragmentArgs forgotPasswordSuccessFragmentArgs = new ForgotPasswordSuccessFragmentArgs();
        if (!b1Var.a("otpTo")) {
            throw new IllegalArgumentException("Required argument \"otpTo\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b("otpTo");
        if (str == null) {
            throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
        }
        forgotPasswordSuccessFragmentArgs.arguments.put("otpTo", str);
        return forgotPasswordSuccessFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ForgotPasswordSuccessFragmentArgs forgotPasswordSuccessFragmentArgs = (ForgotPasswordSuccessFragmentArgs) obj;
        if (this.arguments.containsKey("otpTo") != forgotPasswordSuccessFragmentArgs.arguments.containsKey("otpTo")) {
            return false;
        }
        return getOtpTo() == null ? forgotPasswordSuccessFragmentArgs.getOtpTo() == null : getOtpTo().equals(forgotPasswordSuccessFragmentArgs.getOtpTo());
    }

    public String getOtpTo() {
        return (String) this.arguments.get("otpTo");
    }

    public int hashCode() {
        return 31 + (getOtpTo() != null ? getOtpTo().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("otpTo")) {
            bundle.putString("otpTo", (String) this.arguments.get("otpTo"));
        }
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("otpTo")) {
            b1Var.d("otpTo", (String) this.arguments.get("otpTo"));
        }
        return b1Var;
    }

    public String toString() {
        return "ForgotPasswordSuccessFragmentArgs{otpTo=" + getOtpTo() + "}";
    }

    private ForgotPasswordSuccessFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(ForgotPasswordSuccessFragmentArgs forgotPasswordSuccessFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(forgotPasswordSuccessFragmentArgs.arguments);
        }

        public ForgotPasswordSuccessFragmentArgs build() {
            return new ForgotPasswordSuccessFragmentArgs(this.arguments);
        }

        public String getOtpTo() {
            return (String) this.arguments.get("otpTo");
        }

        public Builder setOtpTo(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("otpTo", str);
            return this;
        }

        public Builder(String str) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str != null) {
                map.put("otpTo", str);
                return;
            }
            throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
        }
    }

    private ForgotPasswordSuccessFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
