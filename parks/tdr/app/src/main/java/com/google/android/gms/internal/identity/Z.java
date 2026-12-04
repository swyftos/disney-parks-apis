package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.d;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        ArrayList arrayListJ = null;
        ClientIdentity clientIdentity = null;
        int iV = 0;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 1) {
                iV = SafeParcelReader.v(parcel, iT);
            } else if (iL == 3) {
                strF = SafeParcelReader.f(parcel, iT);
            } else if (iL == 4) {
                strF2 = SafeParcelReader.f(parcel, iT);
            } else if (iL == 6) {
                strF3 = SafeParcelReader.f(parcel, iT);
            } else if (iL == 7) {
                clientIdentity = (ClientIdentity) SafeParcelReader.e(parcel, iT, ClientIdentity.CREATOR);
            } else if (iL != 8) {
                SafeParcelReader.B(parcel, iT);
            } else {
                arrayListJ = SafeParcelReader.j(parcel, iT, d.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new ClientIdentity(iV, strF, strF2, strF3, arrayListJ, clientIdentity);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ClientIdentity[i];
    }
}
