package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Z extends p305x4.a {
    public static final Parcelable.Creator<Z> CREATOR = new C2839a0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f27918e;

    public Z(int i10, int i11, int i12, int i13, long j10) {
        this.f27914a = i10;
        this.f27915b = i11;
        this.f27916c = i12;
        this.f27917d = i13;
        this.f27918e = j10;
    }

    public final int X() {
        return this.f27914a;
    }

    public final int Y() {
        return this.f27917d;
    }

    public final int Z() {
        return this.f27915b;
    }

    public final int h() {
        return this.f27916c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, this.f27914a);
        p305x4.b.n(parcel, 2, this.f27915b);
        p305x4.b.n(parcel, 3, this.f27916c);
        p305x4.b.n(parcel, 4, this.f27917d);
        p305x4.b.q(parcel, 5, this.f27918e);
        p305x4.b.b(parcel, iA);
    }
}
