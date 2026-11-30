package xa0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public abstract class g0 {
    protected final h0 a;
    private final IntentFilter b;
    private final Context c;
    protected final Set d = new HashSet();
    private f0 e = null;
    private volatile boolean f = false;

    protected g0(h0 h0Var, IntentFilter intentFilter, Context context) {
        this.a = h0Var;
        this.b = intentFilter;
        this.c = h.a(context);
    }

    private final void a() {
        f0 f0Var;
        if ((this.f || !this.d.isEmpty()) && this.e == null) {
            f0 f0Var2 = new f0(this, null);
            this.e = f0Var2;
            if (Build.VERSION.SDK_INT >= 33) {
                this.c.registerReceiver(f0Var2, this.b, 2);
            } else {
                this.c.registerReceiver(f0Var2, this.b);
            }
        }
        if (this.f || !this.d.isEmpty() || (f0Var = this.e) == null) {
            return;
        }
        this.c.unregisterReceiver(f0Var);
        this.e = null;
    }

    protected abstract void b(Context context, Intent intent);

    public final synchronized void c(ab0.a aVar) {
        this.a.d("registerListener", new Object[0]);
        k.a(aVar, "Registered Play Core listener should not be null.");
        this.d.add(aVar);
        a();
    }

    public final synchronized void d(boolean z) {
        this.f = z;
        a();
    }

    public final synchronized void e(ab0.a aVar) {
        this.a.d("unregisterListener", new Object[0]);
        k.a(aVar, "Unregistered Play Core listener should not be null.");
        this.d.remove(aVar);
        a();
    }

    public final synchronized void f(Object obj) {
        Iterator it = new HashSet(this.d).iterator();
        while (it.hasNext()) {
            ((ab0.a) it.next()).onStateUpdate(obj);
        }
    }

    public final synchronized boolean g() {
        return this.e != null;
    }
}
