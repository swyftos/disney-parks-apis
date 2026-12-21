package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2607l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class d extends p305x4.a {
    public static final Parcelable.Creator<d> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    private final int f26578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f26579c;

    public d(String str, int i10, long j10) {
        this.f26577a = str;
        this.f26578b = i10;
        this.f26579c = j10;
    }

    public long X() {
        long j10 = this.f26579c;
        return j10 == -1 ? this.f26578b : j10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (((h() != null && h().equals(dVar.h())) || (h() == null && dVar.h() == null)) && X() == dVar.X()) {
                return true;
            }
        }
        return false;
    }

    public String h() {
        return this.f26577a;
    }

    public final int hashCode() {
        return C2607l.b(h(), Long.valueOf(X()));
    }

    public final String toString() {
        C2607l.a aVarC = C2607l.c(this);
        aVarC.a("name", h());
        aVarC.a("version", Long.valueOf(X()));
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.u(parcel, 1, h(), false);
        p305x4.b.n(parcel, 2, this.f26578b);
        p305x4.b.q(parcel, 3, X());
        p305x4.b.b(parcel, iA);
    }

    public d(String str, long j10) {
        this.f26577a = str;
        this.f26579c = j10;
        this.f26578b = -1;
    }
}
