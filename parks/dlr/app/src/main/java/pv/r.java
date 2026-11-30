package pv;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class r implements tk0.e<Integer> {
    private final o module;

    private r(o oVar) {
        this.module = oVar;
    }

    public static r a(o oVar) {
        return new r(oVar);
    }

    public static int c(o oVar) {
        return oVar.c();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get() {
        return Integer.valueOf(c(this.module));
    }
}
