package ha;

import androidx.p000work.a0;
import androidx.p000work.n0;
import java.util.HashMap;
import java.util.Map;
import ln0.v;
import na.u;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    static final String e = a0.i("DelayedWorkTracker");
    final v a;
    private final n0 b;
    private final androidx.p000work.b c;
    private final Map<String, Runnable> d = new HashMap();

    /* JADX INFO: renamed from: ha.a$a, reason: collision with other inner class name */
    class RunnableC0184a implements Runnable {
        final /* synthetic */ u a;

        RunnableC0184a(u uVar) {
            this.a = uVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.e().a(a.e, "Scheduling work " + this.a.id);
            a.this.a.b(this.a);
        }
    }

    public a(v vVar, n0 n0Var, androidx.p000work.b bVar) {
        this.a = vVar;
        this.b = n0Var;
        this.c = bVar;
    }

    public void a(u uVar, long j) {
        Runnable runnableRemove = this.d.remove(uVar.id);
        if (runnableRemove != null) {
            this.b.a(runnableRemove);
        }
        RunnableC0184a runnableC0184a = new RunnableC0184a(uVar);
        this.d.put(uVar.id, runnableC0184a);
        this.b.b(j - this.c.currentTimeMillis(), runnableC0184a);
    }

    public void b(String str) {
        Runnable runnableRemove = this.d.remove(str);
        if (runnableRemove != null) {
            this.b.a(runnableRemove);
        }
    }
}
