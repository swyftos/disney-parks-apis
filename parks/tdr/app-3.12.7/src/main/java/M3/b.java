package M3;

/* JADX INFO: compiled from: ErrorRequestCoordinator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements f, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f7542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile e f7543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile e f7544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f.a f7545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f.a f7546f;

    public b(Object obj, f fVar) {
        f.a aVar = f.a.CLEARED;
        this.f7545e = aVar;
        this.f7546f = aVar;
        this.f7541a = obj;
        this.f7542b = fVar;
    }

    private boolean l(e eVar) {
        f.a aVar = this.f7545e;
        f.a aVar2 = f.a.FAILED;
        if (aVar != aVar2) {
            return eVar.equals(this.f7543c);
        }
        if (!eVar.equals(this.f7544d)) {
            return false;
        }
        f.a aVar3 = this.f7546f;
        return aVar3 == f.a.SUCCESS || aVar3 == aVar2;
    }

    private boolean n() {
        f fVar = this.f7542b;
        return fVar == null || fVar.g(this);
    }

    private boolean o() {
        f fVar = this.f7542b;
        return fVar == null || fVar.i(this);
    }

    private boolean p() {
        f fVar = this.f7542b;
        return fVar == null || fVar.j(this);
    }

    @Override // M3.f, M3.e
    public boolean a() {
        boolean z10;
        synchronized (this.f7541a) {
            try {
                z10 = this.f7543c.a() || this.f7544d.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [M3.f] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // M3.f
    public f b() {
        ?? B10;
        synchronized (this.f7541a) {
            try {
                f fVar = this.f7542b;
                this = this;
                if (fVar != null) {
                    B10 = fVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return B10;
    }

    @Override // M3.f
    public void c(e eVar) {
        synchronized (this.f7541a) {
            try {
                if (eVar.equals(this.f7544d)) {
                    this.f7546f = f.a.FAILED;
                    f fVar = this.f7542b;
                    if (fVar != null) {
                        fVar.c(this);
                    }
                    return;
                }
                this.f7545e = f.a.FAILED;
                f.a aVar = this.f7546f;
                f.a aVar2 = f.a.RUNNING;
                if (aVar != aVar2) {
                    this.f7546f = aVar2;
                    this.f7544d.k();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // M3.e
    public void clear() {
        synchronized (this.f7541a) {
            try {
                f.a aVar = f.a.CLEARED;
                this.f7545e = aVar;
                this.f7543c.clear();
                if (this.f7546f != aVar) {
                    this.f7546f = aVar;
                    this.f7544d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // M3.e
    public boolean d(e eVar) {
        if (eVar instanceof b) {
            b bVar = (b) eVar;
            if (this.f7543c.d(bVar.f7543c) && this.f7544d.d(bVar.f7544d)) {
                return true;
            }
        }
        return false;
    }

    @Override // M3.f
    public void e(e eVar) {
        synchronized (this.f7541a) {
            try {
                if (eVar.equals(this.f7543c)) {
                    this.f7545e = f.a.SUCCESS;
                } else if (eVar.equals(this.f7544d)) {
                    this.f7546f = f.a.SUCCESS;
                }
                f fVar = this.f7542b;
                if (fVar != null) {
                    fVar.e(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // M3.e
    public boolean f() {
        boolean z10;
        synchronized (this.f7541a) {
            try {
                f.a aVar = this.f7545e;
                f.a aVar2 = f.a.CLEARED;
                z10 = aVar == aVar2 && this.f7546f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // M3.f
    public boolean g(e eVar) {
        boolean z10;
        synchronized (this.f7541a) {
            try {
                z10 = n() && eVar.equals(this.f7543c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // M3.e
    public boolean h() {
        boolean z10;
        synchronized (this.f7541a) {
            try {
                f.a aVar = this.f7545e;
                f.a aVar2 = f.a.SUCCESS;
                z10 = aVar == aVar2 || this.f7546f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // M3.f
    public boolean i(e eVar) {
        boolean z10;
        synchronized (this.f7541a) {
            try {
                z10 = o() && l(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // M3.e
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f7541a) {
            try {
                f.a aVar = this.f7545e;
                f.a aVar2 = f.a.RUNNING;
                z10 = aVar == aVar2 || this.f7546f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // M3.f
    public boolean j(e eVar) {
        boolean zP;
        synchronized (this.f7541a) {
            zP = p();
        }
        return zP;
    }

    @Override // M3.e
    public void k() {
        synchronized (this.f7541a) {
            try {
                f.a aVar = this.f7545e;
                f.a aVar2 = f.a.RUNNING;
                if (aVar != aVar2) {
                    this.f7545e = aVar2;
                    this.f7543c.k();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // M3.e
    public void m() {
        synchronized (this.f7541a) {
            try {
                f.a aVar = this.f7545e;
                f.a aVar2 = f.a.RUNNING;
                if (aVar == aVar2) {
                    this.f7545e = f.a.PAUSED;
                    this.f7543c.m();
                }
                if (this.f7546f == aVar2) {
                    this.f7546f = f.a.PAUSED;
                    this.f7544d.m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q(e eVar, e eVar2) {
        this.f7543c = eVar;
        this.f7544d = eVar2;
    }
}
