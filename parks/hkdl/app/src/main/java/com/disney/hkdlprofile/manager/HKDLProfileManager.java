package com.disney.hkdlprofile.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface HKDLProfileManager {

    public static class CreateAccountDataEvent extends t<String> {
    }

    public static class ErrorDataEvent extends t<Void> {
    }

    public static class FetchUserAccessEvent extends t<Void> {
        private String accessToken;
        private AccessTokenStatus accessTokenStatus;
        private String swid;

        public String getAccessToken() {
            return this.accessToken;
        }

        public AccessTokenStatus getAccessTokenStatus() {
            return this.accessTokenStatus;
        }

        public String getSwid() {
            return this.swid;
        }

        public void setAccessToken(String str) {
            this.accessToken = str;
        }

        public void setAccessTokenStatus(AccessTokenStatus accessTokenStatus) {
            this.accessTokenStatus = accessTokenStatus;
        }

        public void setSwid(String str) {
            this.swid = str;
        }
    }

    public static class JWTDataEvent extends t<String> {
    }

    public static class JWTEvent extends t<String> {
    }

    public static class LoginDataEvent extends t<String> {
        private boolean accountLocked;
        private boolean accountSecurityLocked;
        private boolean gatedAgeBand;
        private String statusCode;
        private boolean wrongCredentials;

        public String getStatusCode() {
            return this.statusCode;
        }

        public boolean hasWrongCredentials() {
            return this.wrongCredentials;
        }

        public boolean isAccountLocked() {
            return this.accountLocked;
        }

        public boolean isAccountSecurityLocked() {
            return this.accountSecurityLocked;
        }

        public boolean isGatedAgeBand() {
            return this.gatedAgeBand;
        }

        public void setAccountLocked(boolean z) {
            this.accountLocked = z;
        }

        public void setAccountSecurityLocked(boolean z) {
            this.accountSecurityLocked = z;
        }

        public void setGatedAgeBand(boolean z) {
            this.gatedAgeBand = z;
        }

        public void setStatusCode(String str) {
            this.statusCode = str;
        }

        public void setWrongCredentials(boolean z) {
            this.wrongCredentials = z;
        }
    }

    public static class LogoutDataEvent extends t<Void> {
    }

    public static class OneIdCreateAccountEvent extends t<String> {
    }

    public static class OneIdLoginEvent extends t<String> {
    }

    public static class UpdateAccountEvent extends t<Void> {
        private boolean existingAccount;
        private boolean invalidBillingAddress;
        private boolean invalidShippingAddress;
        private boolean invalidValueFilthy;

        public boolean isExistingAccount() {
            return this.existingAccount;
        }

        public boolean isInvalidBillingAddress() {
            return this.invalidBillingAddress;
        }

        public boolean isInvalidShippingAddress() {
            return this.invalidShippingAddress;
        }

        public boolean isInvalidValueFilthy() {
            return this.invalidValueFilthy;
        }

        public void setExistingAccount(boolean z) {
            this.existingAccount = z;
        }

        public void setInvalidBillingAddress(boolean z) {
            this.invalidBillingAddress = z;
        }

        public void setInvalidShippingAddress(boolean z) {
            this.invalidShippingAddress = z;
        }

        public void setInvalidValueFilthy(boolean z) {
            this.invalidValueFilthy = z;
        }
    }

    public static class UpdateAvatarEvent extends t<Void> {
    }

    @Deprecated
    JWTEvent getJwt();

    JWTEvent getJwt(String str);

    void logoutUser();
}
