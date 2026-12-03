package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0818l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class d extends p074y4.a {
    public static final Parcelable.Creator<d> CREATOR = new l();
    private final String a;

    @Deprecated
    private final int b;
    private final long c;

    public d(String str, int i, long j) {
        this.a = str;
        this.b = i;
        this.c = j;
    }

    public long X() {
        long j = this.c;
        return j == -1 ? this.b : j;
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
        return this.a;
    }

    public final int hashCode() {
        return C0818l.b(h(), Long.valueOf(X()));
    }

    public final String toString() {
        C0818l.a aVarC = C0818l.c(this);
        aVarC.a("name", h());
        aVarC.a("version", Long.valueOf(X()));
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.u(parcel, 1, h(), false);
        p074y4.b.n(parcel, 2, this.b);
        p074y4.b.q(parcel, 3, X());
        p074y4.b.b(parcel, iA);
    }

    public d(String str, long j) {
        this.a = str;
        this.c = j;
        this.b = -1;
    }
}
