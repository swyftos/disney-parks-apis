package jf0;

import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.android.c1;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class c {
    private final gf0.e a;
    private final ff0.c b;
    private final c1 c;
    private final f d;
    private final boolean e;
    private final String f;
    private final LDContext g;
    private final j h;
    private final boolean i;
    private final String j;
    private final Boolean k;
    private final if0.a l;
    private final boolean m;

    public c(String str, gf0.e eVar, ff0.c cVar, c1 c1Var, f fVar, String str2, boolean z, LDContext lDContext, j jVar, boolean z2, Boolean bool, if0.a aVar, boolean z3) {
        this.j = str;
        this.a = eVar;
        this.b = cVar;
        this.c = c1Var;
        this.d = fVar;
        this.f = str2;
        this.e = z;
        this.g = lDContext;
        this.h = jVar;
        this.i = z2;
        this.k = bool;
        this.l = aVar;
        this.m = z3;
    }

    public ff0.c a() {
        return this.b;
    }

    public c1 b() {
        return this.c;
    }

    public f c() {
        return this.d;
    }

    public String d() {
        return this.f;
    }

    public gf0.e e() {
        return this.a;
    }

    public LDContext f() {
        return this.g;
    }

    public j g() {
        return this.h;
    }

    public String h() {
        return this.j;
    }

    public if0.a i() {
        return this.l;
    }

    public boolean j() {
        return this.e;
    }

    public boolean k() {
        return this.i;
    }

    public boolean l() {
        return this.m;
    }

    protected c(c cVar) {
        this(cVar.j, cVar.a, cVar.b, cVar.c, cVar.d, cVar.f, cVar.e, cVar.g, cVar.h, cVar.i, cVar.k, cVar.l, cVar.m);
    }
}
