package qm0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class l<T> implements n<T> {
    public static <T> l<T> a(i<? extends T> iVar) {
        xm0.b.c(iVar, "observableSource is null");
        return dn0.a.k(new zm0.e(iVar, null));
    }

    public final l<T> b(k kVar) {
        xm0.b.c(kVar, "scheduler is null");
        return dn0.a.k(new an0.a(this, kVar));
    }
}
