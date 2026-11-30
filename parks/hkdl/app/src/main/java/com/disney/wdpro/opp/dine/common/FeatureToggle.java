package com.disney.wdpro.opp.dine.common;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class FeatureToggle implements Parcelable {
    public static final Parcelable.Creator<FeatureToggle> CREATOR = new a();
    private final boolean isATWEnabled;
    private final boolean isDinePlanEnabled;
    private final boolean isDiscountAndPromoEnabled;

    class a implements Parcelable.Creator<FeatureToggle> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FeatureToggle createFromParcel(Parcel parcel) {
            return new FeatureToggle(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FeatureToggle[] newArray(int i) {
            return new FeatureToggle[i];
        }
    }

    protected FeatureToggle(Parcel parcel) {
        this.isDinePlanEnabled = parcel.readByte() == 1;
        this.isATWEnabled = parcel.readByte() == 1;
        this.isDiscountAndPromoEnabled = parcel.readByte() == 1;
    }

    public boolean a() {
        return this.isDiscountAndPromoEnabled;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isDinePlanEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isATWEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isDiscountAndPromoEnabled ? (byte) 1 : (byte) 0);
    }
}
