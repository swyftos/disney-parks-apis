package bc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: SubscriptionList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class j implements Tb.h {
    private LinkedList<Tb.h> a;
    private volatile boolean b;

    public j() {
    }

    private static void e(Collection<Tb.h> collection) {
        if (collection == null) {
            return;
        }
        Iterator<Tb.h> it = collection.iterator();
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

    public void a(Tb.h hVar) {
        if (hVar.b()) {
            return;
        }
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        LinkedList<Tb.h> linkedList = this.a;
                        if (linkedList == null) {
                            linkedList = new LinkedList<>();
                            this.a = linkedList;
                        }
                        linkedList.add(hVar);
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

    public void c(Tb.h hVar) {
        if (this.b) {
            return;
        }
        synchronized (this) {
            LinkedList<Tb.h> linkedList = this.a;
            if (!this.b && linkedList != null) {
                boolean zRemove = linkedList.remove(hVar);
                if (zRemove) {
                    hVar.d();
                }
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
                LinkedList<Tb.h> linkedList = this.a;
                this.a = null;
                e(linkedList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public j(Tb.h... hVarArr) {
        this.a = new LinkedList<>(Arrays.asList(hVarArr));
    }

    public j(Tb.h hVar) {
        LinkedList<Tb.h> linkedList = new LinkedList<>();
        this.a = linkedList;
        linkedList.add(hVar);
    }
}
