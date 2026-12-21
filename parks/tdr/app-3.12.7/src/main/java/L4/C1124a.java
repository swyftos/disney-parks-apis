package L4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: renamed from: L4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1124a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strF = null;
        String strF2 = null;
        int iV = 0;
        String strF3 = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 2) {
                iV = SafeParcelReader.v(parcel, iT);
            } else if (iL == 3) {
                strF = SafeParcelReader.f(parcel, iT);
            } else if (iL == 4) {
                strF3 = SafeParcelReader.f(parcel, iT);
            } else if (iL != 5) {
                SafeParcelReader.B(parcel, iT);
            } else {
                strF2 = SafeParcelReader.f(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new M4(iV, strF, strF3, strF2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new M4[i10];
    }
}
