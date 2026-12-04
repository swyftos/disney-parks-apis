package M4;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class na implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strF = null;
        String strF2 = null;
        byte[] bArrB = null;
        Point[] pointArr = null;
        ea eaVar = null;
        ha haVar = null;
        ia iaVar = null;
        la laVar = null;
        ja jaVar = null;
        fa faVar = null;
        C0249ba c0249ba = null;
        C0261ca c0261ca = null;
        C0273da c0273da = null;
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
                    eaVar = (ea) SafeParcelReader.e(parcel, iT, ea.CREATOR);
                    break;
                case 8:
                    haVar = (ha) SafeParcelReader.e(parcel, iT, ha.CREATOR);
                    break;
                case 9:
                    iaVar = (ia) SafeParcelReader.e(parcel, iT, ia.CREATOR);
                    break;
                case 10:
                    laVar = (la) SafeParcelReader.e(parcel, iT, la.CREATOR);
                    break;
                case 11:
                    jaVar = (ja) SafeParcelReader.e(parcel, iT, ja.CREATOR);
                    break;
                case 12:
                    faVar = (fa) SafeParcelReader.e(parcel, iT, fa.CREATOR);
                    break;
                case 13:
                    c0249ba = (C0249ba) SafeParcelReader.e(parcel, iT, C0249ba.CREATOR);
                    break;
                case 14:
                    c0261ca = (C0261ca) SafeParcelReader.e(parcel, iT, C0261ca.CREATOR);
                    break;
                case 15:
                    c0273da = (C0273da) SafeParcelReader.e(parcel, iT, C0273da.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new ma(iV, strF, strF2, bArrB, pointArr, iV2, eaVar, haVar, iaVar, laVar, jaVar, faVar, c0249ba, c0261ca, c0273da);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ma[i];
    }
}
