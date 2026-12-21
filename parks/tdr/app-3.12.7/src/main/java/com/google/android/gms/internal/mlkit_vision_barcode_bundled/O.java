package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class O extends p305x4.a {
    public static final Parcelable.Creator<O> CREATOR = new P();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f27819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f27821c;

    public O(float[] fArr, int i10, boolean z10) {
        this.f27819a = fArr;
        this.f27820b = i10;
        this.f27821c = z10;
    }

    public final boolean X() {
        return this.f27821c;
    }

    public final float[] Y() {
        return this.f27819a;
    }

    public final int h() {
        return this.f27820b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        float[] fArr = this.f27819a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.k(parcel, 1, fArr, false);
        p305x4.b.n(parcel, 2, this.f27820b);
        p305x4.b.c(parcel, 3, this.f27821c);
        p305x4.b.b(parcel, iA);
    }
}
