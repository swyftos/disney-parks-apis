package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J implements Parcelable.Creator {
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
                case 1:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 2:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 3:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 4:
                    strF4 = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    strF5 = SafeParcelReader.f(parcel, iT);
                    break;
                case 6:
                    strF6 = SafeParcelReader.f(parcel, iT);
                    break;
                case 7:
                    strF7 = SafeParcelReader.f(parcel, iT);
                    break;
                case 8:
                    strF8 = SafeParcelReader.f(parcel, iT);
                    break;
                case 9:
                    strF9 = SafeParcelReader.f(parcel, iT);
                    break;
                case 10:
                    strF10 = SafeParcelReader.f(parcel, iT);
                    break;
                case 11:
                    strF11 = SafeParcelReader.f(parcel, iT);
                    break;
                case 12:
                    strF12 = SafeParcelReader.f(parcel, iT);
                    break;
                case 13:
                    strF13 = SafeParcelReader.f(parcel, iT);
                    break;
                case 14:
                    strF14 = SafeParcelReader.f(parcel, iT);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C1129q(strF, strF2, strF3, strF4, strF5, strF6, strF7, strF8, strF9, strF10, strF11, strF12, strF13, strF14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C1129q[i];
    }
}
