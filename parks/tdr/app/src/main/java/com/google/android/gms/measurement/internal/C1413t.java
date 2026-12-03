package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1413t extends p074y4.a implements Iterable<String> {
    public static final Parcelable.Creator<C1413t> CREATOR = new C1418u();
    private final Bundle a;

    C1413t(Bundle bundle) {
        this.a = bundle;
    }

    public final Bundle Y() {
        return new Bundle(this.a);
    }

    final Double Z(String str) {
        return Double.valueOf(this.a.getDouble("value"));
    }

    final Long a0(String str) {
        return Long.valueOf(this.a.getLong("value"));
    }

    final Object b0(String str) {
        return this.a.get(str);
    }

    final String c0(String str) {
        return this.a.getString(str);
    }

    public final int h() {
        return this.a.size();
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new C1408s(this);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.e(parcel, 2, Y(), false);
        p074y4.b.b(parcel, iA);
    }
}
