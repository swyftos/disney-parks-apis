package com.launchdarkly.sdk.android;

import java.util.HashMap;
import java.util.Map;
import okhttp3.MediaType;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class c1 {
    static final ff0.b s = ff0.b.INFO;
    static final MediaType t = MediaType.parse("application/json; charset=utf-8");
    private final Map<String, String> a;
    final if0.a b;
    final jf0.a c;
    final jf0.d<jf0.e> d;
    final jf0.d<jf0.h> e;
    final jf0.i f;
    final jf0.l g;
    final jf0.d<jf0.j> h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final ff0.a n;
    private final String o;
    private final int p;
    private final boolean q;
    private final jf0.k r;

    public static class a {
        private String a;
        private Map<String, String> b;
        private hf0.u c;
        private boolean o;
        private boolean p;
        private jf0.k q;
        private hf0.e d = null;
        private jf0.d<jf0.e> e = null;
        private jf0.d<jf0.h> f = null;
        private hf0.k g = null;
        private hf0.q h = null;
        private jf0.d<jf0.j> i = null;
        private int j = 5;
        private boolean k = false;
        private boolean l = false;
        private boolean m = false;
        private boolean n = false;
        private ff0.a r = b();
        private String s = "LaunchDarklySdk";
        private ff0.b t = null;

        /* JADX INFO: renamed from: com.launchdarkly.sdk.android.c1$a$a, reason: collision with other inner class name */
        public enum EnumC0055a {
            Enabled,
            Disabled
        }

        public a(EnumC0055a enumC0055a) {
            this.p = false;
            this.p = enumC0055a == EnumC0055a.Enabled;
        }

        private static ff0.a b() {
            return h1.a();
        }

        public c1 a() {
            ff0.a aVar = this.r;
            ff0.b bVar = this.t;
            if (bVar == null) {
                bVar = c1.s;
            }
            ff0.a aVarA = ff0.f.a(aVar, bVar);
            HashMap map = this.b == null ? new HashMap() : new HashMap(this.b);
            map.put("default", this.a);
            hf0.u uVarF = this.c;
            if (uVarF == null) {
                uVarF = t.f();
            }
            if0.a aVarA2 = uVarF.a();
            hf0.e eVar = this.d;
            jf0.a aVarI = eVar == null ? null : eVar.i();
            jf0.d dVarG = this.e;
            if (dVarG == null) {
                dVarG = t.g();
            }
            jf0.d dVar = dVarG;
            jf0.d dVarE = this.f;
            if (dVarE == null) {
                dVarE = t.e();
            }
            jf0.d dVar2 = dVarE;
            hf0.k kVarA = this.g;
            if (kVarA == null) {
                kVarA = t.a();
            }
            jf0.i iVarA = kVarA.a();
            hf0.q qVarC = this.h;
            if (qVarC == null) {
                qVarC = t.c();
            }
            jf0.l lVarA = qVarC.a();
            jf0.d dVarB = this.i;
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

    c1(Map<String, String> map, if0.a aVar, jf0.a aVar2, jf0.d<jf0.e> dVar, jf0.d<jf0.h> dVar2, jf0.i iVar, jf0.l lVar, jf0.d<jf0.j> dVar3, boolean z, boolean z2, boolean z3, boolean z4, int i, boolean z5, boolean z6, jf0.k kVar, ff0.a aVar3, String str) {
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

    ff0.a b() {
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

    jf0.k g() {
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
