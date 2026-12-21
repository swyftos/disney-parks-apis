package androidx.work;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p030c2.h;
import p030c2.j;
import p030c2.s;
import p030c2.x;

/* JADX INFO: compiled from: Configuration.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f22272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f22273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final x f22274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final j f22275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final s f22276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f22277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f22278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f22279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f22280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f22281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f22282k;

    /* JADX INFO: renamed from: androidx.work.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Configuration.java */
    class ThreadFactoryC0250a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f22283a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f22284b;

        ThreadFactoryC0250a(boolean z10) {
            this.f22284b = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, (this.f22284b ? "WM.task-" : "androidx.work-") + this.f22283a.incrementAndGet());
        }
    }

    /* JADX INFO: compiled from: Configuration.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Executor f22286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        x f22287b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        j f22288c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Executor f22289d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        s f22290e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f22291f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f22292g = 4;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f22293h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f22294i = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f22295j = 20;

        public a a() {
            return new a(this);
        }
    }

    /* JADX INFO: compiled from: Configuration.java */
    public interface c {
        a a();
    }

    a(b bVar) {
        Executor executor = bVar.f22286a;
        if (executor == null) {
            this.f22272a = a(false);
        } else {
            this.f22272a = executor;
        }
        Executor executor2 = bVar.f22289d;
        if (executor2 == null) {
            this.f22282k = true;
            this.f22273b = a(true);
        } else {
            this.f22282k = false;
            this.f22273b = executor2;
        }
        x xVar = bVar.f22287b;
        if (xVar == null) {
            this.f22274c = x.c();
        } else {
            this.f22274c = xVar;
        }
        j jVar = bVar.f22288c;
        if (jVar == null) {
            this.f22275d = j.c();
        } else {
            this.f22275d = jVar;
        }
        s sVar = bVar.f22290e;
        if (sVar == null) {
            this.f22276e = new p043d2.a();
        } else {
            this.f22276e = sVar;
        }
        this.f22278g = bVar.f22292g;
        this.f22279h = bVar.f22293h;
        this.f22280i = bVar.f22294i;
        this.f22281j = bVar.f22295j;
        this.f22277f = bVar.f22291f;
    }

    private Executor a(boolean z10) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b(z10));
    }

    private ThreadFactory b(boolean z10) {
        return new ThreadFactoryC0250a(z10);
    }

    public String c() {
        return this.f22277f;
    }

    public h d() {
        return null;
    }

    public Executor e() {
        return this.f22272a;
    }

    public j f() {
        return this.f22275d;
    }

    public int g() {
        return this.f22280i;
    }

    public int h() {
        return this.f22281j;
    }

    public int i() {
        return this.f22279h;
    }

    public int j() {
        return this.f22278g;
    }

    public s k() {
        return this.f22276e;
    }

    public Executor l() {
        return this.f22273b;
    }

    public x m() {
        return this.f22274c;
    }
}
