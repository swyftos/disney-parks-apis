package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class H extends p305x4.a {
    public static final Parcelable.Creator<H> CREATOR = new I();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f26603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Account f26604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f26605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final GoogleSignInAccount f26606d;

    H(int i10, Account account, int i11, GoogleSignInAccount googleSignInAccount) {
        this.f26603a = i10;
        this.f26604b = account;
        this.f26605c = i11;
        this.f26606d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f26603a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, i11);
        p305x4.b.s(parcel, 2, this.f26604b, i10, false);
        p305x4.b.n(parcel, 3, this.f26605c);
        p305x4.b.s(parcel, 4, this.f26606d, i10, false);
        p305x4.b.b(parcel, iA);
    }

    public H(Account account, int i10, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i10, googleSignInAccount);
    }
}
