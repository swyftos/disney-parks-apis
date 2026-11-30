package com.microblink.blinkcard.view;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.view.CameraAspectMode;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public enum CameraAspectMode implements Parcelable {
    ASPECT_FIT,
    ASPECT_FILL;

    public static final Parcelable.Creator<CameraAspectMode> CREATOR = new Parcelable.Creator() { // from class: com.microblink.blinkcard.secured.lIlIIIlIll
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
