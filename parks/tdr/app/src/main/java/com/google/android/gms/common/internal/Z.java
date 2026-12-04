package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        C0821o c0821o = null;
        int[] iArrD = null;
        int[] iArrD2 = null;
        boolean zM = false;
        boolean zM2 = false;
        int iV = 0;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    c0821o = (C0821o) SafeParcelReader.e(parcel, iT, C0821o.CREATOR);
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
                case 6:
                    iArrD2 = SafeParcelReader.d(parcel, iT);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C0811e(c0821o, zM, zM2, iArrD, iV, iArrD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C0811e[i];
    }
}
