package eb0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class n0 implements Runnable {
    final /* synthetic */ d a;
    final /* synthetic */ int b;
    final /* synthetic */ int c;
    final /* synthetic */ o0 d;

    n0(o0 o0Var, d dVar, int i, int i2) {
        this.d = o0Var;
        this.a = dVar;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o0 o0Var = this.d;
        d dVar = this.a;
        o0Var.j(new f(dVar.d(), this.b, this.c, dVar.a(), dVar.f(), dVar.h(), dVar.g(), dVar.c(), dVar.i()));
    }
}
