package com.disney.wdpro.opp.dine.common;

import android.os.Parcel;
import android.os.Parcelable;
import cy.ArrivalWindowOffer;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class FrozenArrivalWindow implements Parcelable {
    public static final Parcelable.Creator<FrozenArrivalWindow> CREATOR = new a();
    private final ArrivalWindowOffer arrivalWindowOffer;
    private final String requestId;

    class a implements Parcelable.Creator<FrozenArrivalWindow> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FrozenArrivalWindow createFromParcel(Parcel parcel) {
            return new FrozenArrivalWindow(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FrozenArrivalWindow[] newArray(int i) {
            return new FrozenArrivalWindow[i];
        }
    }

    protected FrozenArrivalWindow(Parcel parcel) {
        this.requestId = parcel.readString();
        this.arrivalWindowOffer = (ArrivalWindowOffer) parcel.readSerializable();
    }

    public ArrivalWindowOffer a() {
        return this.arrivalWindowOffer;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.requestId);
        parcel.writeSerializable(this.arrivalWindowOffer);
    }
}
