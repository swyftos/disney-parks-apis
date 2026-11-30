package com.disney.wdpro.facialpass.service.models;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PassActivateRequest extends UploadBasePhotoRequest {
    private static String UPDATE_STATUS_TO = "activate";
    private boolean isDisabledPerson;
    private boolean isExistedInFR;
    private BaseProfileData profileData;
    private String updateStatusTo;

    public PassActivateRequest(PassUserInfo passUserInfo, BaseProfileData baseProfileData) {
        super(passUserInfo);
        this.isExistedInFR = true;
        this.isDisabledPerson = false;
        this.updateStatusTo = UPDATE_STATUS_TO;
        Preconditions.checkNotNull(baseProfileData, "profileData cannot be null.");
        this.profileData = baseProfileData;
    }

    public BaseProfileData getProfileData() {
        return this.profileData;
    }

    public String getUpdateStatusTo() {
        return this.updateStatusTo;
    }

    public boolean isDisabledPerson() {
        return this.isDisabledPerson;
    }

    public boolean isExistedInFR() {
        return this.isExistedInFR;
    }

    public void setDisabledPerson(boolean z) {
        this.isDisabledPerson = z;
    }

    public void setExistedInFR(boolean z) {
        this.isExistedInFR = z;
    }

    public void setProfileData(BaseProfileData baseProfileData) {
        this.profileData = baseProfileData;
    }

    public void setUpdateStatusTo(String str) {
        this.updateStatusTo = str;
    }
}
