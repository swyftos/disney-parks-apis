package t4;

import androidx.p000work.a0;
import androidx.p000work.n0;
import java.util.HashMap;
import java.util.Map;
import na.WorkGenerationalId;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class h0 {
    private static final String e = a0.i("WorkTimer");
    final n0 a;
    final Map<WorkGenerationalId, b> b = new HashMap();
    final Map<WorkGenerationalId, a> c = new HashMap();
    final Object d = new Object();

    public interface a {
        void a(WorkGenerationalId workGenerationalId);
    }

    public static class b implements Runnable {
        private final h0 a;
        private final WorkGenerationalId b;

        b(h0 h0Var, WorkGenerationalId workGenerationalId) {
            this.a = h0Var;
            this.b = workGenerationalId;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.d) {
                try {
                    if (this.a.b.remove(this.b) != null) {
                        a aVarRemove = this.a.c.remove(this.b);
                        if (aVarRemove != null) {
                            aVarRemove.a(this.b);
                        }
                    } else {
                        a0.e().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.b));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public h0(n0 n0Var) {
        this.a = n0Var;
    }

    public void a(WorkGenerationalId workGenerationalId, long j, a aVar) {
        synchronized (this.d) {
            a0.e().a(e, "Starting timer for " + workGenerationalId);
            b(workGenerationalId);
            b bVar = new b(this, workGenerationalId);
            this.b.put(workGenerationalId, bVar);
            this.c.put(workGenerationalId, aVar);
            this.a.b(j, bVar);
        }
    }

    public void b(WorkGenerationalId workGenerationalId) {
        synchronized (this.d) {
            try {
                if (this.b.remove(workGenerationalId) != null) {
                    a0.e().a(e, "Stopping timer for " + workGenerationalId);
                    this.c.remove(workGenerationalId);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
