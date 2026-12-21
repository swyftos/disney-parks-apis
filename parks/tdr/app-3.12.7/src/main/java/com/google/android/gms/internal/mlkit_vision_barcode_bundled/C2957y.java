package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2957y extends p305x4.a {
    public static final Parcelable.Creator<C2957y> CREATOR = new C2962z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f28745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Point[] f28746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f28747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final r f28748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C2937u f28749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C2942v f28750i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C2952x f28751j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C2947w f28752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C2927s f28753l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C2908o f28754m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final C2913p f28755n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final C2918q f28756o;

    public C2957y(int i10, String str, String str2, byte[] bArr, Point[] pointArr, int i11, r rVar, C2937u c2937u, C2942v c2942v, C2952x c2952x, C2947w c2947w, C2927s c2927s, C2908o c2908o, C2913p c2913p, C2918q c2918q) {
        this.f28742a = i10;
        this.f28743b = str;
        this.f28744c = str2;
        this.f28745d = bArr;
        this.f28746e = pointArr;
        this.f28747f = i11;
        this.f28748g = rVar;
        this.f28749h = c2937u;
        this.f28750i = c2942v;
        this.f28751j = c2952x;
        this.f28752k = c2947w;
        this.f28753l = c2927s;
        this.f28754m = c2908o;
        this.f28755n = c2913p;
        this.f28756o = c2918q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f28742a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, i11);
        p305x4.b.u(parcel, 2, this.f28743b, false);
        p305x4.b.u(parcel, 3, this.f28744c, false);
        p305x4.b.g(parcel, 4, this.f28745d, false);
        p305x4.b.x(parcel, 5, this.f28746e, i10, false);
        p305x4.b.n(parcel, 6, this.f28747f);
        p305x4.b.s(parcel, 7, this.f28748g, i10, false);
        p305x4.b.s(parcel, 8, this.f28749h, i10, false);
        p305x4.b.s(parcel, 9, this.f28750i, i10, false);
        p305x4.b.s(parcel, 10, this.f28751j, i10, false);
        p305x4.b.s(parcel, 11, this.f28752k, i10, false);
        p305x4.b.s(parcel, 12, this.f28753l, i10, false);
        p305x4.b.s(parcel, 13, this.f28754m, i10, false);
        p305x4.b.s(parcel, 14, this.f28755n, i10, false);
        p305x4.b.s(parcel, 15, this.f28756o, i10, false);
        p305x4.b.b(parcel, iA);
    }
}
