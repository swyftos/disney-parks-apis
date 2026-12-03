package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        C1143t c1143t = null;
        String strF = null;
        String strF2 = null;
        C1148u[] c1148uArr = null;
        r[] rVarArr = null;
        String[] strArrG = null;
        C1109m[] c1109mArr = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    c1143t = (C1143t) SafeParcelReader.e(parcel, iT, C1143t.CREATOR);
                    break;
                case 2:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    c1148uArr = (C1148u[]) SafeParcelReader.i(parcel, iT, C1148u.CREATOR);
                    break;
                case 5:
                    rVarArr = (r[]) SafeParcelReader.i(parcel, iT, r.CREATOR);
                    break;
                case 6:
                    strArrG = SafeParcelReader.g(parcel, iT);
                    break;
                case 7:
                    c1109mArr = (C1109m[]) SafeParcelReader.i(parcel, iT, C1109m.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C1124p(c1143t, strF, strF2, c1148uArr, rVarArr, strArrG, c1109mArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C1124p[i];
    }
}
