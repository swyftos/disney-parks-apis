package M3;

/* JADX INFO: compiled from: ThumbnailRequestCoordinator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class l implements f, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f7605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile e f7607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile e f7608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f.a f7609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f.a f7610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7611g;

    public l(Object obj, f fVar) {
        f.a aVar = f.a.CLEARED;
        this.f7609e = aVar;
        this.f7610f = aVar;
        this.f7606b = obj;
        this.f7605a = fVar;
    }

    private boolean l() {
        f fVar = this.f7605a;
        return fVar == null || fVar.g(this);
    }

    private boolean n() {
        f fVar = this.f7605a;
        return fVar == null || fVar.i(this);
    }

    private boolean o() {
        f fVar = this.f7605a;
        return fVar == null || fVar.j(this);
    }

    @Override // M3.f, M3.e
    public boolean a() {
        boolean z10;
        synchronized (this.f7606b) {
            try {
                z10 = this.f7608d.a() || this.f7607c.a();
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
        synchronized (this.f7606b) {
            try {
                f fVar = this.f7605a;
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
        synchronized (this.f7606b) {
            try {
                if (!eVar.equals(this.f7607c)) {
                    this.f7610f = f.a.FAILED;
                    return;
                }
                this.f7609e = f.a.FAILED;
                f fVar = this.f7605a;
                if (fVar != null) {
                    fVar.c(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // M3.e
    public void clear() {
        synchronized (this.f7606b) {
            this.f7611g = false;
            f.a aVar = f.a.CLEARED;
            this.f7609e = aVar;
            this.f7610f = aVar;
            this.f7608d.clear();
            this.f7607c.clear();
        }
    }

    @Override // M3.e
    public boolean d(e eVar) {
        if (eVar instanceof l) {
            l lVar = (l) eVar;
            if (this.f7607c != null ? this.f7607c.d(lVar.f7607c) : lVar.f7607c == null) {
                if (this.f7608d == null) {
                    if (lVar.f7608d == null) {
                        return true;
                    }
                } else if (this.f7608d.d(lVar.f7608d)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // M3.f
    public void e(e eVar) {
        synchronized (this.f7606b) {
            try {
                if (eVar.equals(this.f7608d)) {
                    this.f7610f = f.a.SUCCESS;
                    return;
                }
                this.f7609e = f.a.SUCCESS;
                f fVar = this.f7605a;
                if (fVar != null) {
                    fVar.e(this);
                }
                if (!this.f7610f.b()) {
                    this.f7608d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // M3.e
    public boolean f() {
        boolean z10;
        synchronized (this.f7606b) {
            z10 = this.f7609e == f.a.CLEARED;
        }
        return z10;
    }

    @Override // M3.f
    public boolean g(e eVar) {
        boolean z10;
        synchronized (this.f7606b) {
            try {
                z10 = l() && eVar.equals(this.f7607c) && this.f7609e != f.a.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // M3.e
    public boolean h() {
        boolean z10;
        synchronized (this.f7606b) {
            z10 = this.f7609e == f.a.SUCCESS;
        }
        return z10;
    }

    @Override // M3.f
    public boolean i(e eVar) {
        boolean z10;
        synchronized (this.f7606b) {
            try {
                z10 = n() && eVar.equals(this.f7607c) && !a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // M3.e
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f7606b) {
            z10 = this.f7609e == f.a.RUNNING;
        }
        return z10;
    }

    @Override // M3.f
    public boolean j(e eVar) {
        boolean z10;
        synchronized (this.f7606b) {
            try {
                z10 = o() && (eVar.equals(this.f7607c) || this.f7609e != f.a.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // M3.e
    public void k() {
        synchronized (this.f7606b) {
            try {
                this.f7611g = true;
                try {
                    if (this.f7609e != f.a.SUCCESS) {
                        f.a aVar = this.f7610f;
                        f.a aVar2 = f.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f7610f = aVar2;
                            this.f7608d.k();
                        }
                    }
                    if (this.f7611g) {
                        f.a aVar3 = this.f7609e;
                        f.a aVar4 = f.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.f7609e = aVar4;
                            this.f7607c.k();
                        }
                    }
                    this.f7611g = false;
                } catch (Throwable th) {
                    this.f7611g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // M3.e
    public void m() {
        synchronized (this.f7606b) {
            try {
                if (!this.f7610f.b()) {
                    this.f7610f = f.a.PAUSED;
                    this.f7608d.m();
                }
                if (!this.f7609e.b()) {
                    this.f7609e = f.a.PAUSED;
                    this.f7607c.m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void p(e eVar, e eVar2) {
        this.f7607c = eVar;
        this.f7608d = eVar2;
    }
}
