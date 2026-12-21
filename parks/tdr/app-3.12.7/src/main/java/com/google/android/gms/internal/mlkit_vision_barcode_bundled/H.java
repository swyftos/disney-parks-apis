package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class H implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        String strF5 = null;
        C2903n c2903n = null;
        C2903n c2903n2 = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 2:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    strF4 = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    strF5 = SafeParcelReader.f(parcel, iT);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    c2903n = (C2903n) SafeParcelReader.e(parcel, iT, C2903n.CREATOR);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    c2903n2 = (C2903n) SafeParcelReader.e(parcel, iT, C2903n.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C2908o(strF, strF2, strF3, strF4, strF5, c2903n, c2903n2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2908o[i10];
    }
}
