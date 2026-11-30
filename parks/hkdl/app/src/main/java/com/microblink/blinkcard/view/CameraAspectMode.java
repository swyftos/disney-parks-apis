package com.microblink.blinkcard.view;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.view.CameraAspectMode;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public enum CameraAspectMode implements Parcelable {
    ASPECT_FIT,
    ASPECT_FILL;

    public static final Parcelable.Creator<CameraAspectMode> CREATOR = new Parcelable.Creator() { // from class: xg0.h3
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return CameraAspectMode.values()[parcel.readInt()];
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CameraAspectMode[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ordinal());
    }
}
