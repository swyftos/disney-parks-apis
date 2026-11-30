package com.disney.wdpro.facialpass.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.disney.wdpro.facialpass.FacialPassConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AnnualPass implements Parcelable {
    public static final Parcelable.Creator<AnnualPass> CREATOR = new Parcelable.Creator<AnnualPass>() { // from class: com.disney.wdpro.facialpass.service.models.AnnualPass.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AnnualPass createFromParcel(Parcel parcel) {
            return new AnnualPass(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AnnualPass[] newArray(int i) {
            return new AnnualPass[i];
        }
    };
    private static int END_ID_NUMBER_LENGTH = 4;
    private static final String PASS_ACTIVE = "ACTIVE";
    private String ageGroupName;
    private String ageGroupType;
    private String confirmationId;
    private boolean isActive;
    private boolean isChecked;
    private String maskedIdNumber;
    private String maskedUserName;
    private String originalVisualId;
    private int passIndex;
    private String passName;
    private String productId;
    private String productName;
    private String sku;
    private String status;
    private String userName;
    private String validDate;
    private String visualId;

    protected AnnualPass(Parcel parcel) {
        this.isChecked = true;
        this.ageGroupType = parcel.readString();
        this.ageGroupName = parcel.readString();
        this.passName = parcel.readString();
        this.isActive = parcel.readByte() != 0;
        this.isChecked = parcel.readByte() != 0;
        this.passIndex = parcel.readInt();
        this.confirmationId = parcel.readString();
        this.visualId = parcel.readString();
        this.originalVisualId = parcel.readString();
        this.validDate = parcel.readString();
        this.productId = parcel.readString();
        this.productName = parcel.readString();
        this.sku = parcel.readString();
        this.maskedIdNumber = parcel.readString();
        this.maskedUserName = parcel.readString();
    }

    public AnnualPass(String str, String str2, boolean z, String str3, String str4) {
        this.isChecked = true;
        this.ageGroupType = str;
        this.passIndex = FacialPassConstants.PassAgeGroup.getIndex(str);
        this.passName = str2;
        this.isActive = z;
        this.confirmationId = str3;
        this.visualId = str4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AnnualPass) {
            return this.visualId.equalsIgnoreCase(((AnnualPass) obj).visualId);
        }
        return false;
    }

    public String getAgeGroupName() {
        return this.ageGroupName;
    }

    public String getAgeGroupType() {
        return this.ageGroupType;
    }

    public String getIdEndNumber() {
        if (TextUtils.isEmpty(this.visualId)) {
            return null;
        }
        int length = this.visualId.length();
        return this.visualId.substring(length - END_ID_NUMBER_LENGTH, length);
    }

    public String getMaskedIdNumber() {
        return this.maskedIdNumber;
    }

    public String getMaskedUserName() {
        return this.maskedUserName;
    }

    public String getOriginalVisualId() {
        return this.originalVisualId;
    }

    public int getPassIndex() {
        return this.passIndex;
    }

    public String getPassName() {
        return this.passName;
    }

    public String getProductId() {
        return this.productId;
    }

    public String getProductName() {
        return this.productName;
    }

    public String getSku() {
        return this.sku;
    }

    public String getStatus() {
        return this.status;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getValidDate() {
        return this.validDate;
    }

    public String getVisualId() {
        return this.visualId;
    }

    public int hashCode() {
        return 527 + this.visualId.hashCode();
    }

    public boolean isActive() {
        return this.isActive;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public boolean isEffectivePass() {
        return PASS_ACTIVE.equals(this.status);
    }

    public void setActive(boolean z) {
        this.isActive = z;
    }

    public void setAgeGroupName(String str) {
        this.ageGroupName = str;
    }

    public void setAgeGroupType(String str) {
        this.ageGroupType = str;
    }

    public void setChecked(boolean z) {
        this.isChecked = z;
    }

    public void setMaskedIdNumber(String str) {
        this.maskedIdNumber = str;
    }

    public void setMaskedUserName(String str) {
        this.maskedUserName = str;
    }

    public void setOriginalVisualId(String str) {
        this.originalVisualId = str;
    }

    public void setPassName(String str) {
        this.passName = str;
    }

    public void setProductId(String str) {
        this.productId = str;
    }

    public void setProductName(String str) {
        this.productName = str;
    }

    public void setSku(String str) {
        this.sku = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public void setValidDate(String str) {
        this.validDate = str;
    }

    public void setVisualId(String str) {
        this.visualId = str;
    }

    public String toString() {
        return " ageGroupType: " + this.ageGroupType + " ageGroupName: " + this.ageGroupName + " passName: " + this.passName + " is active:" + this.isActive + " Confirmation id: " + this.confirmationId + " visual id:" + this.visualId + " originalVisualId:" + this.originalVisualId + "valid date:" + this.validDate;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ageGroupType);
        parcel.writeString(this.ageGroupName);
        parcel.writeString(this.passName);
        parcel.writeByte(this.isActive ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isChecked ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.passIndex);
        parcel.writeString(this.confirmationId);
        parcel.writeString(this.visualId);
        parcel.writeString(this.originalVisualId);
        parcel.writeString(this.validDate);
        parcel.writeString(this.productId);
        parcel.writeString(this.productName);
        parcel.writeString(this.sku);
        parcel.writeString(this.maskedIdNumber);
        parcel.writeString(this.maskedUserName);
    }
}
