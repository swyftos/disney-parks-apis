package L4;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Q8 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        double dP = 0.0d;
        int iV = 0;
        int iV2 = 0;
        boolean zM = false;
        String strF = null;
        String strF2 = null;
        Point[] pointArr = null;
        M4 m10 = null;
        C1300p6 c1300p6 = null;
        Q6 q10 = null;
        S7 s10 = null;
        C1322r7 c1322r7 = null;
        C1277n5 c1277n5 = null;
        C1231j3 c1231j3 = null;
        K3 k10 = null;
        C1254l4 c1254l4 = null;
        byte[] bArrB = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 2:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 3:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    iV2 = SafeParcelReader.v(parcel, iT);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    pointArr = (Point[]) SafeParcelReader.i(parcel, iT, Point.CREATOR);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    m10 = (M4) SafeParcelReader.e(parcel, iT, M4.CREATOR);
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    c1300p6 = (C1300p6) SafeParcelReader.e(parcel, iT, C1300p6.CREATOR);
                    break;
                case 9:
                    q10 = (Q6) SafeParcelReader.e(parcel, iT, Q6.CREATOR);
                    break;
                case 10:
                    s10 = (S7) SafeParcelReader.e(parcel, iT, S7.CREATOR);
                    break;
                case 11:
                    c1322r7 = (C1322r7) SafeParcelReader.e(parcel, iT, C1322r7.CREATOR);
                    break;
                case 12:
                    c1277n5 = (C1277n5) SafeParcelReader.e(parcel, iT, C1277n5.CREATOR);
                    break;
                case 13:
                    c1231j3 = (C1231j3) SafeParcelReader.e(parcel, iT, C1231j3.CREATOR);
                    break;
                case 14:
                    k10 = (K3) SafeParcelReader.e(parcel, iT, K3.CREATOR);
                    break;
                case 15:
                    c1254l4 = (C1254l4) SafeParcelReader.e(parcel, iT, C1254l4.CREATOR);
                    break;
                case 16:
                    bArrB = SafeParcelReader.b(parcel, iT);
                    break;
                case 17:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 18:
                    dP = SafeParcelReader.p(parcel, iT);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C1345t8(iV, strF, strF2, iV2, pointArr, m10, c1300p6, q10, s10, c1322r7, c1277n5, c1231j3, k10, c1254l4, bArrB, zM, dP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1345t8[i10];
    }
}
