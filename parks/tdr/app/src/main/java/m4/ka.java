package M4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class ka implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        O5 o9 = null;
        String strF = null;
        String strF2 = null;
        C0402p6[] c0402p6Arr = null;
        M4[] m4Arr = null;
        String[] strArrG = null;
        C0310h2[] c0310h2Arr = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 2:
                    o9 = (O5) SafeParcelReader.e(parcel, iT, O5.CREATOR);
                    break;
                case 3:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    c0402p6Arr = (C0402p6[]) SafeParcelReader.i(parcel, iT, C0402p6.CREATOR);
                    break;
                case 6:
                    m4Arr = (M4[]) SafeParcelReader.i(parcel, iT, M4.CREATOR);
                    break;
                case 7:
                    strArrG = SafeParcelReader.g(parcel, iT);
                    break;
                case 8:
                    c0310h2Arr = (C0310h2[]) SafeParcelReader.i(parcel, iT, C0310h2.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new K3(o9, strF, strF2, c0402p6Arr, m4Arr, strArrG, c0310h2Arr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new K3[i];
    }
}
