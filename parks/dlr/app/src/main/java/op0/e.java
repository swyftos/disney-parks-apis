package op0;

import java.security.Security;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pp0.g;
import pp0.l;
import pp0.m;
import pp0.n;
import pp0.p;
import pp0.q;
import pp0.r;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class e {
    private static final Logger e = LoggerFactory.getLogger((Class<?>) e.class);
    private static final e f = new e();
    private d<sp0.e> a;
    private d<p> b;
    private d<g> c;
    private d<aq0.a> d;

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
        Logger logger = e;
        logger.debug("Initializing jose4j (running with Java {} from {} at {} with {} security providers installed)...", property, property2, property3, string);
        long jCurrentTimeMillis = System.currentTimeMillis();
        d<sp0.e> dVar = new d<>("alg", sp0.e.class);
        this.a = dVar;
        dVar.d(new sp0.f());
        this.a.d(new sp0.c.a());
        this.a.d(new sp0.c.b());
        this.a.d(new sp0.c.C0084c());
        this.a.d(new sp0.b.a());
        this.a.d(new sp0.b.C0083b());
        this.a.d(new sp0.b.c());
        this.a.d(new sp0.g.d());
        this.a.d(new sp0.g.e());
        this.a.d(new sp0.g.f());
        this.a.d(new sp0.g.a());
        this.a.d(new sp0.g.b());
        this.a.d(new sp0.g.c());
        logger.debug("JWS signature algorithms: {}", this.a.b());
        d<p> dVar2 = new d<>("alg", p.class);
        this.b = dVar2;
        dVar2.d(new r.a());
        this.b.d(new r.c());
        this.b.d(new r.b());
        this.b.d(new l());
        this.b.d(new pp0.d.a());
        this.b.d(new pp0.d.b());
        this.b.d(new pp0.d.c());
        this.b.d(new m());
        this.b.d(new n.a());
        this.b.d(new n.b());
        this.b.d(new n.c());
        this.b.d(new q.a());
        this.b.d(new q.b());
        this.b.d(new q.c());
        this.b.d(new pp0.c.a());
        this.b.d(new pp0.c.b());
        this.b.d(new pp0.c.C0077c());
        logger.debug("JWE key management algorithms: {}", this.b.b());
        d<g> dVar3 = new d<>("enc", g.class);
        this.c = dVar3;
        dVar3.d(new pp0.a.C0075a());
        this.c.d(new pp0.a.b());
        this.c.d(new pp0.a.c());
        this.c.d(new pp0.b.a());
        this.c.d(new pp0.b.C0076b());
        this.c.d(new pp0.b.c());
        logger.debug("JWE content encryption algorithms: {}", this.c.b());
        d<aq0.a> dVar4 = new d<>("zip", aq0.a.class);
        this.d = dVar4;
        dVar4.d(new aq0.b());
        logger.debug("JWE compression algorithms: {}", this.d.b());
        logger.debug("Initialized jose4j in {}ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public d<aq0.a> a() {
        return this.d;
    }

    public d<g> c() {
        return this.c;
    }

    public d<p> d() {
        return this.b;
    }

    public d<sp0.e> e() {
        return this.a;
    }
}
