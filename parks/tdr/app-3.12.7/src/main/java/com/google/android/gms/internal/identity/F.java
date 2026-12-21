package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2598c;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class F implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        long jX = Long.MAX_VALUE;
        LocationRequest locationRequest = null;
        ArrayList arrayListJ = null;
        String strF = null;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        boolean zM4 = false;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                locationRequest = (LocationRequest) SafeParcelReader.e(parcel, iT, LocationRequest.CREATOR);
            } else if (iL == 5) {
                arrayListJ = SafeParcelReader.j(parcel, iT, C2598c.CREATOR);
            } else if (iL == 8) {
                zM = SafeParcelReader.m(parcel, iT);
            } else if (iL != 9) {
                switch (iL) {
                    case 11:
                        zM3 = SafeParcelReader.m(parcel, iT);
                        break;
                    case 12:
                        zM4 = SafeParcelReader.m(parcel, iT);
                        break;
                    case 13:
                        strF = SafeParcelReader.f(parcel, iT);
                        break;
                    case 14:
                        jX = SafeParcelReader.x(parcel, iT);
                        break;
                    default:
                        SafeParcelReader.B(parcel, iT);
                        break;
                }
            } else {
                zM2 = SafeParcelReader.m(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new E(locationRequest, arrayListJ, zM, zM2, zM3, zM4, strF, jX);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new E[i10];
    }
}
