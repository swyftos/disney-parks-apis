package p029f2;

import java.util.HashMap;
import java.util.Map;
import p019d2.l;
import p019d2.s;
import p059l2.p;

/* JADX INFO: compiled from: DelayedWorkTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f17308d = l.f("DelayedWorkTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f17309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f17310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Runnable> f17311c = new HashMap();

    /* JADX INFO: renamed from: f2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DelayedWorkTracker.java */
    class RunnableC0175a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f17312a;

        RunnableC0175a(p pVar) {
            this.f17312a = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.c().a(a.f17308d, String.format("Scheduling work %s", this.f17312a.f18075a), new Throwable[0]);
            a.this.f17309a.c(this.f17312a);
        }
    }

    public a(b bVar, s sVar) {
        this.f17309a = bVar;
        this.f17310b = sVar;
    }

    public void a(p pVar) {
        Runnable runnableRemove = this.f17311c.remove(pVar.f18075a);
        if (runnableRemove != null) {
            this.f17310b.a(runnableRemove);
        }
        RunnableC0175a runnableC0175a = new RunnableC0175a(pVar);
        this.f17311c.put(pVar.f18075a, runnableC0175a);
        this.f17310b.b(pVar.a() - System.currentTimeMillis(), runnableC0175a);
    }

    public void b(String str) {
        Runnable runnableRemove = this.f17311c.remove(str);
        if (runnableRemove != null) {
            this.f17310b.a(runnableRemove);
        }
    }
}
