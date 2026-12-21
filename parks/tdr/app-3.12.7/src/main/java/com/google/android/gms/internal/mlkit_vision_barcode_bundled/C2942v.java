package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2942v extends p305x4.a {
    public static final Parcelable.Creator<C2942v> CREATOR = new V();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28722b;

    public C2942v(String str, String str2) {
        this.f28721a = str;
        this.f28722b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f28721a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 1, str, false);
        p305x4.b.u(parcel, 2, this.f28722b, false);
        p305x4.b.b(parcel, iA);
    }
}
