package zu;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class e implements tk0.e<yq.c> {
    private final a module;

    private e(a aVar) {
        this.module = aVar;
    }

    public static e a(a aVar) {
        return new e(aVar);
    }

    public static yq.c c(a aVar) {
        return (yq.c) tk0.i.e(aVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yq.c get() {
        return c(this.module);
    }
}
