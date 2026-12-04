package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        Bundle bundleA = null;
        C0811e c0811e = null;
        int iV = 0;
        com.google.android.gms.common.d[] dVarArr = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                bundleA = SafeParcelReader.a(parcel, iT);
            } else if (iL == 2) {
                dVarArr = (com.google.android.gms.common.d[]) SafeParcelReader.i(parcel, iT, com.google.android.gms.common.d.CREATOR);
            } else if (iL == 3) {
                iV = SafeParcelReader.v(parcel, iT);
            } else if (iL != 4) {
                SafeParcelReader.B(parcel, iT);
            } else {
                c0811e = (C0811e) SafeParcelReader.e(parcel, iT, C0811e.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new X(bundleA, dVarArr, iV, c0811e);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new X[i];
    }
}
