package ga0;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class n extends j {
    final /* synthetic */ t b;

    n(t tVar) {
        this.b = tVar;
    }

    @Override // ga0.j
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
