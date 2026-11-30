package com.google.android.play.core.assetpacks;

import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class h2 {
    private static final xa0.h0 g = new xa0.h0("ExtractorSessionStoreView");
    private final n0 a;
    private final q1 b;
    private final Map c = new HashMap();
    private final ReentrantLock d = new ReentrantLock();
    private final xa0.r e;
    private final xa0.r f;

    h2(n0 n0Var, xa0.r rVar, q1 q1Var, xa0.r rVar2) {
        this.a = n0Var;
        this.e = rVar;
        this.b = q1Var;
        this.f = rVar2;
    }

    private final e2 q(int i) {
        Map map = this.c;
        Integer numValueOf = Integer.valueOf(i);
        e2 e2Var = (e2) map.get(numValueOf);
        if (e2Var != null) {
            return e2Var;
        }
        throw new m1(String.format("Could not find session %d while trying to get it", numValueOf), i);
    }

    private final Object r(g2 g2Var) {
        try {
            this.d.lock();
            return g2Var.a();
        } finally {
            this.d.unlock();
        }
    }

    private static String s(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            throw new m1("Session without pack received.");
        }
        return stringArrayList.get(0);
    }

    private static List t(List list) {
        return list == null ? Collections.EMPTY_LIST : list;
    }

    private final Map u(final List list) {
        return (Map) r(new g2() { // from class: com.google.android.play.core.assetpacks.t1
            @Override // com.google.android.play.core.assetpacks.g2
            public final Object a() {
                return this.a.i(list);
            }
        });
    }

    final /* synthetic */ Boolean a(Bundle bundle) {
        int i = bundle.getInt("session_id");
        if (i == 0) {
            return Boolean.TRUE;
        }
        Map map = this.c;
        Integer numValueOf = Integer.valueOf(i);
        if (!map.containsKey(numValueOf)) {
            return Boolean.TRUE;
        }
        e2 e2Var = (e2) this.c.get(numValueOf);
        if (e2Var.c.d == 6) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(!m0.c(e2Var.c.d, bundle.getInt(ya0.b.a("status", s(bundle)))));
    }

    final /* synthetic */ Boolean b(Bundle bundle) {
        int i = bundle.getInt("session_id");
        if (i == 0) {
            return Boolean.FALSE;
        }
        Map map = this.c;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            e2 e2VarQ = q(i);
            int i2 = bundle.getInt(ya0.b.a("status", e2VarQ.c.a));
            d2 d2Var = e2VarQ.c;
            int i3 = d2Var.d;
            if (m0.c(i3, i2)) {
                g.a("Found stale update for session %s with status %d.", numValueOf, Integer.valueOf(i3));
                d2 d2Var2 = e2VarQ.c;
                String str = d2Var2.a;
                int i4 = d2Var2.d;
                if (i4 == 4) {
                    ((j4) this.e.a()).c(i, str);
                } else if (i4 == 5) {
                    ((j4) this.e.a()).a(i);
                } else if (i4 == 6) {
                    ((j4) this.e.a()).g(Arrays.asList(str));
                }
            } else {
                d2Var.d = i2;
                if (m0.d(i2)) {
                    n(i);
                    this.b.c(e2VarQ.c.a);
                } else {
                    for (f2 f2Var : d2Var.f) {
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList(ya0.b.b("chunk_intents", e2VarQ.c.a, f2Var.a));
                        if (parcelableArrayList != null) {
                            for (int i5 = 0; i5 < parcelableArrayList.size(); i5++) {
                                if (parcelableArrayList.get(i5) != null && ((Intent) parcelableArrayList.get(i5)).getData() != null) {
                                    ((b2) f2Var.d.get(i5)).a = true;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            String strS = s(bundle);
            long j = bundle.getLong(ya0.b.a("pack_version", strS));
            String string = bundle.getString(ya0.b.a("pack_version_tag", strS), "");
            int i6 = bundle.getInt(ya0.b.a("status", strS));
            long j2 = bundle.getLong(ya0.b.a("total_bytes_to_download", strS));
            ArrayList<String> stringArrayList = bundle.getStringArrayList(ya0.b.a("slice_ids", strS));
            ArrayList arrayList = new ArrayList();
            Iterator it = t(stringArrayList).iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(ya0.b.b("chunk_intents", strS, str2));
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = t(parcelableArrayList2).iterator();
                while (it2.hasNext()) {
                    Iterator it3 = it;
                    arrayList2.add(new b2(((Intent) it2.next()) != null));
                    it = it3;
                }
                Iterator it4 = it;
                String string2 = bundle.getString(ya0.b.b("uncompressed_hash_sha256", strS, str2));
                long j3 = bundle.getLong(ya0.b.b("uncompressed_size", strS, str2));
                int i7 = bundle.getInt(ya0.b.b("patch_format", strS, str2), 0);
                arrayList.add(i7 != 0 ? new f2(str2, string2, j3, arrayList2, 0, i7) : new f2(str2, string2, j3, arrayList2, bundle.getInt(ya0.b.b("compression_format", strS, str2), 0), 0));
                it = it4;
            }
            this.c.put(Integer.valueOf(i), new e2(i, bundle.getInt("app_version_code"), new d2(strS, j, i6, j2, arrayList, string)));
        }
        return Boolean.TRUE;
    }

    final /* synthetic */ Object c(String str, int i, long j) {
        e2 e2Var = (e2) u(Arrays.asList(str)).get(str);
        if (e2Var == null || m0.d(e2Var.c.d)) {
            g.b(String.format("Could not find pack %s while trying to complete it", str), new Object[0]);
        }
        this.a.e(str, i, j);
        e2Var.c.d = 4;
        return null;
    }

    final /* synthetic */ Object d(int i, int i2) {
        q(i).c.d = 5;
        return null;
    }

    final /* synthetic */ Object e(int i) {
        e2 e2VarQ = q(i);
        d2 d2Var = e2VarQ.c;
        if (!m0.d(d2Var.d)) {
            throw new m1(String.format("Could not safely delete session %d because it is not in a terminal state.", Integer.valueOf(i)), i);
        }
        this.a.e(d2Var.a, e2VarQ.b, d2Var.b);
        d2 d2Var2 = e2VarQ.c;
        int i2 = d2Var2.d;
        if (i2 != 5 && i2 != 6) {
            return null;
        }
        this.a.f(d2Var2.a, e2VarQ.b, d2Var2.b);
        return null;
    }

    final Map f(final List list) {
        return (Map) r(new g2() { // from class: com.google.android.play.core.assetpacks.x1
            @Override // com.google.android.play.core.assetpacks.g2
            public final Object a() {
                return this.a.h(list);
            }
        });
    }

    final Map g() {
        return this.c;
    }

    final /* synthetic */ Map h(List list) {
        Map mapU = u(list);
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            final e2 e2Var = (e2) mapU.get(str);
            if (e2Var == null) {
                map.put(str, 8);
            } else {
                d2 d2Var = e2Var.c;
                if (m0.a(d2Var.d)) {
                    try {
                        d2Var.d = 6;
                        ((Executor) this.f.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.a2
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.n(e2Var.a);
                            }
                        });
                        this.b.c(str);
                    } catch (m1 unused) {
                        g.d("Session %d with pack %s does not exist, no need to cancel.", Integer.valueOf(e2Var.a), str);
                    }
                }
                map.put(str, Integer.valueOf(e2Var.c.d));
            }
        }
        return map;
    }

    final /* synthetic */ Map i(List list) {
        HashMap map = new HashMap();
        for (e2 e2Var : this.c.values()) {
            String str = e2Var.c.a;
            if (list.contains(str)) {
                e2 e2Var2 = (e2) map.get(str);
                if ((e2Var2 == null ? -1 : e2Var2.a) < e2Var.a) {
                    map.put(str, e2Var);
                }
            }
        }
        return map;
    }

    final void j() {
        this.d.lock();
    }

    final void k(final String str, final int i, final long j) {
        r(new g2() { // from class: com.google.android.play.core.assetpacks.w1
            @Override // com.google.android.play.core.assetpacks.g2
            public final Object a() {
                this.a.c(str, i, j);
                return null;
            }
        });
    }

    final void l() {
        this.d.unlock();
    }

    final void m(final int i, int i2) {
        final int i3 = 5;
        r(new g2(i, i3) { // from class: com.google.android.play.core.assetpacks.z1
            public final /* synthetic */ int b;

            @Override // com.google.android.play.core.assetpacks.g2
            public final Object a() {
                this.a.d(this.b, 5);
                return null;
            }
        });
    }

    final void n(final int i) {
        r(new g2() { // from class: com.google.android.play.core.assetpacks.u1
            @Override // com.google.android.play.core.assetpacks.g2
            public final Object a() {
                this.a.e(i);
                return null;
            }
        });
    }

    final boolean o(final Bundle bundle) {
        return ((Boolean) r(new g2() { // from class: com.google.android.play.core.assetpacks.v1
            @Override // com.google.android.play.core.assetpacks.g2
            public final Object a() {
                return this.a.a(bundle);
            }
        })).booleanValue();
    }

    final boolean p(final Bundle bundle) {
        return ((Boolean) r(new g2() { // from class: com.google.android.play.core.assetpacks.y1
            @Override // com.google.android.play.core.assetpacks.g2
            public final Object a() {
                return this.a.b(bundle);
            }
        })).booleanValue();
    }
}
