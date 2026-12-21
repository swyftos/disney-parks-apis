package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2918q extends p305x4.a {
    public static final Parcelable.Creator<C2918q> CREATOR = new J();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f28678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f28679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f28680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f28681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f28682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f28683i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f28684j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f28685k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f28686l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f28687m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f28688n;

    public C2918q(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.f28675a = str;
        this.f28676b = str2;
        this.f28677c = str3;
        this.f28678d = str4;
        this.f28679e = str5;
        this.f28680f = str6;
        this.f28681g = str7;
        this.f28682h = str8;
        this.f28683i = str9;
        this.f28684j = str10;
        this.f28685k = str11;
        this.f28686l = str12;
        this.f28687m = str13;
        this.f28688n = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f28675a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 1, str, false);
        p305x4.b.u(parcel, 2, this.f28676b, false);
        p305x4.b.u(parcel, 3, this.f28677c, false);
        p305x4.b.u(parcel, 4, this.f28678d, false);
        p305x4.b.u(parcel, 5, this.f28679e, false);
        p305x4.b.u(parcel, 6, this.f28680f, false);
        p305x4.b.u(parcel, 7, this.f28681g, false);
        p305x4.b.u(parcel, 8, this.f28682h, false);
        p305x4.b.u(parcel, 9, this.f28683i, false);
        p305x4.b.u(parcel, 10, this.f28684j, false);
        p305x4.b.u(parcel, 11, this.f28685k, false);
        p305x4.b.u(parcel, 12, this.f28686l, false);
        p305x4.b.u(parcel, 13, this.f28687m, false);
        p305x4.b.u(parcel, 14, this.f28688n, false);
        p305x4.b.b(parcel, iA);
    }
}
