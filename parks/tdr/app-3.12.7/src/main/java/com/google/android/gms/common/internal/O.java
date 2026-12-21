package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class O implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        int iV = 0;
        boolean zM = false;
        boolean zM2 = false;
        int iV2 = 0;
        int iV3 = 0;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                iV = SafeParcelReader.v(parcel, iT);
            } else if (iL == 2) {
                zM = SafeParcelReader.m(parcel, iT);
            } else if (iL == 3) {
                zM2 = SafeParcelReader.m(parcel, iT);
            } else if (iL == 4) {
                iV2 = SafeParcelReader.v(parcel, iT);
            } else if (iL != 5) {
                SafeParcelReader.B(parcel, iT);
            } else {
                iV3 = SafeParcelReader.v(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C2610o(iV, zM, zM2, iV2, iV3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2610o[i10];
    }
}
