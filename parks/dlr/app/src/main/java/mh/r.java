package mh;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public class r {
    private final Set<com.bumptech.glide.request.e> a = Collections.newSetFromMap(new WeakHashMap());
    private final Set<com.bumptech.glide.request.e> b = new HashSet();
    private boolean c;

    public boolean a(com.bumptech.glide.request.e eVar) {
        boolean z = true;
        if (eVar == null) {
            return true;
        }
        boolean zRemove = this.a.remove(eVar);
        if (!this.b.remove(eVar) && !zRemove) {
            z = false;
        }
        if (z) {
            eVar.clear();
        }
        return z;
    }

    public void b() {
        Iterator it = sh.l.j(this.a).iterator();
        while (it.hasNext()) {
            a((com.bumptech.glide.request.e) it.next());
        }
        this.b.clear();
    }

    public void c() {
        this.c = true;
        for (com.bumptech.glide.request.e eVar : sh.l.j(this.a)) {
            if (eVar.isRunning() || eVar.a()) {
                eVar.clear();
                this.b.add(eVar);
            }
        }
    }

    public void d() {
        this.c = true;
        for (com.bumptech.glide.request.e eVar : sh.l.j(this.a)) {
            if (eVar.isRunning()) {
                eVar.pause();
                this.b.add(eVar);
            }
        }
    }

    public void e() {
        for (com.bumptech.glide.request.e eVar : sh.l.j(this.a)) {
            if (!eVar.a() && !eVar.f()) {
                eVar.clear();
                if (this.c) {
                    this.b.add(eVar);
                } else {
                    eVar.i();
                }
            }
        }
    }

    public void f() {
        this.c = false;
        for (com.bumptech.glide.request.e eVar : sh.l.j(this.a)) {
            if (!eVar.a() && !eVar.isRunning()) {
                eVar.i();
            }
        }
        this.b.clear();
    }

    public void g(com.bumptech.glide.request.e eVar) {
        this.a.add(eVar);
        if (!this.c) {
            eVar.i();
            return;
        }
        eVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            LogInstrumentation.v("RequestTracker", "Paused, delaying request");
        }
        this.b.add(eVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.a.size() + ", isPaused=" + this.c + "}";
    }
}
