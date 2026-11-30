package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m implements dl0.e<o10.h> {
    private final c module;

    private m(c cVar) {
        this.module = cVar;
    }

    public static m a(c cVar) {
        return new m(cVar);
    }

    public static o10.h c(c cVar) {
        return (o10.h) dl0.i.e(cVar.j());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o10.h get() {
        return c(this.module);
    }
}
