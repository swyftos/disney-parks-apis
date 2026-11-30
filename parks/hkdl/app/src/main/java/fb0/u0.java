package fb0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public abstract class u0 {
    protected final w0 a;
    private final IntentFilter b;
    private final Context c;
    protected final Set d = new HashSet();
    private t0 e = null;
    private volatile boolean f = false;

    protected u0(w0 w0Var, IntentFilter intentFilter, Context context) {
        this.a = w0Var;
        this.b = intentFilter;
        this.c = b0.a(context);
    }

    private final void f() {
        t0 t0Var;
        if ((this.f || !this.d.isEmpty()) && this.e == null) {
            t0 t0Var2 = new t0(this, null);
            this.e = t0Var2;
            if (Build.VERSION.SDK_INT >= 33) {
                this.c.registerReceiver(t0Var2, this.b, 2);
            } else {
                this.c.registerReceiver(t0Var2, this.b);
            }
        }
        if (this.f || !this.d.isEmpty() || (t0Var = this.e) == null) {
            return;
        }
        this.c.unregisterReceiver(t0Var);
        this.e = null;
    }

    protected abstract void a(Context context, Intent intent);

    public final synchronized void b(ab0.a aVar) {
        this.a.c("registerListener", new Object[0]);
        f0.a(aVar, "Registered Play Core listener should not be null.");
        this.d.add(aVar);
        f();
    }

    public final synchronized void c(boolean z) {
        this.f = true;
        f();
    }

    public final synchronized void d(ab0.a aVar) {
        this.a.c("unregisterListener", new Object[0]);
        f0.a(aVar, "Unregistered Play Core listener should not be null.");
        this.d.remove(aVar);
        f();
    }

    public final synchronized void e(Object obj) {
        Iterator it = new HashSet(this.d).iterator();
        while (it.hasNext()) {
            ((ab0.a) it.next()).onStateUpdate(obj);
        }
    }
}
