package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class q4 implements Parcelable.Creator {
    static void a(p4 p4Var, Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, p4Var.a);
        p074y4.b.u(parcel, 2, p4Var.b, false);
        p074y4.b.q(parcel, 3, p4Var.c);
        p074y4.b.r(parcel, 4, p4Var.d, false);
        p074y4.b.l(parcel, 5, null, false);
        p074y4.b.u(parcel, 6, p4Var.e, false);
        p074y4.b.u(parcel, 7, p4Var.f, false);
        p074y4.b.i(parcel, 8, p4Var.g, false);
        p074y4.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        int iV = 0;
        String strF = null;
        Long lY = null;
        Float fS = null;
        String strF2 = null;
        String strF3 = null;
        Double dQ = null;
        long jX = 0;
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
                    jX = SafeParcelReader.x(parcel, iT);
                    break;
                case 4:
                    lY = SafeParcelReader.y(parcel, iT);
                    break;
                case 5:
                    fS = SafeParcelReader.s(parcel, iT);
                    break;
                case 6:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
                case 7:
                    strF3 = SafeParcelReader.f(parcel, iT);
                    break;
                case 8:
                    dQ = SafeParcelReader.q(parcel, iT);
                    break;
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new p4(iV, strF, jX, lY, fS, strF2, strF3, dQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new p4[i];
    }
}
