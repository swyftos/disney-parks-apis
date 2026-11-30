package hk0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class he implements p4, f8 {
    public LinkedList a;
    public volatile boolean b;

    @Override // hk0.f8
    public final boolean a(p4 p4Var) {
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        LinkedList linkedList = this.a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.a = linkedList;
                        }
                        linkedList.add(p4Var);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        p4Var.b();
        return false;
    }

    @Override // hk0.p4
    public final void b() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                this.b = true;
                LinkedList linkedList = this.a;
                ArrayList arrayList = null;
                this.a = null;
                if (linkedList == null) {
                    return;
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    try {
                        ((p4) it.next()).b();
                    } catch (Throwable th) {
                        gd.a(th);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th);
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() != 1) {
                        throw new e8(arrayList);
                    }
                    throw cc.b((Throwable) arrayList.get(0));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // hk0.f8
    public final boolean c(p4 p4Var) {
        LinkedList linkedList;
        Objects.requireNonNull(p4Var, "Disposable item is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (!this.b && (linkedList = this.a) != null && linkedList.remove(p4Var)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // hk0.f8
    public final boolean b(p4 p4Var) {
        if (!c(p4Var)) {
            return false;
        }
        p4Var.b();
        return true;
    }
}
