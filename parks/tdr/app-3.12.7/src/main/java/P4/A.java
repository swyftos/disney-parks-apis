package P4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class A implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        float fR = 0.0f;
        float fR2 = 0.0f;
        float fR3 = 0.0f;
        float fR4 = 0.0f;
        byte bO = 0;
        long jX = 0;
        float[] fArrC = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL != 1) {
                switch (iL) {
                    case 4:
                        fR = SafeParcelReader.r(parcel, iT);
                        break;
                    case 5:
                        fR2 = SafeParcelReader.r(parcel, iT);
                        break;
                    case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        jX = SafeParcelReader.x(parcel, iT);
                        break;
                    case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        bO = SafeParcelReader.o(parcel, iT);
                        break;
                    case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                        fR3 = SafeParcelReader.r(parcel, iT);
                        break;
                    case 9:
                        fR4 = SafeParcelReader.r(parcel, iT);
                        break;
                    default:
                        SafeParcelReader.B(parcel, iT);
                        break;
                }
            } else {
                fArrC = SafeParcelReader.c(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C1675a(fArrC, fR, fR2, jX, bO, fR3, fR4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1675a[i10];
    }
}
