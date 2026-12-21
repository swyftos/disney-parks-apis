package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        LatLng latLng = null;
        String strF = null;
        String strF2 = null;
        IBinder iBinderU = null;
        float fR = 0.0f;
        float fR2 = 0.0f;
        float fR3 = 0.0f;
        float fR4 = 0.0f;
        float fR5 = 0.0f;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        float fR6 = 0.5f;
        float fR7 = 1.0f;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 2:
                    latLng = (LatLng) SafeParcelReader.e(parcel, iT, LatLng.CREATOR);
                    break;
                case 3:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    iBinderU = SafeParcelReader.u(parcel, iT);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    fR = SafeParcelReader.r(parcel, iT);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    fR2 = SafeParcelReader.r(parcel, iT);
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 9:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
                case 10:
                    zM3 = SafeParcelReader.m(parcel, iT);
                    break;
                case 11:
                    fR3 = SafeParcelReader.r(parcel, iT);
                    break;
                case 12:
                    fR6 = SafeParcelReader.r(parcel, iT);
                    break;
                case 13:
                    fR4 = SafeParcelReader.r(parcel, iT);
                    break;
                case 14:
                    fR7 = SafeParcelReader.r(parcel, iT);
                    break;
                case 15:
                    fR5 = SafeParcelReader.r(parcel, iT);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new g(latLng, strF, strF2, iBinderU, fR, fR2, zM, zM2, zM3, fR3, fR6, fR4, fR7, fR5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new g[i10];
    }
}
