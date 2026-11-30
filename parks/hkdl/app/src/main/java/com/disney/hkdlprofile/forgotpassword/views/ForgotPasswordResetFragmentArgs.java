package com.disney.hkdlprofile.forgotpassword.views;

import android.os.Bundle;
import androidx.lifecycle.b1;
import androidx.navigation.y;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ForgotPasswordResetFragmentArgs implements y {
    private final HashMap arguments;

    public static ForgotPasswordResetFragmentArgs fromBundle(Bundle bundle) {
        ForgotPasswordResetFragmentArgs forgotPasswordResetFragmentArgs = new ForgotPasswordResetFragmentArgs();
        bundle.setClassLoader(ForgotPasswordResetFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey(SensitiveDataObfuscator.SharedKeys.ASSERTION)) {
            throw new IllegalArgumentException("Required argument \"assertion\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString(SensitiveDataObfuscator.SharedKeys.ASSERTION);
        if (string == null) {
            throw new IllegalArgumentException("Argument \"assertion\" is marked as non-null but was passed a null value.");
        }
        forgotPasswordResetFragmentArgs.arguments.put(SensitiveDataObfuscator.SharedKeys.ASSERTION, string);
        if (!bundle.containsKey("otpTo")) {
            throw new IllegalArgumentException("Required argument \"otpTo\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("otpTo");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
        }
        forgotPasswordResetFragmentArgs.arguments.put("otpTo", string2);
        return forgotPasswordResetFragmentArgs;
    }

    public static ForgotPasswordResetFragmentArgs fromSavedStateHandle(b1 b1Var) {
        ForgotPasswordResetFragmentArgs forgotPasswordResetFragmentArgs = new ForgotPasswordResetFragmentArgs();
        if (!b1Var.a(SensitiveDataObfuscator.SharedKeys.ASSERTION)) {
            throw new IllegalArgumentException("Required argument \"assertion\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b(SensitiveDataObfuscator.SharedKeys.ASSERTION);
        if (str == null) {
            throw new IllegalArgumentException("Argument \"assertion\" is marked as non-null but was passed a null value.");
        }
        forgotPasswordResetFragmentArgs.arguments.put(SensitiveDataObfuscator.SharedKeys.ASSERTION, str);
        if (!b1Var.a("otpTo")) {
            throw new IllegalArgumentException("Required argument \"otpTo\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) b1Var.b("otpTo");
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
        }
        forgotPasswordResetFragmentArgs.arguments.put("otpTo", str2);
        return forgotPasswordResetFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ForgotPasswordResetFragmentArgs forgotPasswordResetFragmentArgs = (ForgotPasswordResetFragmentArgs) obj;
        if (this.arguments.containsKey(SensitiveDataObfuscator.SharedKeys.ASSERTION) != forgotPasswordResetFragmentArgs.arguments.containsKey(SensitiveDataObfuscator.SharedKeys.ASSERTION)) {
            return false;
        }
        if (getAssertion() == null ? forgotPasswordResetFragmentArgs.getAssertion() != null : !getAssertion().equals(forgotPasswordResetFragmentArgs.getAssertion())) {
            return false;
        }
        if (this.arguments.containsKey("otpTo") != forgotPasswordResetFragmentArgs.arguments.containsKey("otpTo")) {
            return false;
        }
        return getOtpTo() == null ? forgotPasswordResetFragmentArgs.getOtpTo() == null : getOtpTo().equals(forgotPasswordResetFragmentArgs.getOtpTo());
    }

    public String getAssertion() {
        return (String) this.arguments.get(SensitiveDataObfuscator.SharedKeys.ASSERTION);
    }

    public String getOtpTo() {
        return (String) this.arguments.get("otpTo");
    }

    public int hashCode() {
        return (((getAssertion() != null ? getAssertion().hashCode() : 0) + 31) * 31) + (getOtpTo() != null ? getOtpTo().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey(SensitiveDataObfuscator.SharedKeys.ASSERTION)) {
            bundle.putString(SensitiveDataObfuscator.SharedKeys.ASSERTION, (String) this.arguments.get(SensitiveDataObfuscator.SharedKeys.ASSERTION));
        }
        if (this.arguments.containsKey("otpTo")) {
            bundle.putString("otpTo", (String) this.arguments.get("otpTo"));
        }
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey(SensitiveDataObfuscator.SharedKeys.ASSERTION)) {
            b1Var.d(SensitiveDataObfuscator.SharedKeys.ASSERTION, (String) this.arguments.get(SensitiveDataObfuscator.SharedKeys.ASSERTION));
        }
        if (this.arguments.containsKey("otpTo")) {
            b1Var.d("otpTo", (String) this.arguments.get("otpTo"));
        }
        return b1Var;
    }

    public String toString() {
        return "ForgotPasswordResetFragmentArgs{assertion=" + getAssertion() + ", otpTo=" + getOtpTo() + "}";
    }

    private ForgotPasswordResetFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(ForgotPasswordResetFragmentArgs forgotPasswordResetFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(forgotPasswordResetFragmentArgs.arguments);
        }

        public ForgotPasswordResetFragmentArgs build() {
            return new ForgotPasswordResetFragmentArgs(this.arguments);
        }

        public String getAssertion() {
            return (String) this.arguments.get(SensitiveDataObfuscator.SharedKeys.ASSERTION);
        }

        public String getOtpTo() {
            return (String) this.arguments.get("otpTo");
        }

        public Builder setAssertion(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"assertion\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(SensitiveDataObfuscator.SharedKeys.ASSERTION, str);
            return this;
        }

        public Builder setOtpTo(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("otpTo", str);
            return this;
        }

        public Builder(String str, String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str != null) {
                map.put(SensitiveDataObfuscator.SharedKeys.ASSERTION, str);
                if (str2 != null) {
                    map.put("otpTo", str2);
                    return;
                }
                throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Argument \"assertion\" is marked as non-null but was passed a null value.");
        }
    }

    private ForgotPasswordResetFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
