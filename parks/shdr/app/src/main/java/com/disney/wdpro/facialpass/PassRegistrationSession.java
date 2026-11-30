package com.disney.wdpro.facialpass;

import com.disney.wdpro.facialpass.service.models.UserProfileData;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PassRegistrationSession {
    private static PassRegistrationSession instance = new PassRegistrationSession();
    private String restoreMiddleIdCardPhotoName;
    private String restoreMiddleIdCardPhotoPath;
    private String restoreMiddleSelfiePhotoName;
    private String restoreMiddleSelfiePhotoPath;
    private int restoreMiddleStartActivityResult;
    private UserProfileData restoreMiddleUserProfileData;

    private PassRegistrationSession() {
    }

    public static PassRegistrationSession getInstance() {
        return instance;
    }

    public String getRestoreMiddleIdCardPhotoName() {
        return this.restoreMiddleIdCardPhotoName;
    }

    public String getRestoreMiddleIdCardPhotoPath() {
        return this.restoreMiddleIdCardPhotoPath;
    }

    public void setRestoreMiddleIdCardPhotoName(String str) {
        this.restoreMiddleIdCardPhotoName = str;
    }

    public void setRestoreMiddleIdCardPhotoPath(String str) {
        this.restoreMiddleIdCardPhotoPath = str;
    }

    public void setRestoreMiddleSelfiePhotoName(String str) {
        this.restoreMiddleSelfiePhotoName = str;
    }

    public void setRestoreMiddleSelfiePhotoPath(String str) {
        this.restoreMiddleSelfiePhotoPath = str;
    }

    public void setRestoreMiddleStartActivityResult(int i) {
        this.restoreMiddleStartActivityResult = i;
    }

    public void setRestoreMiddleUserProfileData(UserProfileData userProfileData) {
        this.restoreMiddleUserProfileData = userProfileData;
    }
}
