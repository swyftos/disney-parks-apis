package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class a1 extends w0 {
    final /* synthetic */ f g;

    a1(f fVar) {
        this.g = fVar;
    }

    @Override // com.google.android.play.integrity.internal.w0
    public final void b() {
        synchronized (this.g.f) {
            try {
                if (this.g.l.get() > 0 && this.g.l.decrementAndGet() > 0) {
                    this.g.b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                f fVar = this.g;
                if (fVar.n != null) {
                    fVar.b.d("Unbind from service.", new Object[0]);
                    f fVar2 = this.g;
                    fVar2.a.unbindService(fVar2.m);
                    this.g.g = false;
                    this.g.n = null;
                    this.g.m = null;
                }
                this.g.x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
