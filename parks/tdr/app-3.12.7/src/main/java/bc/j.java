package bc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: SubscriptionList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class j implements Tb.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinkedList<Tb.h> f22952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f22953b;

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
        if (!this.f22953b) {
            synchronized (this) {
                try {
                    if (!this.f22953b) {
                        LinkedList<Tb.h> linkedList = this.f22952a;
                        if (linkedList == null) {
                            linkedList = new LinkedList<>();
                            this.f22952a = linkedList;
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
        return this.f22953b;
    }

    public void c(Tb.h hVar) {
        if (this.f22953b) {
            return;
        }
        synchronized (this) {
            LinkedList<Tb.h> linkedList = this.f22952a;
            if (!this.f22953b && linkedList != null) {
                boolean zRemove = linkedList.remove(hVar);
                if (zRemove) {
                    hVar.d();
                }
            }
        }
    }

    @Override // Tb.h
    public void d() {
        if (this.f22953b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f22953b) {
                    return;
                }
                this.f22953b = true;
                LinkedList<Tb.h> linkedList = this.f22952a;
                this.f22952a = null;
                e(linkedList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public j(Tb.h... hVarArr) {
        this.f22952a = new LinkedList<>(Arrays.asList(hVarArr));
    }

    public j(Tb.h hVar) {
        LinkedList<Tb.h> linkedList = new LinkedList<>();
        this.f22952a = linkedList;
        linkedList.add(hVar);
    }
}
