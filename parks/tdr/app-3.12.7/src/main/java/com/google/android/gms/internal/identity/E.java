package com.google.android.gms.internal.identity;

import A4.p;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.C2598c;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.location.LocationRequest;
import java.util.Iterator;
import java.util.List;
import p305x4.a;
import p305x4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Deprecated
public final class E extends a {
    public static final Parcelable.Creator<E> CREATOR = new F();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LocationRequest f26900a;

    E(LocationRequest locationRequest, List list, boolean z10, boolean z11, boolean z12, boolean z13, String str, long j10) {
        WorkSource workSource;
        LocationRequest.a aVar = new LocationRequest.a(locationRequest);
        if (list != null) {
            if (list.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C2598c c2598c = (C2598c) it.next();
                    p.a(workSource, c2598c.f26671a, c2598c.f26672b);
                }
            }
            aVar.n(workSource);
        }
        if (z10) {
            aVar.c(1);
        }
        if (z11) {
            aVar.l(2);
        }
        if (z12) {
            aVar.m(true);
        }
        if (z13) {
            aVar.k(true);
        }
        if (j10 != Long.MAX_VALUE) {
            aVar.e(j10);
        }
        this.f26900a = aVar.a();
    }

    @Deprecated
    public static E h(String str, LocationRequest locationRequest) {
        return new E(locationRequest, null, false, false, false, false, null, Long.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof E) {
            return C2607l.a(this.f26900a, ((E) obj).f26900a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26900a.hashCode();
    }

    public final String toString() {
        return this.f26900a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = b.a(parcel);
        b.s(parcel, 1, this.f26900a, i10, false);
        b.b(parcel, iA);
    }
}
