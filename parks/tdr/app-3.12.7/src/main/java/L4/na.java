package L4;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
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
        C1147ba c1147ba = null;
        C1159ca c1159ca = null;
        C1171da c1171da = null;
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
                    eaVar = (ea) SafeParcelReader.e(parcel, iT, ea.CREATOR);
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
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
                    c1147ba = (C1147ba) SafeParcelReader.e(parcel, iT, C1147ba.CREATOR);
                    break;
                case 14:
                    c1159ca = (C1159ca) SafeParcelReader.e(parcel, iT, C1159ca.CREATOR);
                    break;
                case 15:
                    c1171da = (C1171da) SafeParcelReader.e(parcel, iT, C1171da.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new ma(iV, strF, strF2, bArrB, pointArr, iV2, eaVar, haVar, iaVar, laVar, jaVar, faVar, c1147ba, c1159ca, c1171da);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ma[i10];
    }
}
