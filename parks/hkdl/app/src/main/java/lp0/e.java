package lp0;

import io.jsonwebtoken.Header;
import io.jsonwebtoken.JwsHeader;
import java.security.Security;
import java.util.Arrays;
import mp0.g;
import mp0.l;
import mp0.m;
import mp0.n;
import mp0.p;
import mp0.q;
import mp0.r;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class e {
    private static final dq0.c e = dq0.e.l(e.class);
    private static final e f = new e();
    private d<pp0.e> a;
    private d<p> b;
    private d<g> c;
    private d<xp0.a> d;

    private e() {
        f();
    }

    public static e b() {
        return f;
    }

    private void f() {
        String property = System.getProperty("java.version");
        String property2 = System.getProperty("java.vendor");
        String property3 = System.getProperty("java.home");
        String string = Arrays.toString(Security.getProviders());
        dq0.c cVar = e;
        cVar.u("Initializing jose4j (running with Java {} from {} at {} with {} security providers installed)...", property, property2, property3, string);
        long jCurrentTimeMillis = System.currentTimeMillis();
        d<pp0.e> dVar = new d<>(JwsHeader.ALGORITHM, pp0.e.class);
        this.a = dVar;
        dVar.d(new pp0.f());
        this.a.d(new pp0.c.a());
        this.a.d(new pp0.c.b());
        this.a.d(new pp0.c.C0094c());
        this.a.d(new pp0.b.a());
        this.a.d(new pp0.b.C0093b());
        this.a.d(new pp0.b.c());
        this.a.d(new pp0.g.d());
        this.a.d(new pp0.g.e());
        this.a.d(new pp0.g.f());
        this.a.d(new pp0.g.a());
        this.a.d(new pp0.g.b());
        this.a.d(new pp0.g.c());
        cVar.m("JWS signature algorithms: {}", this.a.b());
        d<p> dVar2 = new d<>(JwsHeader.ALGORITHM, p.class);
        this.b = dVar2;
        dVar2.d(new r.a());
        this.b.d(new r.c());
        this.b.d(new r.b());
        this.b.d(new l());
        this.b.d(new mp0.d.a());
        this.b.d(new mp0.d.b());
        this.b.d(new mp0.d.c());
        this.b.d(new m());
        this.b.d(new n.a());
        this.b.d(new n.b());
        this.b.d(new n.c());
        this.b.d(new q.a());
        this.b.d(new q.b());
        this.b.d(new q.c());
        this.b.d(new mp0.c.a());
        this.b.d(new mp0.c.b());
        this.b.d(new mp0.c.C0072c());
        cVar.m("JWE key management algorithms: {}", this.b.b());
        d<g> dVar3 = new d<>("enc", g.class);
        this.c = dVar3;
        dVar3.d(new mp0.a.C0070a());
        this.c.d(new mp0.a.b());
        this.c.d(new mp0.a.c());
        this.c.d(new mp0.b.a());
        this.c.d(new mp0.b.C0071b());
        this.c.d(new mp0.b.c());
        cVar.m("JWE content encryption algorithms: {}", this.c.b());
        d<xp0.a> dVar4 = new d<>(Header.COMPRESSION_ALGORITHM, xp0.a.class);
        this.d = dVar4;
        dVar4.d(new xp0.b());
        cVar.m("JWE compression algorithms: {}", this.d.b());
        cVar.m("Initialized jose4j in {}ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public d<xp0.a> a() {
        return this.d;
    }

    public d<g> c() {
        return this.c;
    }

    public d<p> d() {
        return this.b;
    }

    public d<pp0.e> e() {
        return this.a;
    }
}
