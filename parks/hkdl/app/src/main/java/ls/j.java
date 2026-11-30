package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j implements dl0.e<jt.c> {
    private final d module;

    private j(d dVar) {
        this.module = dVar;
    }

    public static j a(d dVar) {
        return new j(dVar);
    }

    public static jt.c c(d dVar) {
        return (jt.c) dl0.i.e(dVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public jt.c get() {
        return c(this.module);
    }
}
