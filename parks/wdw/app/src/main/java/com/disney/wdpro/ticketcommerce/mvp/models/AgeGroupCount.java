package com.disney.wdpro.ticketcommerce.mvp.models;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class AgeGroupCount implements Parcelable {
    public static final Parcelable.Creator<AgeGroupCount> CREATOR = new Parcelable.Creator<AgeGroupCount>() { // from class: com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AgeGroupCount createFromParcel(Parcel parcel) {
            return new AgeGroupCount(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AgeGroupCount[] newArray(int i) {
            return new AgeGroupCount[i];
        }
    };
    private AgeGroup ageGroup;
    private int count;
    private String productInstanceId;
    private List<String> visualIds;

    public AgeGroupCount(AgeGroup ageGroup, int i, List<String> list, String str) {
        this.ageGroup = ageGroup;
        this.count = i;
        this.visualIds = list;
        this.productInstanceId = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AgeGroup getAgeGroup() {
        return this.ageGroup;
    }

    public int getCount() {
        return this.count;
    }

    public String getProductInstanceId() {
        return this.productInstanceId;
    }

    public List<String> getVisualIds() {
        return this.visualIds;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ageGroup.toString());
        parcel.writeInt(this.count);
        parcel.writeStringList(this.visualIds);
        parcel.writeString(this.productInstanceId);
    }

    protected AgeGroupCount(Parcel parcel) {
        this.ageGroup = AgeGroup.fromString(parcel.readString());
        this.count = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        this.visualIds = arrayList;
        parcel.readStringList(arrayList);
        this.productInstanceId = parcel.readString();
    }
}
