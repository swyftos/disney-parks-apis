package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.common.internal.C2608m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a extends p305x4.a {
    public static final Parcelable.Creator<a> CREATOR = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Comparator f26782e = new Comparator() { // from class: com.google.android.gms.common.moduleinstall.internal.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            com.google.android.gms.common.d dVar = (com.google.android.gms.common.d) obj;
            com.google.android.gms.common.d dVar2 = (com.google.android.gms.common.d) obj2;
            Parcelable.Creator<a> creator = a.CREATOR;
            return !dVar.h().equals(dVar2.h()) ? dVar.h().compareTo(dVar2.h()) : (dVar.X() > dVar2.X() ? 1 : (dVar.X() == dVar2.X() ? 0 : -1));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f26783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f26784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f26785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f26786d;

    public a(List list, boolean z10, String str, String str2) {
        C2608m.l(list);
        this.f26783a = list;
        this.f26784b = z10;
        this.f26785c = str;
        this.f26786d = str2;
    }

    static a Y(List list, boolean z10) {
        TreeSet treeSet = new TreeSet(f26782e);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((p292w4.b) it.next()).a());
        }
        return new a(new ArrayList(treeSet), z10, null, null);
    }

    public static a h(p318y4.f fVar) {
        return Y(fVar.a(), true);
    }

    public List<com.google.android.gms.common.d> X() {
        return this.f26783a;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f26784b == aVar.f26784b && C2607l.a(this.f26783a, aVar.f26783a) && C2607l.a(this.f26785c, aVar.f26785c) && C2607l.a(this.f26786d, aVar.f26786d);
    }

    public final int hashCode() {
        return C2607l.b(Boolean.valueOf(this.f26784b), this.f26783a, this.f26785c, this.f26786d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.y(parcel, 1, X(), false);
        p305x4.b.c(parcel, 2, this.f26784b);
        p305x4.b.u(parcel, 3, this.f26785c, false);
        p305x4.b.u(parcel, 4, this.f26786d, false);
        p305x4.b.b(parcel, iA);
    }
}
