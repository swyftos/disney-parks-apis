package com.google.android.gms.internal.identity;

import B4.q;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.C0809c;
import com.google.android.gms.common.internal.C0818l;
import com.google.android.gms.location.LocationRequest;
import java.util.Iterator;
import java.util.List;
import p074y4.a;
import p074y4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Deprecated
public final class E extends a {
    public static final Parcelable.Creator<E> CREATOR = new F();
    LocationRequest a;

    E(LocationRequest locationRequest, List list, boolean z, boolean z2, boolean z3, boolean z8, String str, long j) {
        WorkSource workSource;
        LocationRequest.a aVar = new LocationRequest.a(locationRequest);
        if (list != null) {
            if (list.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C0809c c0809c = (C0809c) it.next();
                    q.a(workSource, c0809c.a, c0809c.b);
                }
            }
            aVar.n(workSource);
        }
        if (z) {
            aVar.c(1);
        }
        if (z2) {
            aVar.l(2);
        }
        if (z3) {
            aVar.m(true);
        }
        if (z8) {
            aVar.k(true);
        }
        if (j != Long.MAX_VALUE) {
            aVar.e(j);
        }
        this.a = aVar.a();
    }

    @Deprecated
    public static E h(String str, LocationRequest locationRequest) {
        return new E(locationRequest, null, false, false, false, false, null, Long.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof E) {
            return C0818l.a(this.a, ((E) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = b.a(parcel);
        b.s(parcel, 1, this.a, i, false);
        b.b(parcel, iA);
    }
}
