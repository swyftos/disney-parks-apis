package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class a0 implements Parcelable.Creator {
    static void a(C2601f c2601f, Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, c2601f.f26703a);
        p305x4.b.n(parcel, 2, c2601f.f26704b);
        p305x4.b.n(parcel, 3, c2601f.f26705c);
        p305x4.b.u(parcel, 4, c2601f.f26706d, false);
        p305x4.b.m(parcel, 5, c2601f.f26707e, false);
        p305x4.b.x(parcel, 6, c2601f.f26708f, i10, false);
        p305x4.b.e(parcel, 7, c2601f.f26709g, false);
        p305x4.b.s(parcel, 8, c2601f.f26710h, i10, false);
        p305x4.b.x(parcel, 10, c2601f.f26711i, i10, false);
        p305x4.b.x(parcel, 11, c2601f.f26712j, i10, false);
        p305x4.b.c(parcel, 12, c2601f.f26713k);
        p305x4.b.n(parcel, 13, c2601f.f26714l);
        p305x4.b.c(parcel, 14, c2601f.f26715m);
        p305x4.b.u(parcel, 15, c2601f.h(), false);
        p305x4.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        Scope[] scopeArr = C2601f.f26701o;
        Bundle bundle = new Bundle();
        com.google.android.gms.common.d[] dVarArr = C2601f.f26702p;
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
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    scopeArr = (Scope[]) SafeParcelReader.i(parcel, iT, Scope.CREATOR);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    bundle = SafeParcelReader.a(parcel, iT);
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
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
        return new C2601f(iV, iV2, iV3, strF, iBinderU, scopeArr, bundle, account, dVarArr, dVarArr2, zM, iV4, zM2, strF2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2601f[i10];
    }
}
