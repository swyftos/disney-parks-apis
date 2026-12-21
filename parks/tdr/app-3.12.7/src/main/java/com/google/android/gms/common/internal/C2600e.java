package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2600e extends p305x4.a {
    public static final Parcelable.Creator<C2600e> CREATOR = new Z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2610o f26695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f26696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f26697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f26698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f26699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f26700f;

    public C2600e(C2610o c2610o, boolean z10, boolean z11, int[] iArr, int i10, int[] iArr2) {
        this.f26695a = c2610o;
        this.f26696b = z10;
        this.f26697c = z11;
        this.f26698d = iArr;
        this.f26699e = i10;
        this.f26700f = iArr2;
    }

    public int[] X() {
        return this.f26698d;
    }

    public int[] Y() {
        return this.f26700f;
    }

    public boolean Z() {
        return this.f26696b;
    }

    public boolean a0() {
        return this.f26697c;
    }

    public final C2610o b0() {
        return this.f26695a;
    }

    public int h() {
        return this.f26699e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.s(parcel, 1, this.f26695a, i10, false);
        p305x4.b.c(parcel, 2, Z());
        p305x4.b.c(parcel, 3, a0());
        p305x4.b.o(parcel, 4, X(), false);
        p305x4.b.n(parcel, 5, h());
        p305x4.b.o(parcel, 6, Y(), false);
        p305x4.b.b(parcel, iA);
    }
}
