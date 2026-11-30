package yn0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes31.dex */
public final class a implements b, bo0.a {
    ho0.c<b> a;
    volatile boolean b;

    @Override // bo0.a
    public boolean a(b bVar) {
        co0.b.c(bVar, "disposable is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        ho0.c<b> cVar = this.a;
                        if (cVar == null) {
                            cVar = new ho0.c<>();
                            this.a = cVar;
                        }
                        cVar.a(bVar);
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

    @Override // bo0.a
    public boolean b(b bVar) {
        if (!c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // bo0.a
    public boolean c(b bVar) {
        co0.b.c(bVar, "disposables is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                ho0.c<b> cVar = this.a;
                if (cVar != null && cVar.e(bVar)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(ho0.c<b> cVar) {
        if (cVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : cVar.b()) {
            if (obj instanceof b) {
                try {
                    ((b) obj).dispose();
                } catch (Throwable th) {
                    zn0.b.a(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new zn0.a(arrayList);
            }
            throw ho0.b.a((Throwable) arrayList.get(0));
        }
    }

    @Override // yn0.b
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
                ho0.c<b> cVar = this.a;
                this.a = null;
                d(cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e() {
        return this.b;
    }
}
