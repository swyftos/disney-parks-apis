package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cd implements gc0, og1 {
    public LinkedList a;
    public volatile boolean b;

    @Override // com.snap.camerakit.internal.og1
    public final boolean a(gc0 gc0Var) {
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        LinkedList linkedList = this.a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.a = linkedList;
                        }
                        linkedList.add(gc0Var);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        gc0Var.c();
        return false;
    }

    @Override // com.snap.camerakit.internal.og1
    public final boolean b(gc0 gc0Var) {
        Objects.requireNonNull(gc0Var, "Disposable item is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                LinkedList linkedList = this.a;
                if (linkedList != null && linkedList.remove(gc0Var)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.og1
    public final boolean c(gc0 gc0Var) {
        if (!b(gc0Var)) {
            return false;
        }
        gc0Var.c();
        return true;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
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
                        ((gc0) it.next()).c();
                    } catch (Throwable th) {
                        lc4.a(th);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th);
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() == 1) {
                        throw z14.b((Throwable) arrayList.get(0));
                    }
                    throw new xx2(arrayList);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
