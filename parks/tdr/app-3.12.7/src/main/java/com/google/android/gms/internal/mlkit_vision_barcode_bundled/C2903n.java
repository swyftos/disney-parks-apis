package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2903n extends p305x4.a {
    public static final Parcelable.Creator<C2903n> CREATOR = new G();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f28633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f28634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f28635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f28636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f28637g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f28638h;

    public C2903n(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, String str) {
        this.f28631a = i10;
        this.f28632b = i11;
        this.f28633c = i12;
        this.f28634d = i13;
        this.f28635e = i14;
        this.f28636f = i15;
        this.f28637g = z10;
        this.f28638h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f28631a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, i11);
        p305x4.b.n(parcel, 2, this.f28632b);
        p305x4.b.n(parcel, 3, this.f28633c);
        p305x4.b.n(parcel, 4, this.f28634d);
        p305x4.b.n(parcel, 5, this.f28635e);
        p305x4.b.n(parcel, 6, this.f28636f);
        p305x4.b.c(parcel, 7, this.f28637g);
        p305x4.b.u(parcel, 8, this.f28638h, false);
        p305x4.b.b(parcel, iA);
    }
}
