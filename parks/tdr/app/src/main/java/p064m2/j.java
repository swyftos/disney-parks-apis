package p064m2;

import androidx.work.impl.WorkDatabase;
import p019d2.l;
import p019d2.u;
import p024e2.d;
import p024e2.i;
import p059l2.q;

/* JADX INFO: compiled from: StopWorkRunnable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f18261d = l.f("StopWorkRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f18262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f18264c;

    public j(i iVar, String str, boolean z4) {
        this.f18262a = iVar;
        this.f18263b = str;
        this.f18264c = z4;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zO;
        WorkDatabase workDatabaseT = this.f18262a.t();
        d dVarR = this.f18262a.r();
        q qVarD = workDatabaseT.D();
        workDatabaseT.c();
        try {
            boolean zH = dVarR.h(this.f18263b);
            if (this.f18264c) {
                zO = this.f18262a.r().n(this.f18263b);
            } else {
                if (!zH && qVarD.d(this.f18263b) == u.a.RUNNING) {
                    qVarD.n(u.a.ENQUEUED, this.f18263b);
                }
                zO = this.f18262a.r().o(this.f18263b);
            }
            l.c().a(f18261d, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f18263b, Boolean.valueOf(zO)), new Throwable[0]);
            workDatabaseT.t();
        } finally {
            workDatabaseT.g();
        }
    }
}
