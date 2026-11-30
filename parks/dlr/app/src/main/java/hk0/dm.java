package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dm implements p4, x1 {
    public final rm a;
    public final an b;
    public boolean c;
    public boolean d;
    public og e;
    public boolean f;
    public volatile boolean g;
    public long h;

    public dm(rm rmVar, an anVar) {
        this.a = rmVar;
        this.b = anVar;
    }

    public final void a(Object obj, long j) {
        if (this.g) {
            return;
        }
        if (!this.f) {
            synchronized (this) {
                try {
                    if (this.g) {
                        return;
                    }
                    if (this.h == j) {
                        return;
                    }
                    if (this.d) {
                        og ogVar = this.e;
                        if (ogVar == null) {
                            ogVar = new og();
                            this.e = ogVar;
                        }
                        int i = ogVar.c;
                        if (i == 4) {
                            Object[] objArr = new Object[5];
                            ogVar.b[4] = objArr;
                            ogVar.b = objArr;
                            i = 0;
                        }
                        ogVar.b[i] = obj;
                        ogVar.c = i + 1;
                        return;
                    }
                    this.c = true;
                    this.f = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        a(obj);
    }

    @Override // hk0.p4
    public final void b() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.b.q(this);
    }

    public final void c() {
        og ogVar;
        Object obj;
        while (!this.g) {
            synchronized (this) {
                try {
                    ogVar = this.e;
                    if (ogVar == null) {
                        this.d = false;
                        return;
                    }
                    this.e = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (Object[] objArr = ogVar.a; objArr != null; objArr = objArr[4]) {
                for (int i = 0; i < 4 && (obj = objArr[i]) != null; i++) {
                    if (a(obj)) {
                        break;
                    }
                }
            }
        }
    }

    @Override // hk0.x1
    public final boolean a(Object obj) {
        if (this.g) {
            return true;
        }
        rm rmVar = this.a;
        if (obj == on.COMPLETE) {
            rmVar.onComplete();
            return true;
        }
        if (obj instanceof qm) {
            rmVar.onError(((qm) obj).a);
            return true;
        }
        rmVar.onNext(obj);
        return false;
    }
}
