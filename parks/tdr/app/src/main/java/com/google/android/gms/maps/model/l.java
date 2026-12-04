package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0818l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class l extends p074y4.a {
    public static final Parcelable.Creator<l> CREATOR = new D();
    public final k[] a;
    public final LatLng b;
    public final String c;

    public l(k[] kVarArr, LatLng latLng, String str) {
        this.a = kVarArr;
        this.b = latLng;
        this.c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.c.equals(lVar.c) && this.b.equals(lVar.b);
    }

    public int hashCode() {
        return C0818l.b(this.b, this.c);
    }

    public String toString() {
        return C0818l.c(this).a("panoId", this.c).a("position", this.b.toString()).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.x(parcel, 2, this.a, i, false);
        p074y4.b.s(parcel, 3, this.b, i, false);
        p074y4.b.u(parcel, 4, this.c, false);
        p074y4.b.b(parcel, iA);
    }
}
