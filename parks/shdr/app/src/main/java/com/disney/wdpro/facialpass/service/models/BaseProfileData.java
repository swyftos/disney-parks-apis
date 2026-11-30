package com.disney.wdpro.facialpass.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BaseProfileData implements Parcelable {
    public static final Parcelable.Creator<BaseProfileData> CREATOR = new Parcelable.Creator<BaseProfileData>() { // from class: com.disney.wdpro.facialpass.service.models.BaseProfileData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BaseProfileData createFromParcel(Parcel parcel) {
            return new BaseProfileData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BaseProfileData[] newArray(int i) {
            return new BaseProfileData[i];
        }
    };
    String apHolderFirstName;
    String apHolderLastName;
    String guestNumber;
    String name;

    protected BaseProfileData(Parcel parcel) {
        this.name = parcel.readString();
        this.guestNumber = parcel.readString();
        this.apHolderFirstName = parcel.readString();
        this.apHolderLastName = parcel.readString();
    }

    public BaseProfileData(String str, String str2) {
        Preconditions.checkNotNull(str, "ProfileData name cannot be null.");
        Preconditions.checkNotNull(str2, "ProfileData guestNumber cannot be null.");
        this.name = str;
        this.guestNumber = str2;
    }

    public BaseProfileData(String str, String str2, String str3, String str4) {
        this.name = str;
        this.apHolderFirstName = str2;
        this.apHolderLastName = str3;
        this.guestNumber = str4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getApHolderFirstName() {
        return this.apHolderFirstName;
    }

    public String getApHolderLastName() {
        return this.apHolderLastName;
    }

    public String getGuestNumber() {
        return this.guestNumber;
    }

    public String getName() {
        return this.name;
    }

    public HashMap getRequestBodyMap() {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put("name", this.name);
        mapNewHashMap.put(FacialPassConstants.KEY_REQUEST_GUEST_NUMBER, this.guestNumber);
        return mapNewHashMap;
    }

    public void setGuestNumber(String str) {
        this.guestNumber = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.guestNumber);
        parcel.writeString(this.apHolderFirstName);
        parcel.writeString(this.apHolderLastName);
    }
}
