package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0823q extends p074y4.a {
    public static final Parcelable.Creator<C0823q> CREATOR = new C0827v();
    private final int a;
    private List b;

    public C0823q(int i, List list) {
        this.a = i;
        this.b = list;
    }

    public final List X() {
        return this.b;
    }

    public final void Y(C0817k c0817k) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        this.b.add(c0817k);
    }

    public final int h() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.n(parcel, 1, this.a);
        p074y4.b.y(parcel, 2, this.b, false);
        p074y4.b.b(parcel, iA);
    }
}
