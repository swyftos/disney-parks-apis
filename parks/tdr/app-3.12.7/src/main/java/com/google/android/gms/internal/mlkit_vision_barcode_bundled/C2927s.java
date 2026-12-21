package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2927s extends p305x4.a {
    public static final Parcelable.Creator<C2927s> CREATOR = new L();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f28702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f28703b;

    public C2927s(double d10, double d11) {
        this.f28702a = d10;
        this.f28703b = d11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        double d10 = this.f28702a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.h(parcel, 1, d10);
        p305x4.b.h(parcel, 2, this.f28703b);
        p305x4.b.b(parcel, iA);
    }
}
