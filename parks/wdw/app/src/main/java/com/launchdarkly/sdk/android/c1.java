package com.launchdarkly.sdk.android;

import java.util.HashMap;
import java.util.Map;
import okhttp3.MediaType;

/* JADX INFO: loaded from: classes3.dex */
public class c1 {
    static final tf0.b s = tf0.b.INFO;
    static final MediaType t = MediaType.parse("application/json; charset=utf-8");
    private final Map<String, String> a;
    final wf0.a b;
    final xf0.a c;
    final xf0.d<xf0.e> d;
    final xf0.d<xf0.h> e;
    final xf0.i f;
    final xf0.l g;
    final xf0.d<xf0.j> h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final tf0.a n;
    private final String o;
    private final int p;
    private final boolean q;
    private final xf0.k r;

    public static class a {
        private String a;
        private Map<String, String> b;
        private vf0.u c;
        private boolean o;
        private boolean p;
        private xf0.k q;
        private vf0.e d = null;
        private xf0.d<xf0.e> e = null;
        private xf0.d<xf0.h> f = null;
        private vf0.k g = null;
        private vf0.q h = null;
        private xf0.d<xf0.j> i = null;
        private int j = 5;
        private boolean k = false;
        private boolean l = false;
        private boolean m = false;
        private boolean n = false;
        private tf0.a r = b();
        private String s = "LaunchDarklySdk";
        private tf0.b t = null;

        /* JADX INFO: renamed from: com.launchdarkly.sdk.android.c1$a$a, reason: collision with other inner class name */
        public enum EnumC0161a {
            Enabled,
            Disabled
        }

        public a(EnumC0161a enumC0161a) {
            this.p = false;
            this.p = enumC0161a == EnumC0161a.Enabled;
        }

        private static tf0.a b() {
            return h1.a();
        }

        public c1 a() {
            tf0.a aVar = this.r;
            tf0.b bVar = this.t;
            if (bVar == null) {
                bVar = c1.s;
            }
            tf0.a aVarA = tf0.f.a(aVar, bVar);
            HashMap map = this.b == null ? new HashMap() : new HashMap(this.b);
            map.put("default", this.a);
            vf0.u uVarF = this.c;
            if (uVarF == null) {
                uVarF = t.f();
            }
            wf0.a aVarA2 = uVarF.a();
            vf0.e eVar = this.d;
            xf0.a aVarI = eVar == null ? null : eVar.i();
            xf0.d dVarG = this.e;
            if (dVarG == null) {
                dVarG = t.g();
            }
            xf0.d dVar = dVarG;
            xf0.d dVarE = this.f;
            if (dVarE == null) {
                dVarE = t.e();
            }
            xf0.d dVar2 = dVarE;
            vf0.k kVarA = this.g;
            if (kVarA == null) {
                kVarA = t.a();
            }
            xf0.i iVarA = kVarA.a();
            vf0.q qVarC = this.h;
            if (qVarC == null) {
                qVarC = t.c();
            }
            xf0.l lVarA = qVarC.a();
            xf0.d dVarB = this.i;
            if (dVarB == null) {
                dVarB = t.b();
            }
            return new c1(map, aVarA2, aVarI, dVar, dVar2, iVarA, lVarA, dVarB, this.k, this.l, this.n, this.m, this.j, this.o, this.p, this.q, aVarA, this.s);
        }

        public a c(String str) {
            Map<String, String> map = this.b;
            if (map != null && map.containsValue(str)) {
                throw new IllegalArgumentException("The primary environment key cannot be in the secondary mobile keys.");
            }
            this.a = str;
            return this;
        }
    }

    c1(Map<String, String> map, wf0.a aVar, xf0.a aVar2, xf0.d<xf0.e> dVar, xf0.d<xf0.h> dVar2, xf0.i iVar, xf0.l lVar, xf0.d<xf0.j> dVar3, boolean z, boolean z2, boolean z3, boolean z4, int i, boolean z5, boolean z6, xf0.k kVar, tf0.a aVar3, String str) {
        this.a = map;
        this.b = aVar;
        this.c = aVar2;
        this.d = dVar;
        this.e = dVar2;
        this.f = iVar;
        this.g = lVar;
        this.h = dVar3;
        this.q = z;
        this.j = z2;
        this.k = z3;
        this.i = z4;
        this.p = i;
        this.l = z5;
        this.m = z6;
        this.r = kVar;
        this.n = aVar3;
        this.o = str;
    }

    boolean a() {
        return this.i;
    }

    tf0.a b() {
        return this.n;
    }

    String c() {
        return this.o;
    }

    int d() {
        return this.p;
    }

    public String e() {
        return this.a.get("default");
    }

    public Map<String, String> f() {
        return this.a;
    }

    xf0.k g() {
        return this.r;
    }

    public boolean h() {
        return this.m;
    }

    public boolean i() {
        return this.j;
    }

    public boolean j() {
        return this.k;
    }

    public boolean k() {
        return this.l;
    }

    public boolean l() {
        return this.q;
    }
}
