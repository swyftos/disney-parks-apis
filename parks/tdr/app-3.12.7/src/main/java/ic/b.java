package ic;

import Tb.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: CompositeSubscription.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<h> f34508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f34509b;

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
        if (!this.f34509b) {
            synchronized (this) {
                try {
                    if (!this.f34509b) {
                        if (this.f34508a == null) {
                            this.f34508a = new HashSet(4);
                        }
                        this.f34508a.add(hVar);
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
        return this.f34509b;
    }

    public void c() {
        Set<h> set;
        if (this.f34509b) {
            return;
        }
        synchronized (this) {
            if (!this.f34509b && (set = this.f34508a) != null) {
                this.f34508a = null;
                f(set);
            }
        }
    }

    @Override // Tb.h
    public void d() {
        if (this.f34509b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f34509b) {
                    return;
                }
                this.f34509b = true;
                Set<h> set = this.f34508a;
                this.f34508a = null;
                f(set);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(h hVar) {
        Set<h> set;
        if (this.f34509b) {
            return;
        }
        synchronized (this) {
            if (!this.f34509b && (set = this.f34508a) != null) {
                boolean zRemove = set.remove(hVar);
                if (zRemove) {
                    hVar.d();
                }
            }
        }
    }
}
