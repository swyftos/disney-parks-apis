package M4;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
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
        M4 m4 = null;
        C0402p6 c0402p6 = null;
        Q6 q9 = null;
        S7 s9 = null;
        C0424r7 c0424r7 = null;
        C0379n5 c0379n5 = null;
        C0333j3 c0333j3 = null;
        K3 k3 = null;
        C0356l4 c0356l4 = null;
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
                case 6:
                    pointArr = (Point[]) SafeParcelReader.i(parcel, iT, Point.CREATOR);
                    break;
                case 7:
                    m4 = (M4) SafeParcelReader.e(parcel, iT, M4.CREATOR);
                    break;
                case 8:
                    c0402p6 = (C0402p6) SafeParcelReader.e(parcel, iT, C0402p6.CREATOR);
                    break;
                case 9:
                    q9 = (Q6) SafeParcelReader.e(parcel, iT, Q6.CREATOR);
                    break;
                case 10:
                    s9 = (S7) SafeParcelReader.e(parcel, iT, S7.CREATOR);
                    break;
                case 11:
                    c0424r7 = (C0424r7) SafeParcelReader.e(parcel, iT, C0424r7.CREATOR);
                    break;
                case 12:
                    c0379n5 = (C0379n5) SafeParcelReader.e(parcel, iT, C0379n5.CREATOR);
                    break;
                case 13:
                    c0333j3 = (C0333j3) SafeParcelReader.e(parcel, iT, C0333j3.CREATOR);
                    break;
                case 14:
                    k3 = (K3) SafeParcelReader.e(parcel, iT, K3.CREATOR);
                    break;
                case 15:
                    c0356l4 = (C0356l4) SafeParcelReader.e(parcel, iT, C0356l4.CREATOR);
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
        return new C0447t8(iV, strF, strF2, iV2, pointArr, m4, c0402p6, q9, s9, c0424r7, c0379n5, c0333j3, k3, c0356l4, bArrB, zM, dP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C0447t8[i];
    }
}
