package com.go.disney.disneycruise.onboard.model;

import android.text.TextUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.google.gson.annotations.SerializedName;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ReservationInfo {
    private static final String ANDROID = "Android";

    @SerializedName("activationCode")
    private Long activationCode;

    @SerializedName("dateOfBirth")
    private String dateOfBirth;

    @SerializedName("deviceId")
    private String deviceId;

    @SerializedName("deviceToken")
    private String deviceToken;

    @SerializedName("deviceType")
    private String deviceType;

    @SerializedName("firstName")
    private String firstName;

    @SerializedName("lastName")
    private String lastName;

    @SerializedName("overrideDeviceConflict")
    private boolean overrideDeviceConflict;

    @SerializedName("pnEnvironment")
    private String pnEnvironment;

    @SerializedName("stateroom")
    private Long stateroom;

    public ReservationInfo(String deviceId, String deviceToken, String pnEnvironment) {
        if (!TextUtils.isEmpty(deviceToken)) {
            this.deviceToken = deviceToken;
            this.pnEnvironment = pnEnvironment;
        }
        this.deviceType = ANDROID;
        this.deviceId = deviceId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceToken() {
        return this.deviceToken;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public String getPnEnvironment() {
        return this.pnEnvironment;
    }

    public long getActivationCode() {
        return this.activationCode.longValue();
    }

    public String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public Long getStateroom() {
        return this.stateroom;
    }

    public boolean isOverrideDeviceConflict() {
        return this.overrideDeviceConflict;
    }

    public void setOverrideDeviceConflict(boolean overrideDeviceConflict) {
        this.overrideDeviceConflict = overrideDeviceConflict;
    }

    public void setUnderThirteenData(long activationCode) {
        this.activationCode = Long.valueOf(activationCode);
    }

    public void setThirteenPlusData(Date dateOfBirth, String firstName, String lastName, long stateroom) {
        this.dateOfBirth = DateUtils.formatLocalDate(dateOfBirth);
        this.firstName = firstName;
        this.lastName = lastName;
        this.stateroom = Long.valueOf(stateroom);
    }
}
