package com.disney.wdpro.opp.dine.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commons.x;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class ArrivalWindow implements Parcelable {
    public static final Parcelable.Creator<ArrivalWindow> CREATOR = new a();
    private final long EXPIRATION_TIME;
    private final FrozenArrivalWindow frozenArrivalWindow;
    private boolean nowBrickSelected;
    private boolean shouldDisplayBanner;

    class a implements Parcelable.Creator<ArrivalWindow> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrivalWindow createFromParcel(Parcel parcel) {
            return new ArrivalWindow(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ArrivalWindow[] newArray(int i) {
            return new ArrivalWindow[i];
        }
    }

    public ArrivalWindow() {
        this.EXPIRATION_TIME = x.B(3);
        this.shouldDisplayBanner = true;
        this.frozenArrivalWindow = null;
    }

    public String a() {
        FrozenArrivalWindow frozenArrivalWindow = this.frozenArrivalWindow;
        return (frozenArrivalWindow == null || frozenArrivalWindow.a() == null) ? "" : this.frozenArrivalWindow.a().getId();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.frozenArrivalWindow, 0);
        parcel.writeByte(this.shouldDisplayBanner ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.nowBrickSelected ? (byte) 1 : (byte) 0);
    }

    protected ArrivalWindow(Parcel parcel) {
        this.EXPIRATION_TIME = x.B(3);
        this.shouldDisplayBanner = true;
        this.frozenArrivalWindow = (FrozenArrivalWindow) parcel.readParcelable(FrozenArrivalWindow.class.getClassLoader());
        this.shouldDisplayBanner = parcel.readByte() != 0;
        this.nowBrickSelected = parcel.readByte() != 0;
    }
}
