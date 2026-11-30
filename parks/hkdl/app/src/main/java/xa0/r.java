package xa0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class r implements t {
    private static final Object c = new Object();
    private volatile t a;
    private volatile Object b = c;

    private r(t tVar) {
        this.a = tVar;
    }

    public static t b(t tVar) {
        tVar.getClass();
        return tVar instanceof r ? tVar : new r(tVar);
    }

    public static r c(t tVar) {
        return tVar instanceof r ? (r) tVar : new r(tVar);
    }

    @Override // xa0.t
    public final Object a() {
        Object objA;
        Object obj = this.b;
        Object obj2 = c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objA = this.b;
                if (objA == obj2) {
                    objA = this.a.a();
                    Object obj3 = this.b;
                    if (obj3 != obj2 && obj3 != objA) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
                    }
                    this.b = objA;
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objA;
    }
}
