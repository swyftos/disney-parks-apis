package com.disney.hkdlprofile.forgotpassword.views;

import android.os.Bundle;
import androidx.navigation.m1;
import com.disney.hkdlprofile.R;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ForgotPasswordFragmentDirections {

    public static class ActionForgotPasswordFragmentToForgotPasswordVerifyFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionForgotPasswordFragmentToForgotPasswordVerifyFragment actionForgotPasswordFragmentToForgotPasswordVerifyFragment = (ActionForgotPasswordFragmentToForgotPasswordVerifyFragment) obj;
            if (this.arguments.containsKey("areaCode") != actionForgotPasswordFragmentToForgotPasswordVerifyFragment.arguments.containsKey("areaCode")) {
                return false;
            }
            if (getAreaCode() == null ? actionForgotPasswordFragmentToForgotPasswordVerifyFragment.getAreaCode() != null : !getAreaCode().equals(actionForgotPasswordFragmentToForgotPasswordVerifyFragment.getAreaCode())) {
                return false;
            }
            if (this.arguments.containsKey("userInput") != actionForgotPasswordFragmentToForgotPasswordVerifyFragment.arguments.containsKey("userInput")) {
                return false;
            }
            if (getUserInput() == null ? actionForgotPasswordFragmentToForgotPasswordVerifyFragment.getUserInput() != null : !getUserInput().equals(actionForgotPasswordFragmentToForgotPasswordVerifyFragment.getUserInput())) {
                return false;
            }
            if (this.arguments.containsKey(SensitiveDataObfuscator.SharedKeys.ASSERTION) != actionForgotPasswordFragmentToForgotPasswordVerifyFragment.arguments.containsKey(SensitiveDataObfuscator.SharedKeys.ASSERTION)) {
                return false;
            }
            if (getAssertion() == null ? actionForgotPasswordFragmentToForgotPasswordVerifyFragment.getAssertion() != null : !getAssertion().equals(actionForgotPasswordFragmentToForgotPasswordVerifyFragment.getAssertion())) {
                return false;
            }
            if (this.arguments.containsKey("otpTo") != actionForgotPasswordFragmentToForgotPasswordVerifyFragment.arguments.containsKey("otpTo")) {
                return false;
            }
            if (getOtpTo() == null ? actionForgotPasswordFragmentToForgotPasswordVerifyFragment.getOtpTo() == null : getOtpTo().equals(actionForgotPasswordFragmentToForgotPasswordVerifyFragment.getOtpTo())) {
                return getActionId() == actionForgotPasswordFragmentToForgotPasswordVerifyFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_forgotPasswordFragment_to_forgotPasswordVerifyFragment;
        }

        public String getAreaCode() {
            return (String) this.arguments.get("areaCode");
        }

        public Bundle getArguments() {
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
            return (((((((((getAreaCode() != null ? getAreaCode().hashCode() : 0) + 31) * 31) + (getUserInput() != null ? getUserInput().hashCode() : 0)) * 31) + (getAssertion() != null ? getAssertion().hashCode() : 0)) * 31) + (getOtpTo() != null ? getOtpTo().hashCode() : 0)) * 31) + getActionId();
        }

        public ActionForgotPasswordFragmentToForgotPasswordVerifyFragment setAreaCode(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"areaCode\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("areaCode", str);
            return this;
        }

        public ActionForgotPasswordFragmentToForgotPasswordVerifyFragment setAssertion(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"assertion\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(SensitiveDataObfuscator.SharedKeys.ASSERTION, str);
            return this;
        }

        public ActionForgotPasswordFragmentToForgotPasswordVerifyFragment setOtpTo(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("otpTo", str);
            return this;
        }

        public ActionForgotPasswordFragmentToForgotPasswordVerifyFragment setUserInput(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"userInput\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("userInput", str);
            return this;
        }

        public String toString() {
            return "ActionForgotPasswordFragmentToForgotPasswordVerifyFragment(actionId=" + getActionId() + "){areaCode=" + getAreaCode() + ", userInput=" + getUserInput() + ", assertion=" + getAssertion() + ", otpTo=" + getOtpTo() + "}";
        }

        private ActionForgotPasswordFragmentToForgotPasswordVerifyFragment(String str, String str2, String str3, String str4) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"areaCode\" is marked as non-null but was passed a null value.");
            }
            map.put("areaCode", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"userInput\" is marked as non-null but was passed a null value.");
            }
            map.put("userInput", str2);
            if (str3 == null) {
                throw new IllegalArgumentException("Argument \"assertion\" is marked as non-null but was passed a null value.");
            }
            map.put(SensitiveDataObfuscator.SharedKeys.ASSERTION, str3);
            if (str4 == null) {
                throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
            }
            map.put("otpTo", str4);
        }
    }

    private ForgotPasswordFragmentDirections() {
    }

    public static ActionForgotPasswordFragmentToForgotPasswordVerifyFragment actionForgotPasswordFragmentToForgotPasswordVerifyFragment(String str, String str2, String str3, String str4) {
        return new ActionForgotPasswordFragmentToForgotPasswordVerifyFragment(str, str2, str3, str4);
    }
}
