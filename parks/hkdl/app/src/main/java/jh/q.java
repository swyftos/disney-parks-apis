package jh;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class q {
    private final Set<com.bumptech.glide.request.d> a = Collections.newSetFromMap(new WeakHashMap());
    private final Set<com.bumptech.glide.request.d> b = new HashSet();
    private boolean c;

    public boolean a(com.bumptech.glide.request.d dVar) {
        boolean z = true;
        if (dVar == null) {
            return true;
        }
        boolean zRemove = this.a.remove(dVar);
        if (!this.b.remove(dVar) && !zRemove) {
            z = false;
        }
        if (z) {
            dVar.clear();
        }
        return z;
    }

    public void b() {
        Iterator it = ph.l.j(this.a).iterator();
        while (it.hasNext()) {
            a((com.bumptech.glide.request.d) it.next());
        }
        this.b.clear();
    }

    public void c() {
        this.c = true;
        for (com.bumptech.glide.request.d dVar : ph.l.j(this.a)) {
            if (dVar.isRunning() || dVar.a()) {
                dVar.clear();
                this.b.add(dVar);
            }
        }
    }

    public void d() {
        this.c = true;
        for (com.bumptech.glide.request.d dVar : ph.l.j(this.a)) {
            if (dVar.isRunning()) {
                dVar.pause();
                this.b.add(dVar);
            }
        }
    }

    public void e() {
        for (com.bumptech.glide.request.d dVar : ph.l.j(this.a)) {
            if (!dVar.a() && !dVar.f()) {
                dVar.clear();
                if (this.c) {
                    this.b.add(dVar);
                } else {
                    dVar.i();
                }
            }
        }
    }

    public void f() {
        this.c = false;
        for (com.bumptech.glide.request.d dVar : ph.l.j(this.a)) {
            if (!dVar.a() && !dVar.isRunning()) {
                dVar.i();
            }
        }
        this.b.clear();
    }

    public void g(com.bumptech.glide.request.d dVar) {
        this.a.add(dVar);
        if (!this.c) {
            dVar.i();
            return;
        }
        dVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            LogInstrumentation.v("RequestTracker", "Paused, delaying request");
        }
        this.b.add(dVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.a.size() + ", isPaused=" + this.c + "}";
    }
}
