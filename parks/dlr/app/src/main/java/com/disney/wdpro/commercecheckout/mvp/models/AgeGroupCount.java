package com.disney.wdpro.commercecheckout.mvp.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ModalAgeGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class AgeGroupCount implements Parcelable {
    public static final Parcelable.Creator<AgeGroupCount> CREATOR = new Parcelable.Creator<AgeGroupCount>() { // from class: com.disney.wdpro.commercecheckout.mvp.models.AgeGroupCount.1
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
    private ModalAgeGroup ageGroup;
    private int count;
    private String productInstanceId;
    private List<String> visualIds;

    public AgeGroupCount(ModalAgeGroup modalAgeGroup, int i, List<String> list, String str) {
        this.ageGroup = modalAgeGroup;
        this.count = i;
        this.visualIds = list;
        this.productInstanceId = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ModalAgeGroup getAgeGroup() {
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
        this.ageGroup = ModalAgeGroup.fromString(parcel.readString());
        this.count = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        this.visualIds = arrayList;
        parcel.readStringList(arrayList);
        this.productInstanceId = parcel.readString();
    }
}
