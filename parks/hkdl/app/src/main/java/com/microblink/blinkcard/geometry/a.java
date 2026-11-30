package com.microblink.blinkcard.geometry;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return new PointSet(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new PointSet[i];
    }
}
