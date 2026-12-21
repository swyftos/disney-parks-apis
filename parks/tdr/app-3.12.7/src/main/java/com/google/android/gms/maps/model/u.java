package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        IBinder iBinderU = null;
        boolean zM = false;
        float fR = 0.0f;
        float fR2 = 0.0f;
        boolean zM2 = true;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 2) {
                iBinderU = SafeParcelReader.u(parcel, iT);
            } else if (iL == 3) {
                zM = SafeParcelReader.m(parcel, iT);
            } else if (iL == 4) {
                fR = SafeParcelReader.r(parcel, iT);
            } else if (iL == 5) {
                zM2 = SafeParcelReader.m(parcel, iT);
            } else if (iL != 6) {
                SafeParcelReader.B(parcel, iT);
            } else {
                fR2 = SafeParcelReader.r(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new p(iBinderU, zM, fR, zM2, fR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new p[i10];
    }
}
