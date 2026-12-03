package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.J;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        com.google.android.gms.common.b bVar = null;
        int iV = 0;
        J j = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                iV = SafeParcelReader.v(parcel, iT);
            } else if (iL == 2) {
                bVar = (com.google.android.gms.common.b) SafeParcelReader.e(parcel, iT, com.google.android.gms.common.b.CREATOR);
            } else if (iL != 3) {
                SafeParcelReader.B(parcel, iT);
            } else {
                j = (J) SafeParcelReader.e(parcel, iT, J.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new d(iV, bVar, j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new d[i];
    }
}
