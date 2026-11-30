package com.disney.wdpro.service.model;

import java.util.Base64;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class UserBaseInfoResponse {
    private String code;
    private UserBaseInfoData data;
    private String msg;

    public class UserBaseInfoData {
        private String areaNumber;
        private String avatarId;
        private String dateOfBirth;
        private String email;
        private String firstName;
        private String lastName;
        private String mobile;
        private String mobileCountryISO2;
        private boolean passwordSet;
        private boolean personalizedOptIn;
        private String provinceCode;
        private String provinceName;
        private String residenceCountryISO2;
        private String residenceCountryName;
        private int shdrMktFamilyOptIn;
        private int shdrMktOptIn;
        private String swid;

        public UserBaseInfoData() {
        }

        private String decodeToString(String str) {
            return (str == null || UserBaseInfoResponse$UserBaseInfoData$$ExternalSyntheticBackport0.m(str)) ? str : new String(Base64.getDecoder().decode(str));
        }

        public String getAreaNumber() {
            return decodeToString(this.areaNumber);
        }

        public String getAvatarId() {
            return this.avatarId;
        }

        public String getDateOfBirth() {
            return decodeToString(this.dateOfBirth);
        }

        public String getEmail() {
            return decodeToString(this.email);
        }

        public String getFirstName() {
            return decodeToString(this.firstName);
        }

        public String getLastName() {
            return decodeToString(this.lastName);
        }

        public String getMobile() {
            return decodeToString(this.mobile);
        }

        public String getMobileCountryISO2() {
            return decodeToString(this.mobileCountryISO2);
        }

        public String getProvinceCode() {
            return decodeToString(this.provinceCode);
        }

        public String getProvinceName() {
            return decodeToString(this.provinceName);
        }

        public String getResidenceCountryISO2() {
            return decodeToString(this.residenceCountryISO2);
        }

        public String getResidenceCountryName() {
            return decodeToString(this.residenceCountryName);
        }

        public int getShdrMktFamilyOptIn() {
            return this.shdrMktFamilyOptIn;
        }

        public int getShdrMktOptIn() {
            return this.shdrMktOptIn;
        }

        public String getSwid() {
            return this.swid;
        }

        public boolean isPasswordSet() {
            return this.passwordSet;
        }

        public boolean isPersonalizedOptIn() {
            return this.personalizedOptIn;
        }

        public void setAreaNumber(String str) {
            this.areaNumber = str;
        }

        public void setAvatarId(String str) {
            this.avatarId = str;
        }

        public void setDateOfBirth(String str) {
            this.dateOfBirth = str;
        }

        public void setEmail(String str) {
            this.email = str;
        }

        public void setFirstName(String str) {
            this.firstName = str;
        }

        public void setLastName(String str) {
            this.lastName = str;
        }

        public void setMobile(String str) {
            this.mobile = str;
        }

        public void setMobileCountryISO2(String str) {
            this.mobileCountryISO2 = str;
        }

        public void setPasswordSet(boolean z) {
            this.passwordSet = z;
        }

        public void setPersonalizedOptIn(boolean z) {
            this.personalizedOptIn = z;
        }

        public void setProvinceCode(String str) {
            this.provinceCode = str;
        }

        public void setProvinceName(String str) {
            this.provinceName = str;
        }

        public void setResidenceCountryISO2(String str) {
            this.residenceCountryISO2 = str;
        }

        public void setResidenceCountryName(String str) {
            this.residenceCountryName = str;
        }

        public void setShdrMktFamilyOptIn(int i) {
            this.shdrMktFamilyOptIn = i;
        }

        public void setShdrMktOptIn(int i) {
            this.shdrMktOptIn = i;
        }

        public void setSwid(String str) {
            this.swid = str;
        }
    }

    public String getCode() {
        return this.code;
    }

    public UserBaseInfoData getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setData(UserBaseInfoData userBaseInfoData) {
        this.data = userBaseInfoData;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
