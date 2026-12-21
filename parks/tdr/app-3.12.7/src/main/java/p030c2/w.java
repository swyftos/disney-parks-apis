package p030c2;

import androidx.work.ListenableWorker;
import androidx.work.b;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import p134k2.p;

/* JADX INFO: compiled from: WorkRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f23149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f23150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<String> f23151c;

    /* JADX INFO: compiled from: WorkRequest.java */
    public static abstract class a<B extends a<?, ?>, W extends w> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        p f23154c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Class<? extends ListenableWorker> f23156e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f23152a = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Set<String> f23155d = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        UUID f23153b = UUID.randomUUID();

        a(Class<? extends ListenableWorker> cls) {
            this.f23156e = cls;
            this.f23154c = new p(this.f23153b.toString(), cls.getName());
            a(cls.getName());
        }

        public final B a(String str) {
            this.f23155d.add(str);
            return (B) d();
        }

        public final W b() {
            W w10 = (W) c();
            b bVar = this.f23154c.f47046j;
            boolean z10 = bVar.e() || bVar.f() || bVar.g() || bVar.h();
            p pVar = this.f23154c;
            if (pVar.f47053q) {
                if (z10) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (pVar.f47043g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            this.f23153b = UUID.randomUUID();
            p pVar2 = new p(this.f23154c);
            this.f23154c = pVar2;
            pVar2.f47037a = this.f23153b.toString();
            return w10;
        }

        abstract W c();

        abstract B d();

        public final B e(b bVar) {
            this.f23154c.f47046j = bVar;
            return (B) d();
        }

        public B f(long j10, TimeUnit timeUnit) {
            this.f23154c.f47043g = timeUnit.toMillis(j10);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f23154c.f47043g) {
                return (B) d();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        public final B g(b bVar) {
            this.f23154c.f47041e = bVar;
            return (B) d();
        }
    }

    protected w(UUID uuid, p pVar, Set<String> set) {
        this.f23149a = uuid;
        this.f23150b = pVar;
        this.f23151c = set;
    }

    public UUID a() {
        return this.f23149a;
    }

    public String b() {
        return this.f23149a.toString();
    }

    public Set<String> c() {
        return this.f23151c;
    }

    public p d() {
        return this.f23150b;
    }
}
