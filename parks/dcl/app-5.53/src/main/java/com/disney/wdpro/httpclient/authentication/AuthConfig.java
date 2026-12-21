package com.disney.wdpro.httpclient.authentication;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class AuthConfig {
    private final ProfileSecurityGuestController guestControllerVersion;
    private final String jwtValue;
    private final boolean ssoEnabled;

    public enum ProfileSecurityGuestController {
        VERSION_5,
        VERSION_4
    }

    private AuthConfig(Builder builder) {
        this.guestControllerVersion = builder.guestControllerVersion;
        this.ssoEnabled = builder.ssoEnabled;
        this.jwtValue = builder.jwtValue;
    }

    public ProfileSecurityGuestController getGuestControllerVersion() {
        return this.guestControllerVersion;
    }

    public boolean isSSOEnabled() {
        return this.ssoEnabled;
    }

    public String getJwtValue() {
        return this.jwtValue;
    }

    public static class Builder {
        private ProfileSecurityGuestController guestControllerVersion = ProfileSecurityGuestController.VERSION_5;
        private String jwtValue;
        private boolean ssoEnabled;

        public Builder withGuestControllerVersion(ProfileSecurityGuestController profileSecurityGuestController) {
            if (profileSecurityGuestController == null) {
                profileSecurityGuestController = ProfileSecurityGuestController.VERSION_5;
            }
            this.guestControllerVersion = profileSecurityGuestController;
            return this;
        }

        public Builder withSSO() {
            this.ssoEnabled = true;
            return this;
        }

        public Builder withJwt(String str) {
            this.jwtValue = str;
            return this;
        }

        public AuthConfig build() {
            return new AuthConfig(this);
        }
    }
}
