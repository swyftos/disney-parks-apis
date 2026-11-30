package kw;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements jm0.e<com.disney.wdpro.aligator.c> {
    private final n module;

    private o(n nVar) {
        this.module = nVar;
    }

    public static o a(n nVar) {
        return new o(nVar);
    }

    public static com.disney.wdpro.aligator.c c(n nVar) {
        return (com.disney.wdpro.aligator.c) jm0.i.e(nVar.getNavigator());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.aligator.c get() {
        return c(this.module);
    }
}
