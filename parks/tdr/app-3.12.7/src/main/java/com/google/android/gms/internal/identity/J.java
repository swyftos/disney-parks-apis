package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import p314y0.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class J implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        int iV = -1;
        int iV2 = 0;
        short sZ = 0;
        int iV3 = 0;
        long jX = 0;
        float fR = 0.0f;
        double dP = 0.0d;
        double dP2 = 0.0d;
        String strF = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 2:
                    jX = SafeParcelReader.x(parcel, iT);
                    break;
                case 3:
                    sZ = SafeParcelReader.z(parcel, iT);
                    break;
                case 4:
                    dP = SafeParcelReader.p(parcel, iT);
                    break;
                case 5:
                    dP2 = SafeParcelReader.p(parcel, iT);
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    fR = SafeParcelReader.r(parcel, iT);
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    iV2 = SafeParcelReader.v(parcel, iT);
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    iV3 = SafeParcelReader.v(parcel, iT);
                    break;
                case 9:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new I(strF, iV2, sZ, dP, dP2, fR, jX, iV3, iV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new I[i10];
    }
}
