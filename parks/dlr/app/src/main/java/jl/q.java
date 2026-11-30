package jl;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class q implements tk0.e<ll.c> {
    private final l module;

    private q(l lVar) {
        this.module = lVar;
    }

    public static q a(l lVar) {
        return new q(lVar);
    }

    public static ll.c c(l lVar) {
        return (ll.c) tk0.i.e(lVar.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ll.c get() {
        return c(this.module);
    }
}
