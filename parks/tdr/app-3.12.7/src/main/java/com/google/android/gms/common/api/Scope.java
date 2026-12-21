package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Scope extends p305x4.a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f26348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f26349b;

    Scope(int i10, String str) {
        C2608m.g(str, "scopeUri must not be null or empty");
        this.f26348a = i10;
        this.f26349b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f26349b.equals(((Scope) obj).f26349b);
        }
        return false;
    }

    public String h() {
        return this.f26349b;
    }

    public int hashCode() {
        return this.f26349b.hashCode();
    }

    public String toString() {
        return this.f26349b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f26348a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.n(parcel, 1, i11);
        p305x4.b.u(parcel, 2, h(), false);
        p305x4.b.b(parcel, iA);
    }

    public Scope(String str) {
        this(1, str);
    }
}
