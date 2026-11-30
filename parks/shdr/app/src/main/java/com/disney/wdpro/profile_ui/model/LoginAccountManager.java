package com.disney.wdpro.profile_ui.model;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.utils.ProfilePreference;
import com.disney.wdpro.service.model.ProfileData;
import com.google.gson.Gson;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class LoginAccountManager {
    private AuthenticationManager authManager;

    public class LoginAccount {
        private String avatar;
        private String countryCode;
        private String dateOfBirth;
        private String emailAddress;
        private String firstName;
        private Boolean isMember;
        private Boolean isRecommendToggleOn;
        private String isoCountryCode2;
        private String isoCountryCode2ForEmailUser;
        private String lastName;
        private ProfileData.LoginType loginType;
        private String phoneCodeForEmailUser;
        private String phoneNumber;
        private String phoneNumberForEmailUser;
        private String phoneNumberPrefix;
        private Integer shdrMktFamilyOptIn;
        private Integer shdrMktOptIn;

        public LoginAccount() {
        }

        public String getAvatar() {
            return this.avatar;
        }

        public String getCountryCode() {
            return this.countryCode;
        }

        public String getDateOfBirth() {
            return this.dateOfBirth;
        }

        public String getEmailAddress() {
            return this.emailAddress;
        }

        public String getFirstName() {
            return this.firstName;
        }

        public String getIsoCountryCode2() {
            return this.isoCountryCode2;
        }

        public String getIsoCountryCode2ForEmailUser() {
            return this.isoCountryCode2ForEmailUser;
        }

        public String getLastName() {
            return this.lastName;
        }

        public ProfileData.LoginType getLoginType() {
            return this.loginType;
        }

        public String getPhoneCodeForEmailUser() {
            return this.phoneCodeForEmailUser;
        }

        public String getPhoneNumber() {
            return this.phoneNumber;
        }

        public String getPhoneNumberForEmailUser() {
            return this.phoneNumberForEmailUser;
        }

        public String getPhoneNumberPrefix() {
            return this.phoneNumberPrefix;
        }

        public Boolean getRecommendToggleOn() {
            return this.isRecommendToggleOn;
        }

        public Integer getShdrMktFamilyOptIn() {
            return this.shdrMktFamilyOptIn;
        }

        public Integer getShdrMktOptIn() {
            return this.shdrMktOptIn;
        }

        public Boolean isMember() {
            return this.isMember;
        }

        public void setAvatar(String str) {
            this.avatar = str;
        }

        public void setCountryCode(String str) {
            this.countryCode = str;
        }

        public void setDateOfBirth(String str) {
            this.dateOfBirth = str;
        }

        public void setEmailAddress(String str) {
            this.emailAddress = str;
        }

        public void setFirstName(String str) {
            this.firstName = str;
        }

        public void setIsoCountryCode2(String str) {
            this.isoCountryCode2 = str;
        }

        public void setIsoCountryCode2ForEmailUser(String str) {
            this.isoCountryCode2ForEmailUser = str;
        }

        public void setLastName(String str) {
            this.lastName = str;
        }

        public void setLoginType(ProfileData.LoginType loginType) {
            this.loginType = loginType;
        }

        public void setMember(Boolean bool) {
            this.isMember = bool;
        }

        public void setPhoneCodeForEmailUser(String str) {
            this.phoneCodeForEmailUser = str;
        }

        public void setPhoneNumber(String str) {
            this.phoneNumber = str;
        }

        public void setPhoneNumberForEmailUser(String str) {
            this.phoneNumberForEmailUser = str;
        }

        public void setPhoneNumberPrefix(String str) {
            this.phoneNumberPrefix = str;
        }

        public void setRecommendToggleOn(Boolean bool) {
            this.isRecommendToggleOn = bool;
        }

        public void setShdrMktFamilyOptIn(Integer num) {
            this.shdrMktFamilyOptIn = num;
        }

        public void setShdrMktOptIn(Integer num) {
            this.shdrMktOptIn = num;
        }
    }

    @Inject
    public LoginAccountManager(AuthenticationManager authenticationManager) {
        this.authManager = authenticationManager;
    }

    private LoginAccount getLoginAccount() {
        String externalValue = this.authManager.getExternalValue(ProfilePreference.LOGIN_VALUE_KEY);
        return !TextUtils.isEmpty(externalValue) ? (LoginAccount) new Gson().fromJson(externalValue, LoginAccount.class) : new LoginAccount();
    }

    private void setLoginValue(LoginAccount loginAccount) {
        this.authManager.setExternalValue(ProfilePreference.LOGIN_VALUE_KEY, new Gson().toJson(loginAccount));
    }

    public void clearLoginAccount() {
        setLoginValue(new LoginAccount());
    }

    public String getAvatar() {
        return getLoginAccount().getAvatar();
    }

    public String getCountryCode(Context context) {
        String countryCode = getLoginAccount().getCountryCode();
        return !TextUtils.isEmpty(countryCode) ? countryCode : context.getResources().getString(R.string.profile_default_country);
    }

    public String getDateOfBirth() {
        return getLoginAccount().getDateOfBirth();
    }

    public String getEmailAddress() {
        return getLoginAccount().getEmailAddress();
    }

    public String getFirstName() {
        return getLoginAccount().getFirstName();
    }

    public String getIsoCountryCode2(Context context) {
        String isoCountryCode2 = getLoginAccount().getIsoCountryCode2();
        return !TextUtils.isEmpty(isoCountryCode2) ? isoCountryCode2 : context.getResources().getString(R.string.profile_default_country);
    }

    public String getIsoCountryCode2ForEmailUser(Context context) {
        String isoCountryCode2ForEmailUser = getLoginAccount().getIsoCountryCode2ForEmailUser();
        return !TextUtils.isEmpty(isoCountryCode2ForEmailUser) ? isoCountryCode2ForEmailUser : context.getResources().getString(R.string.profile_default_country);
    }

    public String getLastName() {
        return getLoginAccount().getLastName();
    }

    public ProfileData.LoginType getLoginType() {
        return getLoginAccount().getLoginType();
    }

    public Boolean getMemberStatus() {
        return getLoginAccount().isMember();
    }

    public String getPhoneCodeForEmailUser() {
        return getLoginAccount().getPhoneCodeForEmailUser();
    }

    public String getPhoneNumber() {
        return getLoginAccount().getPhoneNumber();
    }

    public String getPhoneNumberForEmailUser() {
        return getLoginAccount().getPhoneNumberForEmailUser();
    }

    public String getPhoneNumberPrefix(Context context) {
        String phoneNumberPrefix = getLoginAccount().getPhoneNumberPrefix();
        return !TextUtils.isEmpty(phoneNumberPrefix) ? phoneNumberPrefix : context.getResources().getString(R.string.profile_default_country_code);
    }

    public Boolean getRecommendToggleStatus() {
        return getLoginAccount().getRecommendToggleOn();
    }

    public Integer getShdrMktFamilyOptInStatus() {
        return getLoginAccount().getShdrMktFamilyOptIn();
    }

    public Integer getShdrMktOptInStatus() {
        return getLoginAccount().getShdrMktOptIn();
    }

    public void updateAvatar(String str) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setAvatar(str);
        setLoginValue(loginAccount);
    }

    public void updateCountryCode(String str) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setCountryCode(str);
        setLoginValue(loginAccount);
    }

    public void updateDateOfBirth(String str) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setDateOfBirth(str);
        setLoginValue(loginAccount);
    }

    public void updateEmailAddress(String str) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setEmailAddress(str);
        setLoginValue(loginAccount);
    }

    public void updateFirstName(String str) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setFirstName(str);
        setLoginValue(loginAccount);
    }

    public void updateIsoCountryCode2(String str) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setIsoCountryCode2(str);
        setLoginValue(loginAccount);
    }

    public void updateIsoCountryCode2ForEmailUser(String str) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setIsoCountryCode2ForEmailUser(str);
        setLoginValue(loginAccount);
    }

    public void updateLastName(String str) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setLastName(str);
        setLoginValue(loginAccount);
    }

    public void updateLoginType(ProfileData.LoginType loginType) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setLoginType(loginType);
        setLoginValue(loginAccount);
    }

    public void updateMemberStatus(Boolean bool) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setMember(bool);
        setLoginValue(loginAccount);
    }

    public void updatePhoneCodeForEmailUser(String str) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setPhoneCodeForEmailUser(str);
        setLoginValue(loginAccount);
    }

    public void updatePhoneNumber(String str) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setPhoneNumber(str);
        setLoginValue(loginAccount);
    }

    public void updatePhoneNumberForEmailUser(String str) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setPhoneNumberForEmailUser(str);
        setLoginValue(loginAccount);
    }

    public void updatePhoneNumberPrefix(String str) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setPhoneNumberPrefix(str);
        setLoginValue(loginAccount);
    }

    public void updateRecommendToggleStatus(Boolean bool) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setRecommendToggleOn(bool);
        setLoginValue(loginAccount);
    }

    public void updateShdrMktFamilyOptInStatus(Integer num) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setShdrMktFamilyOptIn(num);
        setLoginValue(loginAccount);
    }

    public void updateShdrMktOptInStatus(Integer num) {
        LoginAccount loginAccount = getLoginAccount();
        loginAccount.setShdrMktOptIn(num);
        setLoginValue(loginAccount);
    }
}
