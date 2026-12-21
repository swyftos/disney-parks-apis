package L4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class ka implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        O5 o10 = null;
        String strF = null;
        String strF2 = null;
        C1300p6[] c1300p6Arr = null;
        M4[] m4Arr = null;
        String[] strArrG = null;
        C1208h2[] c1208h2Arr = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 2:
                    o10 = (O5) SafeParcelReader.e(parcel, iT, O5.CREATOR);
                    break;
                case 3:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    c1300p6Arr = (C1300p6[]) SafeParcelReader.i(parcel, iT, C1300p6.CREATOR);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    m4Arr = (M4[]) SafeParcelReader.i(parcel, iT, M4.CREATOR);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    strArrG = SafeParcelReader.g(parcel, iT);
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    c1208h2Arr = (C1208h2[]) SafeParcelReader.i(parcel, iT, C1208h2.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new K3(o10, strF, strF2, c1300p6Arr, m4Arr, strArrG, c1208h2Arr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new K3[i10];
    }
}
