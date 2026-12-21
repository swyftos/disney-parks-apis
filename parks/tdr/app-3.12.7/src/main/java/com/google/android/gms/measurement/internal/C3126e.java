package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3126e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strF = null;
        String strF2 = null;
        p4 p4Var = null;
        String strF3 = null;
        C3212v c3212v = null;
        C3212v c3212v2 = null;
        C3212v c3212v3 = null;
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
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    c3212v = (C3212v) SafeParcelReader.e(parcel, iT, C3212v.CREATOR);
                    break;
                case 9:
                    jX2 = SafeParcelReader.x(parcel, iT);
                    break;
                case 10:
                    c3212v2 = (C3212v) SafeParcelReader.e(parcel, iT, C3212v.CREATOR);
                    break;
                case 11:
                    jX3 = SafeParcelReader.x(parcel, iT);
                    break;
                case 12:
                    c3212v3 = (C3212v) SafeParcelReader.e(parcel, iT, C3212v.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C3120d(strF, strF2, p4Var, jX, zM, strF3, c3212v, jX2, c3212v2, jX3, c3212v3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3120d[i10];
    }
}
