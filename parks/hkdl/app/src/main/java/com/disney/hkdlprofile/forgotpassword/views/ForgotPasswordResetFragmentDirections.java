package com.disney.hkdlprofile.forgotpassword.views;

import android.os.Bundle;
import androidx.navigation.m1;
import com.disney.hkdlprofile.R;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ForgotPasswordResetFragmentDirections {

    public static class ActionForgotPasswordResetFragmentToForgotPasswordSuccessFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionForgotPasswordResetFragmentToForgotPasswordSuccessFragment actionForgotPasswordResetFragmentToForgotPasswordSuccessFragment = (ActionForgotPasswordResetFragmentToForgotPasswordSuccessFragment) obj;
            if (this.arguments.containsKey("otpTo") != actionForgotPasswordResetFragmentToForgotPasswordSuccessFragment.arguments.containsKey("otpTo")) {
                return false;
            }
            if (getOtpTo() == null ? actionForgotPasswordResetFragmentToForgotPasswordSuccessFragment.getOtpTo() == null : getOtpTo().equals(actionForgotPasswordResetFragmentToForgotPasswordSuccessFragment.getOtpTo())) {
                return getActionId() == actionForgotPasswordResetFragmentToForgotPasswordSuccessFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_forgotPasswordResetFragment_to_forgotPasswordSuccessFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("otpTo")) {
                bundle.putString("otpTo", (String) this.arguments.get("otpTo"));
            }
            return bundle;
        }

        public String getOtpTo() {
            return (String) this.arguments.get("otpTo");
        }

        public int hashCode() {
            return (((getOtpTo() != null ? getOtpTo().hashCode() : 0) + 31) * 31) + getActionId();
        }

        public ActionForgotPasswordResetFragmentToForgotPasswordSuccessFragment setOtpTo(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("otpTo", str);
            return this;
        }

        public String toString() {
            return "ActionForgotPasswordResetFragmentToForgotPasswordSuccessFragment(actionId=" + getActionId() + "){otpTo=" + getOtpTo() + "}";
        }

        private ActionForgotPasswordResetFragmentToForgotPasswordSuccessFragment(String str) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"otpTo\" is marked as non-null but was passed a null value.");
            }
            map.put("otpTo", str);
        }
    }

    private ForgotPasswordResetFragmentDirections() {
    }

    public static ActionForgotPasswordResetFragmentToForgotPasswordSuccessFragment actionForgotPasswordResetFragmentToForgotPasswordSuccessFragment(String str) {
        return new ActionForgotPasswordResetFragmentToForgotPasswordSuccessFragment(str);
    }
}
