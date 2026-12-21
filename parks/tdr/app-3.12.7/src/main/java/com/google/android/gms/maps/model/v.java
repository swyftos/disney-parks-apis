package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class v implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        LatLng latLng = null;
        LatLng latLng2 = null;
        LatLng latLng3 = null;
        LatLng latLng4 = null;
        LatLngBounds latLngBounds = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 2) {
                latLng = (LatLng) SafeParcelReader.e(parcel, iT, LatLng.CREATOR);
            } else if (iL == 3) {
                latLng2 = (LatLng) SafeParcelReader.e(parcel, iT, LatLng.CREATOR);
            } else if (iL == 4) {
                latLng3 = (LatLng) SafeParcelReader.e(parcel, iT, LatLng.CREATOR);
            } else if (iL == 5) {
                latLng4 = (LatLng) SafeParcelReader.e(parcel, iT, LatLng.CREATOR);
            } else if (iL != 6) {
                SafeParcelReader.B(parcel, iT);
            } else {
                latLngBounds = (LatLngBounds) SafeParcelReader.e(parcel, iT, LatLngBounds.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new r(latLng, latLng2, latLng3, latLng4, latLngBounds);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new r[i10];
    }
}
