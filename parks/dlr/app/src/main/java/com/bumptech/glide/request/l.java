package com.bumptech.glide.request;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class l implements f, e {
    private final f a;
    private final Object b;
    private volatile e c;
    private volatile e d;
    private f.a e;
    private f.a f;
    private boolean g;

    public l(Object obj, f fVar) {
        f.a aVar = f.a.CLEARED;
        this.e = aVar;
        this.f = aVar;
        this.b = obj;
        this.a = fVar;
    }

    private boolean k() {
        f fVar = this.a;
        return fVar == null || fVar.j(this);
    }

    private boolean l() {
        f fVar = this.a;
        return fVar == null || fVar.d(this);
    }

    private boolean m() {
        f fVar = this.a;
        return fVar == null || fVar.e(this);
    }

    @Override // com.bumptech.glide.request.e
    public boolean a() {
        boolean z;
        synchronized (this.b) {
            z = this.e == f.a.SUCCESS;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.f, com.bumptech.glide.request.e
    public boolean b() {
        boolean z;
        synchronized (this.b) {
            try {
                z = this.d.b() || this.c.b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.f
    public void c(e eVar) {
        synchronized (this.b) {
            try {
                if (eVar.equals(this.d)) {
                    this.f = f.a.SUCCESS;
                    return;
                }
                this.e = f.a.SUCCESS;
                f fVar = this.a;
                if (fVar != null) {
                    fVar.c(this);
                }
                if (!this.f.isComplete()) {
                    this.d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public void clear() {
        synchronized (this.b) {
            this.g = false;
            f.a aVar = f.a.CLEARED;
            this.e = aVar;
            this.f = aVar;
            this.d.clear();
            this.c.clear();
        }
    }

    @Override // com.bumptech.glide.request.f
    public boolean d(e eVar) {
        boolean z;
        synchronized (this.b) {
            try {
                z = l() && eVar.equals(this.c) && !b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.f
    public boolean e(e eVar) {
        boolean z;
        synchronized (this.b) {
            try {
                z = m() && (eVar.equals(this.c) || this.e != f.a.SUCCESS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.e
    public boolean f() {
        boolean z;
        synchronized (this.b) {
            z = this.e == f.a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.e
    public boolean g(e eVar) {
        if (eVar instanceof l) {
            l lVar = (l) eVar;
            if (this.c != null ? this.c.g(lVar.c) : lVar.c == null) {
                if (this.d == null) {
                    if (lVar.d == null) {
                        return true;
                    }
                } else if (this.d.g(lVar.d)) {
                    return true;
                }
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
        synchronized (this.b) {
            try {
                f fVar = this.a;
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
        synchronized (this.b) {
            try {
                if (!eVar.equals(this.c)) {
                    this.f = f.a.FAILED;
                    return;
                }
                this.e = f.a.FAILED;
                f fVar = this.a;
                if (fVar != null) {
                    fVar.h(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public void i() {
        synchronized (this.b) {
            try {
                this.g = true;
                try {
                    if (this.e != f.a.SUCCESS) {
                        f.a aVar = this.f;
                        f.a aVar2 = f.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f = aVar2;
                            this.d.i();
                        }
                    }
                    if (this.g) {
                        f.a aVar3 = this.e;
                        f.a aVar4 = f.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.e = aVar4;
                            this.c.i();
                        }
                    }
                    this.g = false;
                } catch (Throwable th2) {
                    this.g = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean isRunning() {
        boolean z;
        synchronized (this.b) {
            z = this.e == f.a.RUNNING;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.f
    public boolean j(e eVar) {
        boolean z;
        synchronized (this.b) {
            try {
                z = k() && eVar.equals(this.c) && this.e != f.a.PAUSED;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    public void n(e eVar, e eVar2) {
        this.c = eVar;
        this.d = eVar2;
    }

    @Override // com.bumptech.glide.request.e
    public void pause() {
        synchronized (this.b) {
            try {
                if (!this.f.isComplete()) {
                    this.f = f.a.PAUSED;
                    this.d.pause();
                }
                if (!this.e.isComplete()) {
                    this.e = f.a.PAUSED;
                    this.c.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
