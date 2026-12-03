package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class P implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        int iV = 0;
        float[] fArrC = null;
        boolean zM = false;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                fArrC = SafeParcelReader.c(parcel, iT);
            } else if (iL == 2) {
                iV = SafeParcelReader.v(parcel, iT);
            } else if (iL != 3) {
                SafeParcelReader.B(parcel, iT);
            } else {
                zM = SafeParcelReader.m(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new O(fArrC, iV, zM);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new O[i];
    }
}
