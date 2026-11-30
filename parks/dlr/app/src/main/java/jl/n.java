package jl;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class n implements tk0.e<kl.a> {
    private final l module;

    private n(l lVar) {
        this.module = lVar;
    }

    public static n a(l lVar) {
        return new n(lVar);
    }

    public static kl.a c(l lVar) {
        return (kl.a) tk0.i.e(lVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public kl.a get() {
        return c(this.module);
    }
}
