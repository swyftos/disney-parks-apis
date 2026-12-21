package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2947w extends p305x4.a {
    public static final Parcelable.Creator<C2947w> CREATOR = new X();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28735b;

    public C2947w(String str, String str2) {
        this.f28734a = str;
        this.f28735b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f28734a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 1, str, false);
        p305x4.b.u(parcel, 2, this.f28735b, false);
        p305x4.b.b(parcel, iA);
    }
}
