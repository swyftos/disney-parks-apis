package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2601f extends p305x4.a {
    public static final Parcelable.Creator<C2601f> CREATOR = new a0();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final Scope[] f26701o = new Scope[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final com.google.android.gms.common.d[] f26702p = new com.google.android.gms.common.d[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f26703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f26704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f26705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f26706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    IBinder f26707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Scope[] f26708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Bundle f26709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Account f26710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    com.google.android.gms.common.d[] f26711i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    com.google.android.gms.common.d[] f26712j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f26713k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f26714l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f26715m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f26716n;

    C2601f(int i10, int i11, int i12, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, com.google.android.gms.common.d[] dVarArr, com.google.android.gms.common.d[] dVarArr2, boolean z10, int i13, boolean z11, String str2) {
        scopeArr = scopeArr == null ? f26701o : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        dVarArr = dVarArr == null ? f26702p : dVarArr;
        dVarArr2 = dVarArr2 == null ? f26702p : dVarArr2;
        this.f26703a = i10;
        this.f26704b = i11;
        this.f26705c = i12;
        if ("com.google.android.gms".equals(str)) {
            this.f26706d = "com.google.android.gms";
        } else {
            this.f26706d = str;
        }
        if (i10 < 2) {
            this.f26710h = iBinder != null ? AccountAccessor.V(IAccountAccessor.Stub.S(iBinder)) : null;
        } else {
            this.f26707e = iBinder;
            this.f26710h = account;
        }
        this.f26708f = scopeArr;
        this.f26709g = bundle;
        this.f26711i = dVarArr;
        this.f26712j = dVarArr2;
        this.f26713k = z10;
        this.f26714l = i13;
        this.f26715m = z11;
        this.f26716n = str2;
    }

    public final String h() {
        return this.f26716n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        a0.a(this, parcel, i10);
    }
}
