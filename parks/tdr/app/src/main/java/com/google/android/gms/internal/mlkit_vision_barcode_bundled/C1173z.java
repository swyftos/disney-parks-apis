package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1173z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strF = null;
        String strF2 = null;
        byte[] bArrB = null;
        Point[] pointArr = null;
        r rVar = null;
        C1148u c1148u = null;
        C1153v c1153v = null;
        C1163x c1163x = null;
        C1158w c1158w = null;
        C1138s c1138s = null;
        C1119o c1119o = null;
        C1124p c1124p = null;
        C1129q c1129q = null;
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
                case 6:
                    iV2 = SafeParcelReader.v(parcel, iT);
                    break;
                case 7:
                    rVar = (r) SafeParcelReader.e(parcel, iT, r.CREATOR);
                    break;
                case 8:
                    c1148u = (C1148u) SafeParcelReader.e(parcel, iT, C1148u.CREATOR);
                    break;
                case 9:
                    c1153v = (C1153v) SafeParcelReader.e(parcel, iT, C1153v.CREATOR);
                    break;
                case 10:
                    c1163x = (C1163x) SafeParcelReader.e(parcel, iT, C1163x.CREATOR);
                    break;
                case 11:
                    c1158w = (C1158w) SafeParcelReader.e(parcel, iT, C1158w.CREATOR);
                    break;
                case 12:
                    c1138s = (C1138s) SafeParcelReader.e(parcel, iT, C1138s.CREATOR);
                    break;
                case 13:
                    c1119o = (C1119o) SafeParcelReader.e(parcel, iT, C1119o.CREATOR);
                    break;
                case 14:
                    c1124p = (C1124p) SafeParcelReader.e(parcel, iT, C1124p.CREATOR);
                    break;
                case 15:
                    c1129q = (C1129q) SafeParcelReader.e(parcel, iT, C1129q.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C1168y(iV, strF, strF2, bArrB, pointArr, iV2, rVar, c1148u, c1153v, c1163x, c1158w, c1138s, c1119o, c1124p, c1129q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C1168y[i];
    }
}
