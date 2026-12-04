package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        int iV = 0;
        boolean zM = false;
        boolean zM2 = false;
        IBinder iBinderU = null;
        com.google.android.gms.common.b bVar = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                iV = SafeParcelReader.v(parcel, iT);
            } else if (iL == 2) {
                iBinderU = SafeParcelReader.u(parcel, iT);
            } else if (iL == 3) {
                bVar = (com.google.android.gms.common.b) SafeParcelReader.e(parcel, iT, com.google.android.gms.common.b.CREATOR);
            } else if (iL == 4) {
                zM = SafeParcelReader.m(parcel, iT);
            } else if (iL != 5) {
                SafeParcelReader.B(parcel, iT);
            } else {
                zM2 = SafeParcelReader.m(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new J(iV, iBinderU, bVar, zM, zM2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new J[i];
    }
}
