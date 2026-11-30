package cb0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class n extends j {
    final /* synthetic */ t b;

    n(t tVar) {
        this.b = tVar;
    }

    @Override // cb0.j
    public final void a() {
        t tVar = this.b;
        if (tVar.m != null) {
            tVar.b.d("Unbind from service.", new Object[0]);
            t tVar2 = this.b;
            tVar2.a.unbindService(tVar2.l);
            this.b.g = false;
            this.b.m = null;
            this.b.l = null;
        }
        this.b.t();
    }
}
