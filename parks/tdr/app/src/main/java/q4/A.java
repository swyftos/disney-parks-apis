package Q4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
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
                    case 6:
                        jX = SafeParcelReader.x(parcel, iT);
                        break;
                    case 7:
                        bO = SafeParcelReader.o(parcel, iT);
                        break;
                    case 8:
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
        return new C0750a(fArrC, fR, fR2, jX, bO, fR3, fR4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C0750a[i];
    }
}
