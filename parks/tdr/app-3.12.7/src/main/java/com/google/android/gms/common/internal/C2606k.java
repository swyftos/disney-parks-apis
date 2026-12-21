package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2606k extends p305x4.a {
    public static final Parcelable.Creator<C2606k> CREATOR = new G();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f26743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f26744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f26745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f26746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f26747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f26748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f26749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f26750i;

    public C2606k(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13, int i14) {
        this.f26742a = i10;
        this.f26743b = i11;
        this.f26744c = i12;
        this.f26745d = j10;
        this.f26746e = j11;
        this.f26747f = str;
        this.f26748g = str2;
        this.f26749h = i13;
        this.f26750i = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f26742a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, i11);
        p305x4.b.n(parcel, 2, this.f26743b);
        p305x4.b.n(parcel, 3, this.f26744c);
        p305x4.b.q(parcel, 4, this.f26745d);
        p305x4.b.q(parcel, 5, this.f26746e);
        p305x4.b.u(parcel, 6, this.f26747f, false);
        p305x4.b.u(parcel, 7, this.f26748g, false);
        p305x4.b.n(parcel, 8, this.f26749h);
        p305x4.b.n(parcel, 9, this.f26750i);
        p305x4.b.b(parcel, iA);
    }
}
