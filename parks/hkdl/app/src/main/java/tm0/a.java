package tm0;

import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class a implements b, wm0.a {
    cn0.b<b> a;
    volatile boolean b;

    @Override // wm0.a
    public boolean a(b bVar) {
        xm0.b.c(bVar, "disposable is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        cn0.b<b> bVar2 = this.a;
                        if (bVar2 == null) {
                            bVar2 = new cn0.b<>();
                            this.a = bVar2;
                        }
                        bVar2.a(bVar);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // wm0.a
    public boolean b(b bVar) {
        if (!c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // wm0.a
    public boolean c(b bVar) {
        xm0.b.c(bVar, "disposables is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                cn0.b<b> bVar2 = this.a;
                if (bVar2 != null && bVar2.e(bVar)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(cn0.b<b> bVar) {
        if (bVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : bVar.b()) {
            if (obj instanceof b) {
                try {
                    ((b) obj).dispose();
                } catch (Throwable th) {
                    um0.b.b(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new um0.a(arrayList);
            }
            throw cn0.a.a((Throwable) arrayList.get(0));
        }
    }

    @Override // tm0.b
    public void dispose() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                this.b = true;
                cn0.b<b> bVar = this.a;
                this.a = null;
                d(bVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e() {
        return this.b;
    }
}
