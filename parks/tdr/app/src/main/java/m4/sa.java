package M4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class sa implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        ga gaVar = null;
        String strF = null;
        String strF2 = null;
        ha[] haVarArr = null;
        ea[] eaVarArr = null;
        String[] strArrG = null;
        Z9[] z9Arr = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    gaVar = (ga) SafeParcelReader.e(parcel, iT, ga.CREATOR);
                    break;
                case 2:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    haVarArr = (ha[]) SafeParcelReader.i(parcel, iT, ha.CREATOR);
                    break;
                case 5:
                    eaVarArr = (ea[]) SafeParcelReader.i(parcel, iT, ea.CREATOR);
                    break;
                case 6:
                    strArrG = SafeParcelReader.g(parcel, iT);
                    break;
                case 7:
                    z9Arr = (Z9[]) SafeParcelReader.i(parcel, iT, Z9.CREATOR);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C0261ca(gaVar, strF, strF2, haVarArr, eaVarArr, strArrG, z9Arr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C0261ca[i];
    }
}
