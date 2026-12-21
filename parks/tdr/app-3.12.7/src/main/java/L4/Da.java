package L4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Da implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        String strF5 = null;
        String strF6 = null;
        String strF7 = null;
        String strF8 = null;
        String strF9 = null;
        String strF10 = null;
        String strF11 = null;
        String strF12 = null;
        String strF13 = null;
        String strF14 = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 2:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    strF4 = SafeParcelReader.f(parcel, iT);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    strF5 = SafeParcelReader.f(parcel, iT);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    strF6 = SafeParcelReader.f(parcel, iT);
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    strF7 = SafeParcelReader.f(parcel, iT);
                    break;
                case 9:
                    strF8 = SafeParcelReader.f(parcel, iT);
                    break;
                case 10:
                    strF9 = SafeParcelReader.f(parcel, iT);
                    break;
                case 11:
                    strF10 = SafeParcelReader.f(parcel, iT);
                    break;
                case 12:
                    strF11 = SafeParcelReader.f(parcel, iT);
                    break;
                case 13:
                    strF12 = SafeParcelReader.f(parcel, iT);
                    break;
                case 14:
                    strF13 = SafeParcelReader.f(parcel, iT);
                    break;
                case 15:
                    strF14 = SafeParcelReader.f(parcel, iT);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C1254l4(strF, strF2, strF3, strF4, strF5, strF6, strF7, strF8, strF9, strF10, strF11, strF12, strF13, strF14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1254l4[i10];
    }
}
