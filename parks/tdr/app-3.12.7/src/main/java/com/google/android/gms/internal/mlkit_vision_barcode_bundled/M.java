package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class M extends p305x4.a {
    public static final Parcelable.Creator<M> CREATOR = new N();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f27808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f27809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f27810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f27811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f27812e;

    public M(boolean z10, byte[] bArr, boolean z11, float f10, boolean z12) {
        this.f27808a = z10;
        this.f27809b = bArr;
        this.f27810c = z11;
        this.f27811d = f10;
        this.f27812e = z12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        boolean z10 = this.f27808a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.c(parcel, 1, z10);
        p305x4.b.g(parcel, 2, this.f27809b, false);
        p305x4.b.c(parcel, 3, this.f27810c);
        p305x4.b.j(parcel, 4, this.f27811d);
        p305x4.b.c(parcel, 5, this.f27812e);
        p305x4.b.b(parcel, iA);
    }
}
