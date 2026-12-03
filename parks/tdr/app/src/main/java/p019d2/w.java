package p019d2;

import androidx.work.ListenableWorker;
import androidx.work.b;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import p059l2.p;

/* JADX INFO: compiled from: WorkRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f16937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f16938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<String> f16939c;

    /* JADX INFO: compiled from: WorkRequest.java */
    public static abstract class a<B extends a<?, ?>, W extends w> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        p f16942c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Class<? extends ListenableWorker> f16944e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f16940a = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Set<String> f16943d = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        UUID f16941b = UUID.randomUUID();

        a(Class<? extends ListenableWorker> cls) {
            this.f16944e = cls;
            this.f16942c = new p(this.f16941b.toString(), cls.getName());
            a(cls.getName());
        }

        public final B a(String str) {
            this.f16943d.add(str);
            return (B) d();
        }

        public final W b() {
            W w4 = (W) c();
            b bVar = this.f16942c.f18084j;
            boolean z4 = bVar.e() || bVar.f() || bVar.g() || bVar.h();
            p pVar = this.f16942c;
            if (pVar.f18091q) {
                if (z4) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (pVar.f18081g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            this.f16941b = UUID.randomUUID();
            p pVar2 = new p(this.f16942c);
            this.f16942c = pVar2;
            pVar2.f18075a = this.f16941b.toString();
            return w4;
        }

        abstract W c();

        abstract B d();

        public final B e(b bVar) {
            this.f16942c.f18084j = bVar;
            return (B) d();
        }

        public B f(long j5, TimeUnit timeUnit) {
            this.f16942c.f18081g = timeUnit.toMillis(j5);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f16942c.f18081g) {
                return (B) d();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        public final B g(b bVar) {
            this.f16942c.f18079e = bVar;
            return (B) d();
        }
    }

    protected w(UUID uuid, p pVar, Set<String> set) {
        this.f16937a = uuid;
        this.f16938b = pVar;
        this.f16939c = set;
    }

    public UUID a() {
        return this.f16937a;
    }

    public String b() {
        return this.f16937a.toString();
    }

    public Set<String> c() {
        return this.f16939c;
    }

    public p d() {
        return this.f16938b;
    }
}
