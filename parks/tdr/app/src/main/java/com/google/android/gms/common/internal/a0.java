package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class a0 implements Parcelable.Creator {
    static void a(C0812f c0812f, Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, c0812f.a);
        p074y4.b.n(parcel, 2, c0812f.b);
        p074y4.b.n(parcel, 3, c0812f.c);
        p074y4.b.u(parcel, 4, c0812f.d, false);
        p074y4.b.m(parcel, 5, c0812f.e, false);
        p074y4.b.x(parcel, 6, c0812f.f, i, false);
        p074y4.b.e(parcel, 7, c0812f.g, false);
        p074y4.b.s(parcel, 8, c0812f.h, i, false);
        p074y4.b.x(parcel, 10, c0812f.i, i, false);
        p074y4.b.x(parcel, 11, c0812f.j, i, false);
        p074y4.b.c(parcel, 12, c0812f.k);
        p074y4.b.n(parcel, 13, c0812f.l);
        p074y4.b.c(parcel, 14, c0812f.m);
        p074y4.b.u(parcel, 15, c0812f.h(), false);
        p074y4.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        Scope[] scopeArr = C0812f.o;
        Bundle bundle = new Bundle();
        com.google.android.gms.common.d[] dVarArr = C0812f.p;
        com.google.android.gms.common.d[] dVarArr2 = dVarArr;
        String strF = null;
        IBinder iBinderU = null;
        Account account = null;
        String strF2 = null;
        int iV = 0;
        int iV2 = 0;
        int iV3 = 0;
        boolean zM = false;
        int iV4 = 0;
        boolean zM2 = false;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 2:
                    iV2 = SafeParcelReader.v(parcel, iT);
                    break;
                case 3:
                    iV3 = SafeParcelReader.v(parcel, iT);
                    break;
                case 4:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
                case 5:
                    iBinderU = SafeParcelReader.u(parcel, iT);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.i(parcel, iT, Scope.CREATOR);
                    break;
                case 7:
                    bundle = SafeParcelReader.a(parcel, iT);
                    break;
                case 8:
                    account = (Account) SafeParcelReader.e(parcel, iT, Account.CREATOR);
                    break;
                case 9:
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
                case 10:
                    dVarArr = (com.google.android.gms.common.d[]) SafeParcelReader.i(parcel, iT, com.google.android.gms.common.d.CREATOR);
                    break;
                case 11:
                    dVarArr2 = (com.google.android.gms.common.d[]) SafeParcelReader.i(parcel, iT, com.google.android.gms.common.d.CREATOR);
                    break;
                case 12:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 13:
                    iV4 = SafeParcelReader.v(parcel, iT);
                    break;
                case 14:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
                case 15:
                    strF2 = SafeParcelReader.f(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C0812f(iV, iV2, iV3, strF, iBinderU, scopeArr, bundle, account, dVarArr, dVarArr2, zM, iV4, zM2, strF2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C0812f[i];
    }
}
