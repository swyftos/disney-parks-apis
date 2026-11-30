package com.disney.hkdlprofile.forgotpassword.views;

import android.os.Bundle;
import androidx.navigation.m1;
import com.disney.hkdlprofile.R;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ForgotPasswordVerifyFragmentDirections {

    public static class ActionForgotPasswordVerifyFragmentToForgotPasswordResetFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionForgotPasswordVerifyFragmentToForgotPasswordResetFragment actionForgotPasswordVerifyFragmentToForgotPasswordResetFragment = (ActionForgotPasswordVerifyFragmentToForgotPasswordResetFragment) obj;
            if (this.arguments.containsKey(SensitiveDataObfuscator.SharedKeys.ASSERTION) != actionForgotPasswordVerifyFragmentToForgotPasswordResetFragment.arguments.containsKey(SensitiveDataObfuscator.SharedKeys.ASSERTION)) {
                return false;
            }
            if (getAssertion() == null ? actionForgotPasswordVerifyFragmentToForgotPasswordResetFragment.getAssertion() != null : !getAssertion().equals(actionForgotPasswordVerifyFragmentToForgotPasswordResetFragment.getAssertion())) {
                return false;
            }
            if (this.arguments.containsKey("otpTo") != actionForgotPasswordVerifyFragmentToForgotPasswordResetFragment.arguments.containsKey("otpTo")) {
                return false;
            }
            if (getOtpTo() == null ? actionForgotPasswordVerifyFragmentToForgotPasswordResetFragment.getOtpTo() == null : getOtpTo().equals(actionForgotPasswordVerifyFragmentToForgotPasswordResetFragment.getOtpTo())) {
                return getActionId() == actionForgotPasswordVerifyFragmentToForgotPasswordResetFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_forgotPasswordVerifyFragment_to_forgotPasswordResetFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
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

        public int hashCode() {
            return (((((getAssertion() != null ? getAssertion().hashCode() : 0) + 31) * 31) + (getOtpTo() != null ? getOtpTo().hashCode() : 0)) * 31) + getActionId();
        }

        public ActionForgotPasswordVerifyFragmentToForgotPasswordResetFragment setAssertion(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"assertion\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(SensitiveDataObfuscator.SharedKeys.ASSERTION, str);
            return this;
        }

        public ActionForgotPasswordVerifyFragmentToForgotPasswordResetFragment setOtpTo(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("otpTo", str);
            return this;
        }

        public String toString() {
            return "ActionForgotPasswordVerifyFragmentToForgotPasswordResetFragment(actionId=" + getActionId() + "){assertion=" + getAssertion() + ", otpTo=" + getOtpTo() + "}";
        }

        private ActionForgotPasswordVerifyFragmentToForgotPasswordResetFragment(String str, String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"assertion\" is marked as non-null but was passed a null value.");
            }
            map.put(SensitiveDataObfuscator.SharedKeys.ASSERTION, str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
            }
            map.put("otpTo", str2);
        }
    }

    private ForgotPasswordVerifyFragmentDirections() {
    }

    public static ActionForgotPasswordVerifyFragmentToForgotPasswordResetFragment actionForgotPasswordVerifyFragmentToForgotPasswordResetFragment(String str, String str2) {
        return new ActionForgotPasswordVerifyFragmentToForgotPasswordResetFragment(str, str2);
    }
}
