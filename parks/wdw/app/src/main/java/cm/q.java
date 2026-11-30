package cm;

/* JADX INFO: loaded from: classes33.dex */
public final class q implements jm0.e<em.c> {
    private final l module;

    private q(l lVar) {
        this.module = lVar;
    }

    public static q a(l lVar) {
        return new q(lVar);
    }

    public static em.c c(l lVar) {
        return (em.c) jm0.i.e(lVar.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public em.c get() {
        return c(this.module);
    }
}
