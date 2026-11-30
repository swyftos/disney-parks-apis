package jh;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class s implements l {
    private final Set<mh.i<?>> a = Collections.newSetFromMap(new WeakHashMap());

    public void a() {
        this.a.clear();
    }

    public List<mh.i<?>> b() {
        return ph.l.j(this.a);
    }

    public void c(mh.i<?> iVar) {
        this.a.add(iVar);
    }

    public void d(mh.i<?> iVar) {
        this.a.remove(iVar);
    }

    @Override // jh.l
    public void onDestroy() {
        Iterator it = ph.l.j(this.a).iterator();
        while (it.hasNext()) {
            ((mh.i) it.next()).onDestroy();
        }
    }

    @Override // jh.l
    public void onStart() {
        Iterator it = ph.l.j(this.a).iterator();
        while (it.hasNext()) {
            ((mh.i) it.next()).onStart();
        }
    }

    @Override // jh.l
    public void onStop() {
        Iterator it = ph.l.j(this.a).iterator();
        while (it.hasNext()) {
            ((mh.i) it.next()).onStop();
        }
    }
}
