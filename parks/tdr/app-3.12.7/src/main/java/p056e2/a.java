package p056e2;

import java.util.HashMap;
import java.util.Map;
import p030c2.l;
import p030c2.s;
import p134k2.p;

/* JADX INFO: compiled from: DelayedWorkTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f32986d = l.f("DelayedWorkTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f32987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f32988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Runnable> f32989c = new HashMap();

    /* JADX INFO: renamed from: e2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DelayedWorkTracker.java */
    class RunnableC0325a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f32990a;

        RunnableC0325a(p pVar) {
            this.f32990a = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.c().a(a.f32986d, String.format("Scheduling work %s", this.f32990a.f47037a), new Throwable[0]);
            a.this.f32987a.a(this.f32990a);
        }
    }

    public a(b bVar, s sVar) {
        this.f32987a = bVar;
        this.f32988b = sVar;
    }

    public void a(p pVar) {
        Runnable runnableRemove = this.f32989c.remove(pVar.f47037a);
        if (runnableRemove != null) {
            this.f32988b.a(runnableRemove);
        }
        RunnableC0325a runnableC0325a = new RunnableC0325a(pVar);
        this.f32989c.put(pVar.f47037a, runnableC0325a);
        this.f32988b.b(pVar.a() - System.currentTimeMillis(), runnableC0325a);
    }

    public void b(String str) {
        Runnable runnableRemove = this.f32989c.remove(str);
        if (runnableRemove != null) {
            this.f32988b.a(runnableRemove);
        }
    }
}
