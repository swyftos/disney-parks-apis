package M4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: renamed from: M4.r9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0426r9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strF = null;
        int iV = 0;
        int iV2 = 0;
        int iV3 = 0;
        int iV4 = 0;
        int iV5 = 0;
        int iV6 = 0;
        boolean zM = false;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 2:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 3:
                    iV2 = SafeParcelReader.v(parcel, iT);
                    break;
                case 4:
                    iV3 = SafeParcelReader.v(parcel, iT);
                    break;
                case 5:
                    iV4 = SafeParcelReader.v(parcel, iT);
                    break;
                case 6:
                    iV5 = SafeParcelReader.v(parcel, iT);
                    break;
                case 7:
                    iV6 = SafeParcelReader.v(parcel, iT);
                    break;
                case 8:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 9:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new I2(iV, iV2, iV3, iV4, iV5, iV6, zM, strF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new I2[i];
    }
}
