package jh;

import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class k implements j, d0 {
    private final Set<l> a = new HashSet();
    private final u b;

    k(u uVar) {
        this.b = uVar;
        uVar.a(this);
    }

    @Override // jh.j
    public void a(l lVar) {
        this.a.add(lVar);
        if (this.b.b() == u.b.DESTROYED) {
            lVar.onDestroy();
        } else if (this.b.b().isAtLeast(u.b.STARTED)) {
            lVar.onStart();
        } else {
            lVar.onStop();
        }
    }

    @Override // jh.j
    public void b(l lVar) {
        this.a.remove(lVar);
    }

    @t0(u.a.ON_DESTROY)
    public void onDestroy(e0 e0Var) {
        Iterator it = ph.l.j(this.a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).onDestroy();
        }
        e0Var.getLifecycle().d(this);
    }

    @t0(u.a.ON_START)
    public void onStart(e0 e0Var) {
        Iterator it = ph.l.j(this.a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).onStart();
        }
    }

    @t0(u.a.ON_STOP)
    public void onStop(e0 e0Var) {
        Iterator it = ph.l.j(this.a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).onStop();
        }
    }
}
