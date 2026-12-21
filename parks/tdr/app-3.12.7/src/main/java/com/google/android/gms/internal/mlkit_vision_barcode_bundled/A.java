package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class A extends p305x4.a {
    public static final Parcelable.Creator<A> CREATOR = new B();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f27735b;

    public A(int i10, boolean z10) {
        this.f27734a = i10;
        this.f27735b = z10;
    }

    public final boolean X() {
        return this.f27735b;
    }

    public final int h() {
        return this.f27734a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, this.f27734a);
        p305x4.b.c(parcel, 2, this.f27735b);
        p305x4.b.b(parcel, iA);
    }
}
