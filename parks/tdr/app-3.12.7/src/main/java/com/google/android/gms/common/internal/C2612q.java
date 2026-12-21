package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2612q extends p305x4.a {
    public static final Parcelable.Creator<C2612q> CREATOR = new C2616v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f26764b;

    public C2612q(int i10, List list) {
        this.f26763a = i10;
        this.f26764b = list;
    }

    public final List X() {
        return this.f26764b;
    }

    public final void Y(C2606k c2606k) {
        if (this.f26764b == null) {
            this.f26764b = new ArrayList();
        }
        this.f26764b.add(c2606k);
    }

    public final int h() {
        return this.f26763a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, this.f26763a);
        p305x4.b.y(parcel, 2, this.f26764b, false);
        p305x4.b.b(parcel, iA);
    }
}
