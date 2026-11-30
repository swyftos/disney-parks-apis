package com.bumptech.glide.request;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b implements f, e {
    private final Object a;
    private final f b;
    private volatile e c;
    private volatile e d;
    private f.a e;
    private f.a f;

    public b(Object obj, f fVar) {
        f.a aVar = f.a.CLEARED;
        this.e = aVar;
        this.f = aVar;
        this.a = obj;
        this.b = fVar;
    }

    private boolean k(e eVar) {
        if (eVar.equals(this.c)) {
            return true;
        }
        return this.e == f.a.FAILED && eVar.equals(this.d);
    }

    private boolean l() {
        f fVar = this.b;
        return fVar == null || fVar.j(this);
    }

    private boolean m() {
        f fVar = this.b;
        return fVar == null || fVar.d(this);
    }

    private boolean n() {
        f fVar = this.b;
        return fVar == null || fVar.e(this);
    }

    @Override // com.bumptech.glide.request.e
    public boolean a() {
        boolean z;
        synchronized (this.a) {
            try {
                f.a aVar = this.e;
                f.a aVar2 = f.a.SUCCESS;
                z = aVar == aVar2 || this.f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.f, com.bumptech.glide.request.e
    public boolean b() {
        boolean z;
        synchronized (this.a) {
            try {
                z = this.c.b() || this.d.b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.f
    public void c(e eVar) {
        synchronized (this.a) {
            try {
                if (eVar.equals(this.c)) {
                    this.e = f.a.SUCCESS;
                } else if (eVar.equals(this.d)) {
                    this.f = f.a.SUCCESS;
                }
                f fVar = this.b;
                if (fVar != null) {
                    fVar.c(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public void clear() {
        synchronized (this.a) {
            try {
                f.a aVar = f.a.CLEARED;
                this.e = aVar;
                this.c.clear();
                if (this.f != aVar) {
                    this.f = aVar;
                    this.d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.f
    public boolean d(e eVar) {
        boolean z;
        synchronized (this.a) {
            try {
                z = m() && k(eVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.f
    public boolean e(e eVar) {
        boolean z;
        synchronized (this.a) {
            try {
                z = n() && k(eVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.e
    public boolean f() {
        boolean z;
        synchronized (this.a) {
            try {
                f.a aVar = this.e;
                f.a aVar2 = f.a.CLEARED;
                z = aVar == aVar2 && this.f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.e
    public boolean g(e eVar) {
        if (eVar instanceof b) {
            b bVar = (b) eVar;
            if (this.c.g(bVar.c) && this.d.g(bVar.d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.bumptech.glide.request.f] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // com.bumptech.glide.request.f
    public f getRoot() {
        ?? root;
        synchronized (this.a) {
            try {
                f fVar = this.b;
                this = this;
                if (fVar != null) {
                    root = fVar.getRoot();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return root;
    }

    @Override // com.bumptech.glide.request.f
    public void h(e eVar) {
        synchronized (this.a) {
            try {
                if (eVar.equals(this.d)) {
                    this.f = f.a.FAILED;
                    f fVar = this.b;
                    if (fVar != null) {
                        fVar.h(this);
                    }
                    return;
                }
                this.e = f.a.FAILED;
                f.a aVar = this.f;
                f.a aVar2 = f.a.RUNNING;
                if (aVar != aVar2) {
                    this.f = aVar2;
                    this.d.i();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public void i() {
        synchronized (this.a) {
            try {
                f.a aVar = this.e;
                f.a aVar2 = f.a.RUNNING;
                if (aVar != aVar2) {
                    this.e = aVar2;
                    this.c.i();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean isRunning() {
        boolean z;
        synchronized (this.a) {
            try {
                f.a aVar = this.e;
                f.a aVar2 = f.a.RUNNING;
                z = aVar == aVar2 || this.f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.f
    public boolean j(e eVar) {
        boolean z;
        synchronized (this.a) {
            try {
                z = l() && k(eVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    public void o(e eVar, e eVar2) {
        this.c = eVar;
        this.d = eVar2;
    }

    @Override // com.bumptech.glide.request.e
    public void pause() {
        synchronized (this.a) {
            try {
                f.a aVar = this.e;
                f.a aVar2 = f.a.RUNNING;
                if (aVar == aVar2) {
                    this.e = f.a.PAUSED;
                    this.c.pause();
                }
                if (this.f == aVar2) {
                    this.f = f.a.PAUSED;
                    this.d.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
