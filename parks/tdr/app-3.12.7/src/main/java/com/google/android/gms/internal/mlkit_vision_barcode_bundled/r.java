package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class r extends p305x4.a {
    public static final Parcelable.Creator<r> CREATOR = new K();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f28695d;

    public r(int i10, String str, String str2, String str3) {
        this.f28692a = i10;
        this.f28693b = str;
        this.f28694c = str2;
        this.f28695d = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f28692a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, i11);
        p305x4.b.u(parcel, 2, this.f28693b, false);
        p305x4.b.u(parcel, 3, this.f28694c, false);
        p305x4.b.u(parcel, 4, this.f28695d, false);
        p305x4.b.b(parcel, iA);
    }
}
