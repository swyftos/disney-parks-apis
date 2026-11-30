package dd;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class a<A, B> implements e {
    private final j<A> a;
    private final j<B> b;
    private final String c;

    public a(j<A> jVar, String str, j<B> jVar2) {
        this.a = jVar;
        this.c = str;
        this.b = jVar2;
    }

    @Override // dd.e
    public q a(c cVar) {
        if (this.c == null) {
            return new q(q.a.MISSING_OPERATOR, "Operator is null, Comparison returned false");
        }
        j<A> jVar = this.a;
        if (jVar == null || this.b == null) {
            return new q(q.a.INVALID_OPERAND, "Operand is null, Comparison returned false.");
        }
        A a = jVar.a(cVar);
        B bA = this.b.a(cVar);
        return (a == null || bA == null) ? new q(q.a.INVALID_OPERAND, String.format("Comparison %s %s %s returned false", a, this.c, bA)) : cVar.b.b(a, this.c, bA);
    }
}
