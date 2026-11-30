package com.disney.wdpro.facialpass.service.models;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CompressionRate implements Parcelable {
    public static final Parcelable.Creator<CompressionRate> CREATOR = new Parcelable.Creator<CompressionRate>() { // from class: com.disney.wdpro.facialpass.service.models.CompressionRate.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CompressionRate createFromParcel(Parcel parcel) {
            return new CompressionRate(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CompressionRate[] newArray(int i) {
            return new CompressionRate[i];
        }
    };
    CompressionRateData android;

    protected CompressionRate(Parcel parcel) {
        this.android = (CompressionRateData) parcel.readParcelable(CompressionRateData.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getGovermentIdCompressionRate() {
        return this.android.getGovermentIdCompressionRate();
    }

    public int getPassportCompressionRate() {
        return this.android.getPassportCompressionRate();
    }

    public int getSelfieCompressionRate() {
        return this.android.getSelfieCompressionRate();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.android, i);
    }
}
