package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0818l;
import com.google.android.gms.common.internal.C0819m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a extends p074y4.a {
    public static final Parcelable.Creator<a> CREATOR = new d();
    private static final Comparator e = new Comparator() { // from class: com.google.android.gms.common.moduleinstall.internal.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            com.google.android.gms.common.d dVar = (com.google.android.gms.common.d) obj;
            com.google.android.gms.common.d dVar2 = (com.google.android.gms.common.d) obj2;
            Parcelable.Creator<a> creator = a.CREATOR;
            return !dVar.h().equals(dVar2.h()) ? dVar.h().compareTo(dVar2.h()) : (dVar.X() > dVar2.X() ? 1 : (dVar.X() == dVar2.X() ? 0 : -1));
        }
    };
    private final List a;
    private final boolean b;
    private final String c;
    private final String d;

    public a(List list, boolean z, String str, String str2) {
        C0819m.l(list);
        this.a = list;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    static a Y(List list, boolean z) {
        TreeSet treeSet = new TreeSet(e);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((p070x4.b) it.next()).a());
        }
        return new a(new ArrayList(treeSet), z, null, null);
    }

    public static a h(p078z4.f fVar) {
        return Y(fVar.a(), true);
    }

    public List<com.google.android.gms.common.d> X() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.b == aVar.b && C0818l.a(this.a, aVar.a) && C0818l.a(this.c, aVar.c) && C0818l.a(this.d, aVar.d);
    }

    public final int hashCode() {
        return C0818l.b(Boolean.valueOf(this.b), this.a, this.c, this.d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.y(parcel, 1, X(), false);
        p074y4.b.c(parcel, 2, this.b);
        p074y4.b.u(parcel, 3, this.c, false);
        p074y4.b.u(parcel, 4, this.d, false);
        p074y4.b.b(parcel, iA);
    }
}
