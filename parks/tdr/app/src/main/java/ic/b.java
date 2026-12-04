package ic;

import Tb.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: CompositeSubscription.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class b implements h {
    private Set<h> a;
    private volatile boolean b;

    private static void f(Collection<h> collection) {
        if (collection == null) {
            return;
        }
        Iterator<h> it = collection.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                it.next().d();
            } catch (Throwable th) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        Wb.a.c(arrayList);
    }

    public void a(h hVar) {
        if (hVar.b()) {
            return;
        }
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        if (this.a == null) {
                            this.a = new HashSet(4);
                        }
                        this.a.add(hVar);
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        hVar.d();
    }

    @Override // Tb.h
    public boolean b() {
        return this.b;
    }

    public void c() {
        Set<h> set;
        if (this.b) {
            return;
        }
        synchronized (this) {
            if (!this.b && (set = this.a) != null) {
                this.a = null;
                f(set);
            }
        }
    }

    @Override // Tb.h
    public void d() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                this.b = true;
                Set<h> set = this.a;
                this.a = null;
                f(set);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(h hVar) {
        Set<h> set;
        if (this.b) {
            return;
        }
        synchronized (this) {
            if (!this.b && (set = this.a) != null) {
                boolean zRemove = set.remove(hVar);
                if (zRemove) {
                    hVar.d();
                }
            }
        }
    }
}
