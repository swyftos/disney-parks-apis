package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2962z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strF = null;
        String strF2 = null;
        byte[] bArrB = null;
        Point[] pointArr = null;
        r rVar = null;
        C2937u c2937u = null;
        C2942v c2942v = null;
        C2952x c2952x = null;
        C2947w c2947w = null;
        C2927s c2927s = null;
        C2908o c2908o = null;
        C2913p c2913p = null;
        C2918q c2918q = null;
        int iV = 0;
        int iV2 = 0;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 2:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    bArrB = SafeParcelReader.b(parcel, iT);
                    break;
                case 5:
                    pointArr = (Point[]) SafeParcelReader.i(parcel, iT, Point.CREATOR);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    iV2 = SafeParcelReader.v(parcel, iT);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    rVar = (r) SafeParcelReader.e(parcel, iT, r.CREATOR);
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    c2937u = (C2937u) SafeParcelReader.e(parcel, iT, C2937u.CREATOR);
                    break;
                case 9:
                    c2942v = (C2942v) SafeParcelReader.e(parcel, iT, C2942v.CREATOR);
                    break;
                case 10:
                    c2952x = (C2952x) SafeParcelReader.e(parcel, iT, C2952x.CREATOR);
                    break;
                case 11:
                    c2947w = (C2947w) SafeParcelReader.e(parcel, iT, C2947w.CREATOR);
                    break;
                case 12:
                    c2927s = (C2927s) SafeParcelReader.e(parcel, iT, C2927s.CREATOR);
                    break;
                case 13:
                    c2908o = (C2908o) SafeParcelReader.e(parcel, iT, C2908o.CREATOR);
                    break;
                case 14:
                    c2913p = (C2913p) SafeParcelReader.e(parcel, iT, C2913p.CREATOR);
                    break;
                case 15:
                    c2918q = (C2918q) SafeParcelReader.e(parcel, iT, C2918q.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C2957y(iV, strF, strF2, bArrB, pointArr, iV2, rVar, c2937u, c2942v, c2952x, c2947w, c2927s, c2908o, c2913p, c2918q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2957y[i10];
    }
}
