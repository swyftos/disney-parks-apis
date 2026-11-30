package fb0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class h0 implements k0, g0 {
    private static final Object c = new Object();
    private volatile k0 a;
    private volatile Object b = c;

    private h0(k0 k0Var) {
        this.a = k0Var;
    }

    public static g0 a(k0 k0Var) {
        return k0Var instanceof g0 ? (g0) k0Var : new h0(k0Var);
    }

    public static k0 b(k0 k0Var) {
        k0Var.getClass();
        return k0Var instanceof h0 ? k0Var : new h0(k0Var);
    }

    @Override // fb0.k0
    public final Object zza() {
        Object objZza;
        Object obj = this.b;
        Object obj2 = c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.b;
                if (objZza == obj2) {
                    objZza = this.a.zza();
                    Object obj3 = this.b;
                    if (obj3 != obj2 && obj3 != objZza) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZza + ". This is likely due to a circular dependency.");
                    }
                    this.b = objZza;
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objZza;
    }
}
