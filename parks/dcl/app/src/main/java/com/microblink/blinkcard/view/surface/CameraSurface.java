package com.microblink.blinkcard.view.surface;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.view.surface.CameraSurface;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public enum CameraSurface implements Parcelable {
    SURFACE_DEFAULT,
    SURFACE_TEXTURE_VIEW,
    SURFACE_SURFACE_VIEW;

    public static final Parcelable.Creator<CameraSurface> CREATOR = new Parcelable.Creator() { // from class: com.microblink.blinkcard.secured.IIIllIIlIl
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return CameraSurface.values()[parcel.readInt()];
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CameraSurface[i];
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
