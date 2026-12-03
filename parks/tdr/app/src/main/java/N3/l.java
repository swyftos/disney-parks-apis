package N3;

/* JADX INFO: compiled from: ThumbnailRequestCoordinator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class l implements f, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f3258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile e f3260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile e f3261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f.a f3262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f.a f3263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3264g;

    public l(Object obj, f fVar) {
        f.a aVar = f.a.CLEARED;
        this.f3262e = aVar;
        this.f3263f = aVar;
        this.f3259b = obj;
        this.f3258a = fVar;
    }

    private boolean l() {
        f fVar = this.f3258a;
        return fVar == null || fVar.j(this);
    }

    private boolean n() {
        f fVar = this.f3258a;
        return fVar == null || fVar.c(this);
    }

    private boolean o() {
        f fVar = this.f3258a;
        return fVar == null || fVar.f(this);
    }

    @Override // N3.f, N3.e
    public boolean a() {
        boolean z4;
        synchronized (this.f3259b) {
            try {
                z4 = this.f3261d.a() || this.f3260c.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [N3.f] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // N3.f
    public f b() {
        ?? B4;
        synchronized (this.f3259b) {
            try {
                f fVar = this.f3258a;
                this = this;
                if (fVar != null) {
                    B4 = fVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return B4;
    }

    @Override // N3.f
    public boolean c(e eVar) {
        boolean z4;
        synchronized (this.f3259b) {
            try {
                z4 = n() && eVar.equals(this.f3260c) && !a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    @Override // N3.e
    public void clear() {
        synchronized (this.f3259b) {
            this.f3264g = false;
            f.a aVar = f.a.CLEARED;
            this.f3262e = aVar;
            this.f3263f = aVar;
            this.f3261d.clear();
            this.f3260c.clear();
        }
    }

    @Override // N3.f
    public void d(e eVar) {
        synchronized (this.f3259b) {
            try {
                if (!eVar.equals(this.f3260c)) {
                    this.f3263f = f.a.FAILED;
                    return;
                }
                this.f3262e = f.a.FAILED;
                f fVar = this.f3258a;
                if (fVar != null) {
                    fVar.d(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // N3.e
    public boolean e() {
        boolean z4;
        synchronized (this.f3259b) {
            z4 = this.f3262e == f.a.CLEARED;
        }
        return z4;
    }

    @Override // N3.f
    public boolean f(e eVar) {
        boolean z4;
        synchronized (this.f3259b) {
            try {
                z4 = o() && (eVar.equals(this.f3260c) || this.f3262e != f.a.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    @Override // N3.e
    public boolean g() {
        boolean z4;
        synchronized (this.f3259b) {
            z4 = this.f3262e == f.a.SUCCESS;
        }
        return z4;
    }

    @Override // N3.e
    public boolean h(e eVar) {
        if (eVar instanceof l) {
            l lVar = (l) eVar;
            if (this.f3260c != null ? this.f3260c.h(lVar.f3260c) : lVar.f3260c == null) {
                if (this.f3261d == null) {
                    if (lVar.f3261d == null) {
                        return true;
                    }
                } else if (this.f3261d.h(lVar.f3261d)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // N3.f
    public void i(e eVar) {
        synchronized (this.f3259b) {
            try {
                if (eVar.equals(this.f3261d)) {
                    this.f3263f = f.a.SUCCESS;
                    return;
                }
                this.f3262e = f.a.SUCCESS;
                f fVar = this.f3258a;
                if (fVar != null) {
                    fVar.i(this);
                }
                if (!this.f3263f.b()) {
                    this.f3261d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // N3.e
    public boolean isRunning() {
        boolean z4;
        synchronized (this.f3259b) {
            z4 = this.f3262e == f.a.RUNNING;
        }
        return z4;
    }

    @Override // N3.f
    public boolean j(e eVar) {
        boolean z4;
        synchronized (this.f3259b) {
            try {
                z4 = l() && eVar.equals(this.f3260c) && this.f3262e != f.a.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    @Override // N3.e
    public void k() {
        synchronized (this.f3259b) {
            try {
                this.f3264g = true;
                try {
                    if (this.f3262e != f.a.SUCCESS) {
                        f.a aVar = this.f3263f;
                        f.a aVar2 = f.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f3263f = aVar2;
                            this.f3261d.k();
                        }
                    }
                    if (this.f3264g) {
                        f.a aVar3 = this.f3262e;
                        f.a aVar4 = f.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.f3262e = aVar4;
                            this.f3260c.k();
                        }
                    }
                    this.f3264g = false;
                } catch (Throwable th) {
                    this.f3264g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // N3.e
    public void m() {
        synchronized (this.f3259b) {
            try {
                if (!this.f3263f.b()) {
                    this.f3263f = f.a.PAUSED;
                    this.f3261d.m();
                }
                if (!this.f3262e.b()) {
                    this.f3262e = f.a.PAUSED;
                    this.f3260c.m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void p(e eVar, e eVar2) {
        this.f3260c = eVar;
        this.f3261d = eVar2;
    }
}
