package com.disney.wdpro.popup.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CampaignInfo implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final String action;
    private final String content;
    private final String failReason;
    private final String isSuccess;
    private final String name;
    private final String planId;

    public static final class CREATOR implements Parcelable.Creator {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        public CampaignInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CampaignInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public CampaignInfo[] newArray(int i) {
            return new CampaignInfo[i];
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CampaignInfo(Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    public CampaignInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this.planId = str;
        this.name = str2;
        this.content = str3;
        this.action = str4;
        this.isSuccess = str5;
        this.failReason = str6;
    }

    public /* synthetic */ CampaignInfo(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? "yes" : str5, (i & 32) != 0 ? null : str6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CampaignInfo)) {
            return false;
        }
        CampaignInfo campaignInfo = (CampaignInfo) obj;
        return Intrinsics.areEqual(this.planId, campaignInfo.planId) && Intrinsics.areEqual(this.name, campaignInfo.name) && Intrinsics.areEqual(this.content, campaignInfo.content) && Intrinsics.areEqual(this.action, campaignInfo.action) && Intrinsics.areEqual(this.isSuccess, campaignInfo.isSuccess) && Intrinsics.areEqual(this.failReason, campaignInfo.failReason);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getFailReason() {
        return this.failReason;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public int hashCode() {
        String str = this.planId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.content;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.action;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.isSuccess;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.failReason;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String isSuccess() {
        return this.isSuccess;
    }

    public String toString() {
        return "CampaignInfo(planId=" + this.planId + ", name=" + this.name + ", content=" + this.content + ", action=" + this.action + ", isSuccess=" + this.isSuccess + ", failReason=" + this.failReason + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.planId);
        parcel.writeString(this.name);
        parcel.writeString(this.content);
        parcel.writeString(this.action);
        parcel.writeString(this.isSuccess);
        parcel.writeString(this.failReason);
    }
}
