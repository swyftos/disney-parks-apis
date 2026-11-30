package com.launchdarkly.sdk.android;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.HashMap;
import java.util.Map;
import okhttp3.MediaType;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class c1 {
    static final le0.b s = le0.b.INFO;
    static final MediaType t = MediaType.parse("application/json; charset=utf-8");
    private final Map<String, String> a;
    final oe0.a b;
    final pe0.a c;
    final pe0.d<pe0.e> d;
    final pe0.d<pe0.h> e;
    final pe0.i f;
    final pe0.l g;
    final pe0.d<pe0.j> h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final le0.a n;
    private final String o;
    private final int p;
    private final boolean q;
    private final pe0.k r;

    public static class a {
        private String a;
        private Map<String, String> b;
        private ne0.u c;
        private boolean o;
        private boolean p;
        private pe0.k q;
        private ne0.e d = null;
        private pe0.d<pe0.e> e = null;
        private pe0.d<pe0.h> f = null;
        private ne0.k g = null;
        private ne0.q h = null;
        private pe0.d<pe0.j> i = null;
        private int j = 5;
        private boolean k = false;
        private boolean l = false;
        private boolean m = false;
        private boolean n = false;
        private le0.a r = b();
        private String s = "LaunchDarklySdk";
        private le0.b t = null;

        /* JADX INFO: renamed from: com.launchdarkly.sdk.android.c1$a$a, reason: collision with other inner class name */
        public enum EnumC0072a {
            Enabled,
            Disabled
        }

        public a(EnumC0072a enumC0072a) {
            this.p = false;
            this.p = enumC0072a == EnumC0072a.Enabled;
        }

        private static le0.a b() {
            return h1.a();
        }

        public c1 a() {
            le0.a aVar = this.r;
            le0.b bVar = this.t;
            if (bVar == null) {
                bVar = c1.s;
            }
            le0.a aVarA = le0.f.a(aVar, bVar);
            HashMap map = this.b == null ? new HashMap() : new HashMap(this.b);
            map.put(ComposeSessionReplayConstants.Defaults.DEFAULT_FONT_NAME, this.a);
            ne0.u uVarF = this.c;
            if (uVarF == null) {
                uVarF = t.f();
            }
            oe0.a aVarA2 = uVarF.a();
            ne0.e eVar = this.d;
            pe0.a aVarI = eVar == null ? null : eVar.i();
            pe0.d dVarG = this.e;
            if (dVarG == null) {
                dVarG = t.g();
            }
            pe0.d dVar = dVarG;
            pe0.d dVarE = this.f;
            if (dVarE == null) {
                dVarE = t.e();
            }
            pe0.d dVar2 = dVarE;
            ne0.k kVarA = this.g;
            if (kVarA == null) {
                kVarA = t.a();
            }
            pe0.i iVarA = kVarA.a();
            ne0.q qVarC = this.h;
            if (qVarC == null) {
                qVarC = t.c();
            }
            pe0.l lVarA = qVarC.a();
            pe0.d dVarB = this.i;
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

    c1(Map<String, String> map, oe0.a aVar, pe0.a aVar2, pe0.d<pe0.e> dVar, pe0.d<pe0.h> dVar2, pe0.i iVar, pe0.l lVar, pe0.d<pe0.j> dVar3, boolean z, boolean z2, boolean z3, boolean z4, int i, boolean z5, boolean z6, pe0.k kVar, le0.a aVar3, String str) {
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

    le0.a b() {
        return this.n;
    }

    String c() {
        return this.o;
    }

    int d() {
        return this.p;
    }

    public String e() {
        return this.a.get(ComposeSessionReplayConstants.Defaults.DEFAULT_FONT_NAME);
    }

    public Map<String, String> f() {
        return this.a;
    }

    pe0.k g() {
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
