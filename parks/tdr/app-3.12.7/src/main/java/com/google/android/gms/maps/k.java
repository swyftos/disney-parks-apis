package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        byte bO = -1;
        byte bO2 = -1;
        byte bO3 = -1;
        byte bO4 = -1;
        byte bO5 = -1;
        byte bO6 = -1;
        byte bO7 = -1;
        byte bO8 = -1;
        byte bO9 = -1;
        byte bO10 = -1;
        byte bO11 = -1;
        byte bO12 = -1;
        int iV = 0;
        CameraPosition cameraPosition = null;
        Float fS = null;
        Float fS2 = null;
        LatLngBounds latLngBounds = null;
        Integer numW = null;
        String strF = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 2:
                    bO = SafeParcelReader.o(parcel, iT);
                    break;
                case 3:
                    bO2 = SafeParcelReader.o(parcel, iT);
                    break;
                case 4:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 5:
                    cameraPosition = (CameraPosition) SafeParcelReader.e(parcel, iT, CameraPosition.CREATOR);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    bO3 = SafeParcelReader.o(parcel, iT);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    bO4 = SafeParcelReader.o(parcel, iT);
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    bO5 = SafeParcelReader.o(parcel, iT);
                    break;
                case 9:
                    bO6 = SafeParcelReader.o(parcel, iT);
                    break;
                case 10:
                    bO7 = SafeParcelReader.o(parcel, iT);
                    break;
                case 11:
                    bO8 = SafeParcelReader.o(parcel, iT);
                    break;
                case 12:
                    bO9 = SafeParcelReader.o(parcel, iT);
                    break;
                case 13:
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
                case 14:
                    bO10 = SafeParcelReader.o(parcel, iT);
                    break;
                case 15:
                    bO11 = SafeParcelReader.o(parcel, iT);
                    break;
                case 16:
                    fS = SafeParcelReader.s(parcel, iT);
                    break;
                case 17:
                    fS2 = SafeParcelReader.s(parcel, iT);
                    break;
                case 18:
                    latLngBounds = (LatLngBounds) SafeParcelReader.e(parcel, iT, LatLngBounds.CREATOR);
                    break;
                case 19:
                    bO12 = SafeParcelReader.o(parcel, iT);
                    break;
                case 20:
                    numW = SafeParcelReader.w(parcel, iT);
                    break;
                case 21:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new GoogleMapOptions(bO, bO2, iV, cameraPosition, bO3, bO4, bO5, bO6, bO7, bO8, bO9, bO10, bO11, fS, fS2, latLngBounds, bO12, numW, strF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleMapOptions[i10];
    }
}
