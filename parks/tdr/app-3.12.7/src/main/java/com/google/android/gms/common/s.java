package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class s extends p305x4.a {
    public static final Parcelable.Creator<s> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f26833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f26834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f26835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f26836d;

    s(boolean z10, String str, int i10, int i11) {
        this.f26833a = z10;
        this.f26834b = str;
        this.f26835c = A.a(i10) - 1;
        this.f26836d = m.a(i11) - 1;
    }

    public final boolean X() {
        return this.f26833a;
    }

    public final int Y() {
        return m.a(this.f26836d);
    }

    public final int Z() {
        return A.a(this.f26835c);
    }

    public final String h() {
        return this.f26834b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.c(parcel, 1, this.f26833a);
        p305x4.b.u(parcel, 2, this.f26834b, false);
        p305x4.b.n(parcel, 3, this.f26835c);
        p305x4.b.n(parcel, 4, this.f26836d);
        p305x4.b.b(parcel, iA);
    }
}
