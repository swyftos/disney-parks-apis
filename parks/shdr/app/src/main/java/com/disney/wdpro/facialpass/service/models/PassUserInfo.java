package com.disney.wdpro.facialpass.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PassUserInfo implements Parcelable {
    public static final Parcelable.Creator<PassUserInfo> CREATOR = new Parcelable.Creator<PassUserInfo>() { // from class: com.disney.wdpro.facialpass.service.models.PassUserInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PassUserInfo createFromParcel(Parcel parcel) {
            return new PassUserInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PassUserInfo[] newArray(int i) {
            return new PassUserInfo[i];
        }
    };
    private String activationCode;
    private String guestReference;
    private boolean isChildType;
    private String orderId;
    private String source;
    private String swid;
    private String visualId;

    protected PassUserInfo(Parcel parcel) {
        this.visualId = parcel.readString();
        this.source = parcel.readString();
        this.swid = parcel.readString();
        this.orderId = parcel.readString();
        this.activationCode = parcel.readString();
        this.guestReference = parcel.readString();
        this.isChildType = parcel.readBoolean();
    }

    public PassUserInfo(String str, String str2, String str3, String str4) {
        Preconditions.checkNotNull(str, "visualId cannot be null.");
        Preconditions.checkNotNull(str2, "source cannot be null.");
        Preconditions.checkNotNull(str3, "swid cannot be null.");
        Preconditions.checkNotNull(str4, "orderId cannot be null.");
        this.visualId = str;
        this.source = str2;
        this.swid = str3;
        this.orderId = str4;
    }

    public PassUserInfo(String str, String str2, String str3, String str4, String str5) {
        Preconditions.checkNotNull(str, "visualId cannot be null.");
        Preconditions.checkNotNull(str2, "source cannot be null.");
        Preconditions.checkNotNull(str3, "swid cannot be null.");
        Preconditions.checkNotNull(str4, "orderId cannot be null.");
        Preconditions.checkNotNull(str5, "activationCode cannot be null.");
        this.visualId = str;
        this.source = str2;
        this.swid = str3;
        this.orderId = str4;
        this.activationCode = str5;
    }

    public PassUserInfo(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        Preconditions.checkNotNull(str, "visualId cannot be null.");
        Preconditions.checkNotNull(str2, "source cannot be null.");
        Preconditions.checkNotNull(str3, "swid cannot be null.");
        Preconditions.checkNotNull(str4, "orderId cannot be null.");
        Preconditions.checkNotNull(str5, "activationCode cannot be null.");
        this.visualId = str;
        this.source = str2;
        this.swid = str3;
        this.orderId = str4;
        this.activationCode = str5;
        this.guestReference = str6;
        this.isChildType = z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getGuestReferenceId() {
        return this.guestReference;
    }

    public HashMap getRequestBodyMap() {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put(FacialPassConstants.KEY_REQUEST_VISUAL_ID, this.visualId);
        mapNewHashMap.put(FacialPassConstants.KEY_REQUEST_SOURCE, this.source);
        mapNewHashMap.put("swid", this.swid);
        mapNewHashMap.put(FacialPassConstants.KEY_REQUEST_ORDER_ID, this.orderId);
        mapNewHashMap.put("activationCode", this.activationCode);
        mapNewHashMap.put(FacialPassConstants.KEY_REQUEST_GUEST_REFERENCE_CODE, this.guestReference);
        return mapNewHashMap;
    }

    public boolean isChildType() {
        return this.isChildType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.visualId);
        parcel.writeString(this.source);
        parcel.writeString(this.swid);
        parcel.writeString(this.orderId);
        parcel.writeString(this.activationCode);
        parcel.writeString(this.guestReference);
        parcel.writeBoolean(this.isChildType);
    }
}
