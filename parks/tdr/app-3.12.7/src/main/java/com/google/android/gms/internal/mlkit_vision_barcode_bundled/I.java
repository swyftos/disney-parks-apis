package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class I implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        C2932t c2932t = null;
        String strF = null;
        String strF2 = null;
        C2937u[] c2937uArr = null;
        r[] rVarArr = null;
        String[] strArrG = null;
        C2898m[] c2898mArr = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    c2932t = (C2932t) SafeParcelReader.e(parcel, iT, C2932t.CREATOR);
                    break;
                case 2:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    c2937uArr = (C2937u[]) SafeParcelReader.i(parcel, iT, C2937u.CREATOR);
                    break;
                case 5:
                    rVarArr = (r[]) SafeParcelReader.i(parcel, iT, r.CREATOR);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    strArrG = SafeParcelReader.g(parcel, iT);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    c2898mArr = (C2898m[]) SafeParcelReader.i(parcel, iT, C2898m.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C2913p(c2932t, strF, strF2, c2937uArr, rVarArr, strArrG, c2898mArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2913p[i10];
    }
}
