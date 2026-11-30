package com.bumptech.glide.request;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b implements e, d {
    private final Object a;
    private final e b;
    private volatile d c;
    private volatile d d;
    private e.a e;
    private e.a f;

    public b(Object obj, e eVar) {
        e.a aVar = e.a.CLEARED;
        this.e = aVar;
        this.f = aVar;
        this.a = obj;
        this.b = eVar;
    }

    private boolean k(d dVar) {
        e.a aVar = this.e;
        e.a aVar2 = e.a.FAILED;
        if (aVar != aVar2) {
            return dVar.equals(this.c);
        }
        if (!dVar.equals(this.d)) {
            return false;
        }
        e.a aVar3 = this.f;
        return aVar3 == e.a.SUCCESS || aVar3 == aVar2;
    }

    private boolean l() {
        e eVar = this.b;
        return eVar == null || eVar.j(this);
    }

    private boolean m() {
        e eVar = this.b;
        return eVar == null || eVar.d(this);
    }

    private boolean n() {
        e eVar = this.b;
        return eVar == null || eVar.e(this);
    }

    @Override // com.bumptech.glide.request.d
    public boolean a() {
        boolean z;
        synchronized (this.a) {
            try {
                e.a aVar = this.e;
                e.a aVar2 = e.a.SUCCESS;
                z = aVar == aVar2 || this.f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.e, com.bumptech.glide.request.d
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

    @Override // com.bumptech.glide.request.e
    public void c(d dVar) {
        synchronized (this.a) {
            try {
                if (dVar.equals(this.c)) {
                    this.e = e.a.SUCCESS;
                } else if (dVar.equals(this.d)) {
                    this.f = e.a.SUCCESS;
                }
                e eVar = this.b;
                if (eVar != null) {
                    eVar.c(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        synchronized (this.a) {
            try {
                e.a aVar = e.a.CLEARED;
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

    @Override // com.bumptech.glide.request.e
    public boolean d(d dVar) {
        boolean z;
        synchronized (this.a) {
            try {
                z = m() && k(dVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.e
    public boolean e(d dVar) {
        boolean zN;
        synchronized (this.a) {
            zN = n();
        }
        return zN;
    }

    @Override // com.bumptech.glide.request.d
    public boolean f() {
        boolean z;
        synchronized (this.a) {
            try {
                e.a aVar = this.e;
                e.a aVar2 = e.a.CLEARED;
                z = aVar == aVar2 && this.f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.d
    public boolean g(d dVar) {
        if (dVar instanceof b) {
            b bVar = (b) dVar;
            if (this.c.g(bVar.c) && this.d.g(bVar.d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.bumptech.glide.request.e] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // com.bumptech.glide.request.e
    public e getRoot() {
        ?? root;
        synchronized (this.a) {
            try {
                e eVar = this.b;
                this = this;
                if (eVar != null) {
                    root = eVar.getRoot();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return root;
    }

    @Override // com.bumptech.glide.request.e
    public void h(d dVar) {
        synchronized (this.a) {
            try {
                if (dVar.equals(this.d)) {
                    this.f = e.a.FAILED;
                    e eVar = this.b;
                    if (eVar != null) {
                        eVar.h(this);
                    }
                    return;
                }
                this.e = e.a.FAILED;
                e.a aVar = this.f;
                e.a aVar2 = e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f = aVar2;
                    this.d.i();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public void i() {
        synchronized (this.a) {
            try {
                e.a aVar = this.e;
                e.a aVar2 = e.a.RUNNING;
                if (aVar != aVar2) {
                    this.e = aVar2;
                    this.c.i();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z;
        synchronized (this.a) {
            try {
                e.a aVar = this.e;
                e.a aVar2 = e.a.RUNNING;
                z = aVar == aVar2 || this.f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.e
    public boolean j(d dVar) {
        boolean z;
        synchronized (this.a) {
            try {
                z = l() && dVar.equals(this.c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    public void o(d dVar, d dVar2) {
        this.c = dVar;
        this.d = dVar2;
    }

    @Override // com.bumptech.glide.request.d
    public void pause() {
        synchronized (this.a) {
            try {
                e.a aVar = this.e;
                e.a aVar2 = e.a.RUNNING;
                if (aVar == aVar2) {
                    this.e = e.a.PAUSED;
                    this.c.pause();
                }
                if (this.f == aVar2) {
                    this.f = e.a.PAUSED;
                    this.d.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
