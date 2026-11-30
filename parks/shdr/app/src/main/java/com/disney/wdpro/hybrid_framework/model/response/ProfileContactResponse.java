package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ProfileContactResponse extends HybridResponse implements Serializable {
    private static final long serialVersionUID = 1;
    private String avatar;
    private String countryCode;
    private String email;
    private String firstName;
    private String guestToken;
    private boolean hasFirstName;
    private boolean hasLastName;
    private Boolean isRecommendToggleOn;
    private String isoCountryCode2;
    private String lastName;
    private String mobileAreaNum;
    private String mobileCountryISO2;
    private String phoneNumber;
    private String profileId;
    private String profilePhoneCode;
    private String profilePhoneNumber;
    private String refreshToken;

    public static class Builder {
        private String avatar;
        private String countryCode;
        private String email;
        private String firstName;
        private boolean hasFirstName;
        private boolean hasLastName;
        private Boolean isRecommendToggleOn;
        private String isoCountryCode2;
        private String lastName;
        private String mobileAreaNum;
        private String mobileCountryISO2;
        private String phoneNumber;
        private String profileId;
        private String profilePhoneCode;
        private String profilePhoneNumber;

        public ProfileContactResponse build() {
            return new ProfileContactResponse(this);
        }

        public Builder setAvatar(String str) {
            this.avatar = str;
            return this;
        }

        public Builder setCountryCode(String str) {
            this.countryCode = str;
            return this;
        }

        public Builder setEmail(String str) {
            this.email = str;
            return this;
        }

        public Builder setFirstName(String str) {
            this.firstName = str;
            return this;
        }

        public Builder setHasFirstName(boolean z) {
            this.hasFirstName = z;
            return this;
        }

        public Builder setHasLastName(boolean z) {
            this.hasLastName = z;
            return this;
        }

        public Builder setIsoCountryCode2(String str) {
            this.isoCountryCode2 = str;
            return this;
        }

        public Builder setLastName(String str) {
            this.lastName = str;
            return this;
        }

        public Builder setMobileAreaNum(String str) {
            this.mobileAreaNum = str;
            return this;
        }

        public Builder setMobileCountryiSO2(String str) {
            this.mobileCountryISO2 = str;
            return this;
        }

        public Builder setPhoneNumber(String str) {
            this.phoneNumber = str;
            return this;
        }

        public Builder setProfileId(String str) {
            this.profileId = str;
            return this;
        }

        public Builder setProfilePhoneCode(String str) {
            this.profilePhoneCode = str;
            return this;
        }

        public Builder setProfilePhoneNumber(String str) {
            this.profilePhoneNumber = str;
            return this;
        }

        public Builder setRecommendToggleStatus(Boolean bool) {
            this.isRecommendToggleOn = bool;
            return this;
        }
    }

    private ProfileContactResponse(Builder builder) {
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.email = builder.email;
        this.profileId = builder.profileId;
        this.avatar = builder.avatar;
        this.countryCode = builder.countryCode;
        this.phoneNumber = builder.phoneNumber;
        this.hasFirstName = builder.hasFirstName;
        this.hasLastName = builder.hasLastName;
        this.profilePhoneCode = builder.profilePhoneCode;
        this.profilePhoneNumber = builder.profilePhoneNumber;
        this.isoCountryCode2 = builder.isoCountryCode2;
        this.mobileCountryISO2 = builder.mobileCountryISO2;
        this.mobileAreaNum = builder.mobileAreaNum;
        this.isRecommendToggleOn = builder.isRecommendToggleOn;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getEmail() {
        return this.email;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getGuestToken() {
        return this.guestToken;
    }

    public String getIsoCountryCode2() {
        return this.isoCountryCode2;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getMobileAreaNum() {
        return this.mobileAreaNum;
    }

    public String getMobileCountryiSO2() {
        return this.mobileCountryISO2;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public String getProfilePhoneCode() {
        return this.profilePhoneCode;
    }

    public String getProfilePhoneNumber() {
        return this.profilePhoneNumber;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public boolean isRecommendToggleOn() {
        return this.isRecommendToggleOn.booleanValue();
    }

    public void setGuestToken(String str) {
        this.guestToken = str;
    }

    public void setRefreshToken(String str) {
        this.refreshToken = str;
    }
}
