package p148l2;

import androidx.work.impl.WorkDatabase;
import p030c2.l;
import p030c2.u;
import p043d2.d;
import p043d2.i;
import p134k2.q;

/* JADX INFO: compiled from: StopWorkRunnable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f47383d = l.f("StopWorkRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f47384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f47385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f47386c;

    public j(i iVar, String str, boolean z10) {
        this.f47384a = iVar;
        this.f47385b = str;
        this.f47386c = z10;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zO;
        WorkDatabase workDatabaseT = this.f47384a.t();
        d dVarR = this.f47384a.r();
        q qVarD = workDatabaseT.D();
        workDatabaseT.c();
        try {
            boolean zH = dVarR.h(this.f47385b);
            if (this.f47386c) {
                zO = this.f47384a.r().n(this.f47385b);
            } else {
                if (!zH && qVarD.e(this.f47385b) == u.a.RUNNING) {
                    qVarD.c(u.a.ENQUEUED, this.f47385b);
                }
                zO = this.f47384a.r().o(this.f47385b);
            }
            l.c().a(f47383d, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f47385b, Boolean.valueOf(zO)), new Throwable[0]);
            workDatabaseT.t();
        } finally {
            workDatabaseT.g();
        }
    }
}
