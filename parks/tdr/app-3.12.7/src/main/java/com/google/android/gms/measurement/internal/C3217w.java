package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3217w implements Parcelable.Creator {
    static void a(C3212v c3212v, Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 2, c3212v.f30335a, false);
        p305x4.b.s(parcel, 3, c3212v.f30336b, i10, false);
        p305x4.b.u(parcel, 4, c3212v.f30337c, false);
        p305x4.b.q(parcel, 5, c3212v.f30338d);
        p305x4.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        String strF = null;
        C3202t c3202t = null;
        String strF2 = null;
        long jX = 0;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            int iL = SafeParcelReader.l(iT);
            if (iL == 2) {
                strF = SafeParcelReader.f(parcel, iT);
            } else if (iL == 3) {
                c3202t = (C3202t) SafeParcelReader.e(parcel, iT, C3202t.CREATOR);
            } else if (iL == 4) {
                strF2 = SafeParcelReader.f(parcel, iT);
            } else if (iL != 5) {
                SafeParcelReader.B(parcel, iT);
            } else {
                jX = SafeParcelReader.x(parcel, iT);
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C3212v(strF, c3202t, strF2, jX);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3212v[i10];
    }
}
