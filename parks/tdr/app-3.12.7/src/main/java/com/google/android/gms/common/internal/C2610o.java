package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2610o extends p305x4.a {
    public static final Parcelable.Creator<C2610o> CREATOR = new O();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f26757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f26758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f26759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f26760e;

    public C2610o(int i10, boolean z10, boolean z11, int i11, int i12) {
        this.f26756a = i10;
        this.f26757b = z10;
        this.f26758c = z11;
        this.f26759d = i11;
        this.f26760e = i12;
    }

    public int X() {
        return this.f26760e;
    }

    public boolean Y() {
        return this.f26757b;
    }

    public boolean Z() {
        return this.f26758c;
    }

    public int a0() {
        return this.f26756a;
    }

    public int h() {
        return this.f26759d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, a0());
        p305x4.b.c(parcel, 2, Y());
        p305x4.b.c(parcel, 3, Z());
        p305x4.b.n(parcel, 4, h());
        p305x4.b.n(parcel, 5, X());
        p305x4.b.b(parcel, iA);
    }
}
