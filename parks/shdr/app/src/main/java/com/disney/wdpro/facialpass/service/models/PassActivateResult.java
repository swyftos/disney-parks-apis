package com.disney.wdpro.facialpass.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.Utils.FacialAnalyticsUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PassActivateResult implements Parcelable {
    public static final Parcelable.Creator<PassActivateResult> CREATOR = new Parcelable.Creator<PassActivateResult>() { // from class: com.disney.wdpro.facialpass.service.models.PassActivateResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PassActivateResult createFromParcel(Parcel parcel) {
            return new PassActivateResult(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PassActivateResult[] newArray(int i) {
            return new PassActivateResult[i];
        }
    };
    private AnnualPass annualPass;
    private String cardFootBgUrl;
    private String cardHeadBgUrl;
    private String confirmationId;
    private String contentColor;
    private boolean isAnnualPassActivatedFailed;
    private boolean isLastPass;
    private boolean isRealNameType;
    private boolean isTravelPermit;
    private String productName;
    private BaseProfileData profileData;
    private String profileFileName;
    private String profileFilePath;
    private String registeredIdType;
    private String selectedPassType;

    protected PassActivateResult(Parcel parcel) {
        this.isLastPass = parcel.readByte() != 0;
        this.profileFileName = parcel.readString();
        this.profileFilePath = parcel.readString();
        this.annualPass = (AnnualPass) parcel.readParcelable(AnnualPass.class.getClassLoader());
        this.registeredIdType = parcel.readString();
        this.profileData = (BaseProfileData) parcel.readParcelable(BaseProfileData.class.getClassLoader());
        this.confirmationId = parcel.readString();
        this.isTravelPermit = parcel.readByte() != 0;
        this.productName = parcel.readString();
        this.isAnnualPassActivatedFailed = parcel.readByte() != 0;
        this.isRealNameType = parcel.readByte() != 0;
        this.selectedPassType = parcel.readString();
        this.cardHeadBgUrl = parcel.readString();
        this.cardFootBgUrl = parcel.readString();
        this.contentColor = parcel.readString();
    }

    public PassActivateResult(AnnualPass annualPass) {
        this.annualPass = annualPass;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AnnualPass getAnnualPass() {
        return this.annualPass;
    }

    public String getCardFootBgUrl() {
        return this.cardFootBgUrl;
    }

    public String getCardHeadBgUrl() {
        return this.cardHeadBgUrl;
    }

    public String getConfirmationId() {
        return this.confirmationId;
    }

    public String getContentColor() {
        return this.contentColor;
    }

    public String getGuestEndNumber(int i) {
        if (TextUtils.isEmpty(this.profileData.getGuestNumber())) {
            return null;
        }
        int length = this.profileData.getGuestNumber().length();
        return this.profileData.getGuestNumber().substring(length <= i ? 0 : length - i, length);
    }

    public String getProductName() {
        return this.productName;
    }

    public BaseProfileData getProfileData() {
        return this.profileData;
    }

    public String getProfileFileName() {
        return this.profileFileName;
    }

    public String getProfileFilePath() {
        return this.profileFilePath;
    }

    public String getRegisteredIdType(boolean z) {
        return (FacialPassConstants.RegisterType.isMatch(this.registeredIdType, FacialPassConstants.RegisterType.ID_CARD) && z) ? FacialAnalyticsUtils.ANALYTICS_ID_TYPE_GOVID : this.registeredIdType;
    }

    public String getSelectedPassType() {
        return this.selectedPassType;
    }

    public boolean isAnnualPassActivatedFailed() {
        return this.isAnnualPassActivatedFailed;
    }

    public boolean isLastPass() {
        return this.isLastPass;
    }

    public boolean isRealNameType() {
        return this.isRealNameType;
    }

    public boolean isTravelPermit() {
        return this.isTravelPermit;
    }

    public void setAnnualPass(AnnualPass annualPass) {
        this.annualPass = annualPass;
    }

    public void setAnnualPassActivatedFailed(boolean z) {
        this.isAnnualPassActivatedFailed = z;
    }

    public void setCardFootBgUrl(String str) {
        this.cardFootBgUrl = str;
    }

    public void setCardHeadBgUrl(String str) {
        this.cardHeadBgUrl = str;
    }

    public void setConfirmationId(String str) {
        this.confirmationId = str;
    }

    public void setContentColor(String str) {
        this.contentColor = str;
    }

    public void setLastPass(boolean z) {
        this.isLastPass = z;
    }

    public void setProductName(String str) {
        this.productName = str;
    }

    public void setProfileData(BaseProfileData baseProfileData) {
        this.profileData = baseProfileData;
    }

    public void setProfileFileName(String str) {
        this.profileFileName = str;
    }

    public void setProfileFilePath(String str) {
        this.profileFilePath = str;
    }

    public void setRealNameType(boolean z) {
        this.isRealNameType = z;
    }

    public void setRegisteredIdType(String str) {
        this.registeredIdType = str;
    }

    public void setSelectedPassType(String str) {
        this.selectedPassType = str;
    }

    public void setTravelPermit(boolean z) {
        this.isTravelPermit = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isLastPass ? (byte) 1 : (byte) 0);
        parcel.writeString(this.profileFileName);
        parcel.writeString(this.profileFilePath);
        parcel.writeParcelable(this.annualPass, i);
        parcel.writeString(this.registeredIdType);
        parcel.writeParcelable(this.profileData, i);
        parcel.writeString(this.confirmationId);
        parcel.writeByte(this.isTravelPermit ? (byte) 1 : (byte) 0);
        parcel.writeString(this.productName);
        parcel.writeByte(this.isAnnualPassActivatedFailed ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isRealNameType ? (byte) 1 : (byte) 0);
        parcel.writeString(this.selectedPassType);
        parcel.writeString(this.cardHeadBgUrl);
        parcel.writeString(this.cardFootBgUrl);
        parcel.writeString(this.contentColor);
    }
}
