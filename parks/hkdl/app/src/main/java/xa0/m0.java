package xa0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class m0 extends i0 {
    final /* synthetic */ s0 b;

    m0(s0 s0Var) {
        this.b = s0Var;
    }

    @Override // xa0.i0
    public final void a() {
        synchronized (this.b.f) {
            try {
                if (this.b.k.get() > 0 && this.b.k.decrementAndGet() > 0) {
                    this.b.b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                s0 s0Var = this.b;
                if (s0Var.m != null) {
                    s0Var.b.d("Unbind from service.", new Object[0]);
                    s0 s0Var2 = this.b;
                    s0Var2.a.unbindService(s0Var2.l);
                    this.b.g = false;
                    this.b.m = null;
                    this.b.l = null;
                }
                this.b.w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
