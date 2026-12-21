package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3202t extends p305x4.a implements Iterable<String> {
    public static final Parcelable.Creator<C3202t> CREATOR = new C3207u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f30301a;

    C3202t(Bundle bundle) {
        this.f30301a = bundle;
    }

    public final Bundle Y() {
        return new Bundle(this.f30301a);
    }

    final Double Z(String str) {
        return Double.valueOf(this.f30301a.getDouble("value"));
    }

    final Long a0(String str) {
        return Long.valueOf(this.f30301a.getLong("value"));
    }

    final Object b0(String str) {
        return this.f30301a.get(str);
    }

    final String c0(String str) {
        return this.f30301a.getString(str);
    }

    public final int h() {
        return this.f30301a.size();
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new C3197s(this);
    }

    public final String toString() {
        return this.f30301a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.e(parcel, 2, Y(), false);
        p305x4.b.b(parcel, iA);
    }
}
