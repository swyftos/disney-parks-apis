package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2913p extends p305x4.a {
    public static final Parcelable.Creator<C2913p> CREATOR = new I();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2932t f28660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C2937u[] f28663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r[] f28664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String[] f28665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C2898m[] f28666g;

    public C2913p(C2932t c2932t, String str, String str2, C2937u[] c2937uArr, r[] rVarArr, String[] strArr, C2898m[] c2898mArr) {
        this.f28660a = c2932t;
        this.f28661b = str;
        this.f28662c = str2;
        this.f28663d = c2937uArr;
        this.f28664e = rVarArr;
        this.f28665f = strArr;
        this.f28666g = c2898mArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        C2932t c2932t = this.f28660a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.s(parcel, 1, c2932t, i10, false);
        p305x4.b.u(parcel, 2, this.f28661b, false);
        p305x4.b.u(parcel, 3, this.f28662c, false);
        p305x4.b.x(parcel, 4, this.f28663d, i10, false);
        p305x4.b.x(parcel, 5, this.f28664e, i10, false);
        p305x4.b.v(parcel, 6, this.f28665f, false);
        p305x4.b.x(parcel, 7, this.f28666g, i10, false);
        p305x4.b.b(parcel, iA);
    }
}
