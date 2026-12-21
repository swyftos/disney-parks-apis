package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3212v extends p305x4.a {
    public static final Parcelable.Creator<C3212v> CREATOR = new C3217w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3202t f30336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f30338d;

    C3212v(C3212v c3212v, long j10) {
        C2608m.l(c3212v);
        this.f30335a = c3212v.f30335a;
        this.f30336b = c3212v.f30336b;
        this.f30337c = c3212v.f30337c;
        this.f30338d = j10;
    }

    public final String toString() {
        return "origin=" + this.f30337c + ",name=" + this.f30335a + ",params=" + String.valueOf(this.f30336b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        C3217w.a(this, parcel, i10);
    }

    public C3212v(String str, C3202t c3202t, String str2, long j10) {
        this.f30335a = str;
        this.f30336b = c3202t;
        this.f30337c = str2;
        this.f30338d = j10;
    }
}
