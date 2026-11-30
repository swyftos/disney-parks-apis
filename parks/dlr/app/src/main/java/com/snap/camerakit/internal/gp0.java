package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gp0 {
    public final tb0 a;
    public final Map b;
    public final ju c;
    public final String d;
    public final gr e;
    public final vi2 f;
    public final io2 g;
    public final hz0 h;
    public final fr0 i;
    public final List j;
    public final jx2 k;
    public final boolean l;
    public final int m;
    public final uz4 n;
    public final h52 o;
    public final d34 p;

    public gp0(tb0 tb0Var, Map map, ju juVar, String str, gr grVar, vi2 vi2Var, io2 io2Var, hz0 hz0Var, fr0 fr0Var, List list, jx2 jx2Var, boolean z, int i, uz4 uz4Var, h52 h52Var, d34 d34Var) {
        this.a = tb0Var;
        this.b = map;
        this.c = juVar;
        this.d = str;
        this.e = grVar;
        this.f = vi2Var;
        this.g = io2Var;
        this.h = hz0Var;
        this.i = fr0Var;
        this.j = list;
        this.k = jx2Var;
        this.l = z;
        this.m = i;
        this.n = uz4Var;
        this.o = h52Var;
        this.p = d34Var;
    }

    public static gp0 b(gp0 gp0Var, LinkedHashMap linkedHashMap, ju juVar, gr grVar, boolean z, int i, int i2) {
        tb0 tb0Var = gp0Var.a;
        Map map = (i2 & 2) != 0 ? gp0Var.b : linkedHashMap;
        ju juVar2 = (i2 & 4) != 0 ? gp0Var.c : juVar;
        String str = gp0Var.d;
        gr grVar2 = (i2 & 16) != 0 ? gp0Var.e : grVar;
        vi2 vi2Var = gp0Var.f;
        io2 io2Var = gp0Var.g;
        hz0 hz0Var = gp0Var.h;
        fr0 fr0Var = gp0Var.i;
        List list = gp0Var.j;
        jx2 jx2Var = gp0Var.k;
        boolean z2 = (i2 & 2048) != 0 ? gp0Var.l : z;
        int i3 = (i2 & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0 ? gp0Var.m : i;
        uz4 uz4Var = gp0Var.n;
        h52 h52Var = gp0Var.o;
        d34 d34Var = gp0Var.p;
        vc0.j(tb0Var, "id");
        vc0.j(map, "contentResources");
        vc0.j(juVar2, "resourceFormat");
        vc0.j(grVar2, "iconUri");
        vc0.j(vi2Var, "hint");
        vc0.j(io2Var, "context");
        vc0.j(hz0Var, "activationCamera");
        vc0.j(fr0Var, "source");
        vc0.j(list, "assetsManifestList");
        vc0.j(jx2Var, "communityInfo");
        vc0.j(uz4Var, "lensApiLevel");
        vc0.j(h52Var, "lensPublicApiUserDataAccess");
        vc0.j(d34Var, "extras");
        return new gp0(tb0Var, map, juVar2, str, grVar2, vi2Var, io2Var, hz0Var, fr0Var, list, jx2Var, z2, i3, uz4Var, h52Var, d34Var);
    }

    public final gr a() {
        gr grVar;
        g95 g95Var = (g95) this.b.get(this.c);
        return (g95Var == null || (grVar = g95Var.a) == null) ? ea4.a : grVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gp0)) {
            return false;
        }
        gp0 gp0Var = (gp0) obj;
        return vc0.f(this.a, gp0Var.a) && vc0.f(this.b, gp0Var.b) && vc0.f(this.c, gp0Var.c) && vc0.f(this.d, gp0Var.d) && vc0.f(this.e, gp0Var.e) && vc0.f(this.f, gp0Var.f) && vc0.f(this.g, gp0Var.g) && this.h == gp0Var.h && vc0.f(this.i, gp0Var.i) && vc0.f(this.j, gp0Var.j) && vc0.f(this.k, gp0Var.k) && this.l == gp0Var.l && this.m == gp0Var.m && this.n == gp0Var.n && this.o == gp0Var.o && vc0.f(this.p, gp0Var.p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31)) * 31;
        String str = this.d;
        int iHashCode2 = (this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        boolean z = this.l;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return this.p.hashCode() + ((this.o.hashCode() + ((this.n.hashCode() + xn2.a(this.m, (iHashCode2 + r0) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Lens(id=" + this.a + ",contentUri=" + a() + ",resourceType=" + this.c + ",name=" + this.d + ",context=" + this.g + ",source=" + this.i + ",)";
    }

    public gp0(tb0 tb0Var, gr grVar, gz4 gz4Var, String str, gr grVar2, vi2 vi2Var, io2 io2Var, hz0 hz0Var, fr0 fr0Var, ArrayList arrayList, uz4 uz4Var, d34 d34Var, int i) {
        tj tjVar = tj.b;
        vi2 vi2Var2 = (i & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0 ? x82.c : vi2Var;
        hz0 hz0Var2 = (i & 512) != 0 ? hz0.NONE : hz0Var;
        List list = (i & 2048) != 0 ? y7.a : arrayList;
        jx2 jx2Var = jx2.g;
        h52 h52Var = h52.UNRESTRICTED;
        vc0.j(vi2Var2, "hint");
        vc0.j(io2Var, "context");
        vc0.j(hz0Var2, "activationCamera");
        vc0.j(list, "assetsManifestList");
        vc0.j(jx2Var, "communityInfo");
        vc0.j(uz4Var, "lensApiLevel");
        vc0.j(h52Var, "lensPublicApiUserDataAccess");
        int i2 = xa.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(tjVar, new g95(grVar, gz4Var, null, null, 8));
        this(tb0Var, linkedHashMap, tjVar, str, grVar2, vi2Var2, io2Var, hz0Var2, fr0Var, list, jx2Var, false, -1, uz4Var, h52Var, d34Var);
    }
}
