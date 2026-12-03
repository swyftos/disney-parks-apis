package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class G implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        int iV = -1;
        int iV2 = 0;
        int iV3 = 0;
        int iV4 = 0;
        int iV5 = 0;
        String strF = null;
        String strF2 = null;
        long jX = 0;
        long jX2 = 0;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    iV2 = SafeParcelReader.v(parcel, iT);
                    break;
                case 2:
                    iV3 = SafeParcelReader.v(parcel, iT);
                    break;
                case 3:
                    iV4 = SafeParcelReader.v(parcel, iT);
                    break;
                case 4:
                    jX = SafeParcelReader.x(parcel, iT);
                    break;
                case 5:
                    jX2 = SafeParcelReader.x(parcel, iT);
                    break;
                case 6:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 7:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 8:
                    iV5 = SafeParcelReader.v(parcel, iT);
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
        return new C0817k(iV2, iV3, iV4, jX, jX2, strF, strF2, iV5, iV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C0817k[i];
    }
}
