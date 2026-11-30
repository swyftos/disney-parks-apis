package xa0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class q implements t {
    private t a;

    public static void b(t tVar, t tVar2) {
        q qVar = (q) tVar;
        if (qVar.a != null) {
            throw new IllegalStateException();
        }
        qVar.a = tVar2;
    }

    @Override // xa0.t
    public final Object a() {
        t tVar = this.a;
        if (tVar != null) {
            return tVar.a();
        }
        throw new IllegalStateException();
    }
}
