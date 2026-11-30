package com.disney.hkdlprofile.forgotpassword.views;

import android.os.Bundle;
import androidx.lifecycle.b1;
import androidx.navigation.y;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ForgotPasswordVerifyFragmentArgs implements y {
    private final HashMap arguments;

    public static ForgotPasswordVerifyFragmentArgs fromBundle(Bundle bundle) {
        ForgotPasswordVerifyFragmentArgs forgotPasswordVerifyFragmentArgs = new ForgotPasswordVerifyFragmentArgs();
        bundle.setClassLoader(ForgotPasswordVerifyFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("areaCode")) {
            throw new IllegalArgumentException("Required argument \"areaCode\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("areaCode");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"areaCode\" is marked as non-null but was passed a null value.");
        }
        forgotPasswordVerifyFragmentArgs.arguments.put("areaCode", string);
        if (!bundle.containsKey("userInput")) {
            throw new IllegalArgumentException("Required argument \"userInput\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("userInput");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"userInput\" is marked as non-null but was passed a null value.");
        }
        forgotPasswordVerifyFragmentArgs.arguments.put("userInput", string2);
        if (!bundle.containsKey(SensitiveDataObfuscator.SharedKeys.ASSERTION)) {
            throw new IllegalArgumentException("Required argument \"assertion\" is missing and does not have an android:defaultValue");
        }
        String string3 = bundle.getString(SensitiveDataObfuscator.SharedKeys.ASSERTION);
        if (string3 == null) {
            throw new IllegalArgumentException("Argument \"assertion\" is marked as non-null but was passed a null value.");
        }
        forgotPasswordVerifyFragmentArgs.arguments.put(SensitiveDataObfuscator.SharedKeys.ASSERTION, string3);
        if (!bundle.containsKey("otpTo")) {
            throw new IllegalArgumentException("Required argument \"otpTo\" is missing and does not have an android:defaultValue");
        }
        String string4 = bundle.getString("otpTo");
        if (string4 == null) {
            throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
        }
        forgotPasswordVerifyFragmentArgs.arguments.put("otpTo", string4);
        return forgotPasswordVerifyFragmentArgs;
    }

    public static ForgotPasswordVerifyFragmentArgs fromSavedStateHandle(b1 b1Var) {
        ForgotPasswordVerifyFragmentArgs forgotPasswordVerifyFragmentArgs = new ForgotPasswordVerifyFragmentArgs();
        if (!b1Var.a("areaCode")) {
            throw new IllegalArgumentException("Required argument \"areaCode\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b("areaCode");
        if (str == null) {
            throw new IllegalArgumentException("Argument \"areaCode\" is marked as non-null but was passed a null value.");
        }
        forgotPasswordVerifyFragmentArgs.arguments.put("areaCode", str);
        if (!b1Var.a("userInput")) {
            throw new IllegalArgumentException("Required argument \"userInput\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) b1Var.b("userInput");
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"userInput\" is marked as non-null but was passed a null value.");
        }
        forgotPasswordVerifyFragmentArgs.arguments.put("userInput", str2);
        if (!b1Var.a(SensitiveDataObfuscator.SharedKeys.ASSERTION)) {
            throw new IllegalArgumentException("Required argument \"assertion\" is missing and does not have an android:defaultValue");
        }
        String str3 = (String) b1Var.b(SensitiveDataObfuscator.SharedKeys.ASSERTION);
        if (str3 == null) {
            throw new IllegalArgumentException("Argument \"assertion\" is marked as non-null but was passed a null value.");
        }
        forgotPasswordVerifyFragmentArgs.arguments.put(SensitiveDataObfuscator.SharedKeys.ASSERTION, str3);
        if (!b1Var.a("otpTo")) {
            throw new IllegalArgumentException("Required argument \"otpTo\" is missing and does not have an android:defaultValue");
        }
        String str4 = (String) b1Var.b("otpTo");
        if (str4 == null) {
            throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
        }
        forgotPasswordVerifyFragmentArgs.arguments.put("otpTo", str4);
        return forgotPasswordVerifyFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ForgotPasswordVerifyFragmentArgs forgotPasswordVerifyFragmentArgs = (ForgotPasswordVerifyFragmentArgs) obj;
        if (this.arguments.containsKey("areaCode") != forgotPasswordVerifyFragmentArgs.arguments.containsKey("areaCode")) {
            return false;
        }
        if (getAreaCode() == null ? forgotPasswordVerifyFragmentArgs.getAreaCode() != null : !getAreaCode().equals(forgotPasswordVerifyFragmentArgs.getAreaCode())) {
            return false;
        }
        if (this.arguments.containsKey("userInput") != forgotPasswordVerifyFragmentArgs.arguments.containsKey("userInput")) {
            return false;
        }
        if (getUserInput() == null ? forgotPasswordVerifyFragmentArgs.getUserInput() != null : !getUserInput().equals(forgotPasswordVerifyFragmentArgs.getUserInput())) {
            return false;
        }
        if (this.arguments.containsKey(SensitiveDataObfuscator.SharedKeys.ASSERTION) != forgotPasswordVerifyFragmentArgs.arguments.containsKey(SensitiveDataObfuscator.SharedKeys.ASSERTION)) {
            return false;
        }
        if (getAssertion() == null ? forgotPasswordVerifyFragmentArgs.getAssertion() != null : !getAssertion().equals(forgotPasswordVerifyFragmentArgs.getAssertion())) {
            return false;
        }
        if (this.arguments.containsKey("otpTo") != forgotPasswordVerifyFragmentArgs.arguments.containsKey("otpTo")) {
            return false;
        }
        return getOtpTo() == null ? forgotPasswordVerifyFragmentArgs.getOtpTo() == null : getOtpTo().equals(forgotPasswordVerifyFragmentArgs.getOtpTo());
    }

    public String getAreaCode() {
        return (String) this.arguments.get("areaCode");
    }

    public String getAssertion() {
        return (String) this.arguments.get(SensitiveDataObfuscator.SharedKeys.ASSERTION);
    }

    public String getOtpTo() {
        return (String) this.arguments.get("otpTo");
    }

    public String getUserInput() {
        return (String) this.arguments.get("userInput");
    }

    public int hashCode() {
        return (((((((getAreaCode() != null ? getAreaCode().hashCode() : 0) + 31) * 31) + (getUserInput() != null ? getUserInput().hashCode() : 0)) * 31) + (getAssertion() != null ? getAssertion().hashCode() : 0)) * 31) + (getOtpTo() != null ? getOtpTo().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("areaCode")) {
            bundle.putString("areaCode", (String) this.arguments.get("areaCode"));
        }
        if (this.arguments.containsKey("userInput")) {
            bundle.putString("userInput", (String) this.arguments.get("userInput"));
        }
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
        if (this.arguments.containsKey("areaCode")) {
            b1Var.d("areaCode", (String) this.arguments.get("areaCode"));
        }
        if (this.arguments.containsKey("userInput")) {
            b1Var.d("userInput", (String) this.arguments.get("userInput"));
        }
        if (this.arguments.containsKey(SensitiveDataObfuscator.SharedKeys.ASSERTION)) {
            b1Var.d(SensitiveDataObfuscator.SharedKeys.ASSERTION, (String) this.arguments.get(SensitiveDataObfuscator.SharedKeys.ASSERTION));
        }
        if (this.arguments.containsKey("otpTo")) {
            b1Var.d("otpTo", (String) this.arguments.get("otpTo"));
        }
        return b1Var;
    }

    public String toString() {
        return "ForgotPasswordVerifyFragmentArgs{areaCode=" + getAreaCode() + ", userInput=" + getUserInput() + ", assertion=" + getAssertion() + ", otpTo=" + getOtpTo() + "}";
    }

    private ForgotPasswordVerifyFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(ForgotPasswordVerifyFragmentArgs forgotPasswordVerifyFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(forgotPasswordVerifyFragmentArgs.arguments);
        }

        public ForgotPasswordVerifyFragmentArgs build() {
            return new ForgotPasswordVerifyFragmentArgs(this.arguments);
        }

        public String getAreaCode() {
            return (String) this.arguments.get("areaCode");
        }

        public String getAssertion() {
            return (String) this.arguments.get(SensitiveDataObfuscator.SharedKeys.ASSERTION);
        }

        public String getOtpTo() {
            return (String) this.arguments.get("otpTo");
        }

        public String getUserInput() {
            return (String) this.arguments.get("userInput");
        }

        public Builder setAreaCode(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"areaCode\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("areaCode", str);
            return this;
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

        public Builder setUserInput(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"userInput\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("userInput", str);
            return this;
        }

        public Builder(String str, String str2, String str3, String str4) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str != null) {
                map.put("areaCode", str);
                if (str2 != null) {
                    map.put("userInput", str2);
                    if (str3 != null) {
                        map.put(SensitiveDataObfuscator.SharedKeys.ASSERTION, str3);
                        if (str4 != null) {
                            map.put("otpTo", str4);
                            return;
                        }
                        throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
                    }
                    throw new IllegalArgumentException("Argument \"assertion\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Argument \"userInput\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Argument \"areaCode\" is marked as non-null but was passed a null value.");
        }
    }

    private ForgotPasswordVerifyFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
