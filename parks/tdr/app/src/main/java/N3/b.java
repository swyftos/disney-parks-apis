package N3;

/* JADX INFO: compiled from: ErrorRequestCoordinator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements f, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f3195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile e f3196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile e f3197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f.a f3198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f.a f3199f;

    public b(Object obj, f fVar) {
        f.a aVar = f.a.CLEARED;
        this.f3198e = aVar;
        this.f3199f = aVar;
        this.f3194a = obj;
        this.f3195b = fVar;
    }

    private boolean l(e eVar) {
        f.a aVar = this.f3198e;
        f.a aVar2 = f.a.FAILED;
        if (aVar != aVar2) {
            return eVar.equals(this.f3196c);
        }
        if (!eVar.equals(this.f3197d)) {
            return false;
        }
        f.a aVar3 = this.f3199f;
        return aVar3 == f.a.SUCCESS || aVar3 == aVar2;
    }

    private boolean n() {
        f fVar = this.f3195b;
        return fVar == null || fVar.j(this);
    }

    private boolean o() {
        f fVar = this.f3195b;
        return fVar == null || fVar.c(this);
    }

    private boolean p() {
        f fVar = this.f3195b;
        return fVar == null || fVar.f(this);
    }

    @Override // N3.f, N3.e
    public boolean a() {
        boolean z4;
        synchronized (this.f3194a) {
            try {
                z4 = this.f3196c.a() || this.f3197d.a();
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
        synchronized (this.f3194a) {
            try {
                f fVar = this.f3195b;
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
        synchronized (this.f3194a) {
            try {
                z4 = o() && l(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    @Override // N3.e
    public void clear() {
        synchronized (this.f3194a) {
            try {
                f.a aVar = f.a.CLEARED;
                this.f3198e = aVar;
                this.f3196c.clear();
                if (this.f3199f != aVar) {
                    this.f3199f = aVar;
                    this.f3197d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // N3.f
    public void d(e eVar) {
        synchronized (this.f3194a) {
            try {
                if (eVar.equals(this.f3197d)) {
                    this.f3199f = f.a.FAILED;
                    f fVar = this.f3195b;
                    if (fVar != null) {
                        fVar.d(this);
                    }
                    return;
                }
                this.f3198e = f.a.FAILED;
                f.a aVar = this.f3199f;
                f.a aVar2 = f.a.RUNNING;
                if (aVar != aVar2) {
                    this.f3199f = aVar2;
                    this.f3197d.k();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // N3.e
    public boolean e() {
        boolean z4;
        synchronized (this.f3194a) {
            try {
                f.a aVar = this.f3198e;
                f.a aVar2 = f.a.CLEARED;
                z4 = aVar == aVar2 && this.f3199f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    @Override // N3.f
    public boolean f(e eVar) {
        boolean zP;
        synchronized (this.f3194a) {
            zP = p();
        }
        return zP;
    }

    @Override // N3.e
    public boolean g() {
        boolean z4;
        synchronized (this.f3194a) {
            try {
                f.a aVar = this.f3198e;
                f.a aVar2 = f.a.SUCCESS;
                z4 = aVar == aVar2 || this.f3199f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    @Override // N3.e
    public boolean h(e eVar) {
        if (eVar instanceof b) {
            b bVar = (b) eVar;
            if (this.f3196c.h(bVar.f3196c) && this.f3197d.h(bVar.f3197d)) {
                return true;
            }
        }
        return false;
    }

    @Override // N3.f
    public void i(e eVar) {
        synchronized (this.f3194a) {
            try {
                if (eVar.equals(this.f3196c)) {
                    this.f3198e = f.a.SUCCESS;
                } else if (eVar.equals(this.f3197d)) {
                    this.f3199f = f.a.SUCCESS;
                }
                f fVar = this.f3195b;
                if (fVar != null) {
                    fVar.i(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // N3.e
    public boolean isRunning() {
        boolean z4;
        synchronized (this.f3194a) {
            try {
                f.a aVar = this.f3198e;
                f.a aVar2 = f.a.RUNNING;
                z4 = aVar == aVar2 || this.f3199f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    @Override // N3.f
    public boolean j(e eVar) {
        boolean z4;
        synchronized (this.f3194a) {
            try {
                z4 = n() && eVar.equals(this.f3196c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    @Override // N3.e
    public void k() {
        synchronized (this.f3194a) {
            try {
                f.a aVar = this.f3198e;
                f.a aVar2 = f.a.RUNNING;
                if (aVar != aVar2) {
                    this.f3198e = aVar2;
                    this.f3196c.k();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // N3.e
    public void m() {
        synchronized (this.f3194a) {
            try {
                f.a aVar = this.f3198e;
                f.a aVar2 = f.a.RUNNING;
                if (aVar == aVar2) {
                    this.f3198e = f.a.PAUSED;
                    this.f3196c.m();
                }
                if (this.f3199f == aVar2) {
                    this.f3199f = f.a.PAUSED;
                    this.f3197d.m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q(e eVar, e eVar2) {
        this.f3196c = eVar;
        this.f3197d = eVar2;
    }
}
