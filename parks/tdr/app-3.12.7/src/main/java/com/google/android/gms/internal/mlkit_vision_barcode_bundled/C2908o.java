package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2908o extends p305x4.a {
    public static final Parcelable.Creator<C2908o> CREATOR = new H();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f28655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f28656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C2903n f28657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C2903n f28658g;

    public C2908o(String str, String str2, String str3, String str4, String str5, C2903n c2903n, C2903n c2903n2) {
        this.f28652a = str;
        this.f28653b = str2;
        this.f28654c = str3;
        this.f28655d = str4;
        this.f28656e = str5;
        this.f28657f = c2903n;
        this.f28658g = c2903n2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f28652a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 1, str, false);
        p305x4.b.u(parcel, 2, this.f28653b, false);
        p305x4.b.u(parcel, 3, this.f28654c, false);
        p305x4.b.u(parcel, 4, this.f28655d, false);
        p305x4.b.u(parcel, 5, this.f28656e, false);
        p305x4.b.s(parcel, 6, this.f28657f, i10, false);
        p305x4.b.s(parcel, 7, this.f28658g, i10, false);
        p305x4.b.b(parcel, iA);
    }
}
