package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C extends p305x4.a {
    public static final Parcelable.Creator<C> CREATOR = new D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f27740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q f27741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f27742c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f27743d;

    public C(O o10, Q q10, boolean z10, boolean z11) {
        this.f27740a = o10;
        this.f27741b = q10;
        this.f27743d = z11;
    }

    public final boolean X() {
        return this.f27743d;
    }

    public final O h() {
        return this.f27740a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.s(parcel, 1, this.f27740a, i10, false);
        p305x4.b.s(parcel, 2, this.f27741b, i10, false);
        p305x4.b.c(parcel, 3, this.f27742c);
        p305x4.b.c(parcel, 4, this.f27743d);
        p305x4.b.b(parcel, iA);
    }
}
