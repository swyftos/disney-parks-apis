package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2932t extends p305x4.a {
    public static final Parcelable.Creator<C2932t> CREATOR = new T();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f28711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f28712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f28713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f28714g;

    public C2932t(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f28708a = str;
        this.f28709b = str2;
        this.f28710c = str3;
        this.f28711d = str4;
        this.f28712e = str5;
        this.f28713f = str6;
        this.f28714g = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f28708a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 1, str, false);
        p305x4.b.u(parcel, 2, this.f28709b, false);
        p305x4.b.u(parcel, 3, this.f28710c, false);
        p305x4.b.u(parcel, 4, this.f28711d, false);
        p305x4.b.u(parcel, 5, this.f28712e, false);
        p305x4.b.u(parcel, 6, this.f28713f, false);
        p305x4.b.u(parcel, 7, this.f28714g, false);
        p305x4.b.b(parcel, iA);
    }
}
