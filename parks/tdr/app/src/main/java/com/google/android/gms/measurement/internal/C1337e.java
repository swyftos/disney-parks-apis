package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1337e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strF = null;
        String strF2 = null;
        p4 p4Var = null;
        String strF3 = null;
        C1423v c1423v = null;
        C1423v c1423v2 = null;
        C1423v c1423v3 = null;
        long jX = 0;
        long jX2 = 0;
        long jX3 = 0;
        boolean zM = false;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 2:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    p4Var = (p4) SafeParcelReader.e(parcel, iT, p4.CREATOR);
                    break;
                case 5:
                    jX = SafeParcelReader.x(parcel, iT);
                    break;
                case 6:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 7:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 8:
                    c1423v = (C1423v) SafeParcelReader.e(parcel, iT, C1423v.CREATOR);
                    break;
                case 9:
                    jX2 = SafeParcelReader.x(parcel, iT);
                    break;
                case 10:
                    c1423v2 = (C1423v) SafeParcelReader.e(parcel, iT, C1423v.CREATOR);
                    break;
                case 11:
                    jX3 = SafeParcelReader.x(parcel, iT);
                    break;
                case 12:
                    c1423v3 = (C1423v) SafeParcelReader.e(parcel, iT, C1423v.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C1331d(strF, strF2, p4Var, jX, zM, strF3, c1423v, jX2, c1423v2, jX3, c1423v3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C1331d[i];
    }
}
