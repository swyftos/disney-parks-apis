package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        C2610o c2610o = null;
        int[] iArrD = null;
        int[] iArrD2 = null;
        boolean zM = false;
        boolean zM2 = false;
        int iV = 0;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    c2610o = (C2610o) SafeParcelReader.e(parcel, iT, C2610o.CREATOR);
                    break;
                case 2:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 3:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
                case 4:
                    iArrD = SafeParcelReader.d(parcel, iT);
                    break;
                case 5:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    iArrD2 = SafeParcelReader.d(parcel, iT);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C2600e(c2610o, zM, zM2, iArrD, iV, iArrD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2600e[i10];
    }
}
