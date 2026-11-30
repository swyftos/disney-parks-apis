package com.disney.wdpro.opp.dine.common;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class UserPromoSelection implements Parcelable {
    public static final Parcelable.Creator<UserPromoSelection> CREATOR = new a();
    private boolean isSelected;
    private ey.b promoDetails;

    class a implements Parcelable.Creator<UserPromoSelection> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserPromoSelection createFromParcel(Parcel parcel) {
            return new UserPromoSelection(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserPromoSelection[] newArray(int i) {
            return new UserPromoSelection[i];
        }
    }

    protected UserPromoSelection(Parcel parcel) {
        this.promoDetails = (ey.b) parcel.readSerializable();
        this.isSelected = parcel.readByte() == 1;
    }

    public ey.b a() {
        return this.promoDetails;
    }

    public boolean b() {
        return this.isSelected;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.promoDetails);
        parcel.writeByte(this.isSelected ? (byte) 1 : (byte) 0);
    }
}
