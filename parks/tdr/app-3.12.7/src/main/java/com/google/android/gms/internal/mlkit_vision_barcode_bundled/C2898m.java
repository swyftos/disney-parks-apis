package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2898m extends p305x4.a {
    public static final Parcelable.Creator<C2898m> CREATOR = new C2893l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f28628b;

    public C2898m(int i10, String[] strArr) {
        this.f28627a = i10;
        this.f28628b = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, this.f28627a);
        p305x4.b.v(parcel, 2, this.f28628b, false);
        p305x4.b.b(parcel, iA);
    }
}
