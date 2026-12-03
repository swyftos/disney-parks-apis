package androidx.work;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p019d2.h;
import p019d2.j;
import p019d2.s;
import p019d2.x;

/* JADX INFO: compiled from: Configuration.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f12920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f12921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final x f12922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final j f12923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final s f12924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f12925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f12926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f12927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f12928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f12929j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f12930k;

    /* JADX INFO: renamed from: androidx.work.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Configuration.java */
    class ThreadFactoryC0134a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f12931a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f12932b;

        ThreadFactoryC0134a(boolean z4) {
            this.f12932b = z4;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, (this.f12932b ? "WM.task-" : "androidx.work-") + this.f12931a.incrementAndGet());
        }
    }

    /* JADX INFO: compiled from: Configuration.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Executor f12934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        x f12935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        j f12936c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Executor f12937d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        s f12938e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f12939f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f12940g = 4;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f12941h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f12942i = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12943j = 20;

        public a a() {
            return new a(this);
        }
    }

    /* JADX INFO: compiled from: Configuration.java */
    public interface c {
        a a();
    }

    a(b bVar) {
        Executor executor = bVar.f12934a;
        if (executor == null) {
            this.f12920a = a(false);
        } else {
            this.f12920a = executor;
        }
        Executor executor2 = bVar.f12937d;
        if (executor2 == null) {
            this.f12930k = true;
            this.f12921b = a(true);
        } else {
            this.f12930k = false;
            this.f12921b = executor2;
        }
        x xVar = bVar.f12935b;
        if (xVar == null) {
            this.f12922c = x.c();
        } else {
            this.f12922c = xVar;
        }
        j jVar = bVar.f12936c;
        if (jVar == null) {
            this.f12923d = j.c();
        } else {
            this.f12923d = jVar;
        }
        s sVar = bVar.f12938e;
        if (sVar == null) {
            this.f12924e = new p024e2.a();
        } else {
            this.f12924e = sVar;
        }
        this.f12926g = bVar.f12940g;
        this.f12927h = bVar.f12941h;
        this.f12928i = bVar.f12942i;
        this.f12929j = bVar.f12943j;
        this.f12925f = bVar.f12939f;
    }

    private Executor a(boolean z4) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b(z4));
    }

    private ThreadFactory b(boolean z4) {
        return new ThreadFactoryC0134a(z4);
    }

    public String c() {
        return this.f12925f;
    }

    public h d() {
        return null;
    }

    public Executor e() {
        return this.f12920a;
    }

    public j f() {
        return this.f12923d;
    }

    public int g() {
        return this.f12928i;
    }

    public int h() {
        return this.f12929j;
    }

    public int i() {
        return this.f12927h;
    }

    public int j() {
        return this.f12926g;
    }

    public s k() {
        return this.f12924e;
    }

    public Executor l() {
        return this.f12921b;
    }

    public x m() {
        return this.f12922c;
    }
}
