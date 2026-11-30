package mh;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class u implements m {
    private final Set<ph.j<?>> a = Collections.newSetFromMap(new WeakHashMap());

    public void a() {
        this.a.clear();
    }

    public List<ph.j<?>> b() {
        return sh.l.j(this.a);
    }

    public void c(ph.j<?> jVar) {
        this.a.add(jVar);
    }

    public void d(ph.j<?> jVar) {
        this.a.remove(jVar);
    }

    @Override // mh.m
    public void onDestroy() {
        Iterator it = sh.l.j(this.a).iterator();
        while (it.hasNext()) {
            ((ph.j) it.next()).onDestroy();
        }
    }

    @Override // mh.m
    public void onStart() {
        Iterator it = sh.l.j(this.a).iterator();
        while (it.hasNext()) {
            ((ph.j) it.next()).onStart();
        }
    }

    @Override // mh.m
    public void onStop() {
        Iterator it = sh.l.j(this.a).iterator();
        while (it.hasNext()) {
            ((ph.j) it.next()).onStop();
        }
    }
}
