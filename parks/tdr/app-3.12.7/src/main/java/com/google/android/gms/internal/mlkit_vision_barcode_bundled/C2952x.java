package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2952x extends p305x4.a {
    public static final Parcelable.Creator<C2952x> CREATOR = new Y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f28739c;

    public C2952x(String str, String str2, int i10) {
        this.f28737a = str;
        this.f28738b = str2;
        this.f28739c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f28737a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 1, str, false);
        p305x4.b.u(parcel, 2, this.f28738b, false);
        p305x4.b.n(parcel, 3, this.f28739c);
        p305x4.b.b(parcel, iA);
    }
}
