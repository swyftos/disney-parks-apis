package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vj implements k3 {
    public final /* synthetic */ g a;
    public final /* synthetic */ String b;

    public vj(g gVar, String str) {
        this.a = gVar;
        this.b = str;
    }

    @Override // hk0.k3
    public final Object apply(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        g gVar = this.a;
        wi wiVar = new wi(this.b, iIntValue);
        q5 q5Var = ec.c;
        s4 s4Var = ec.b;
        return gVar.k(q5Var, s4Var, wiVar, s4Var);
    }
}
