package il;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class t implements dl0.e<s> {
    private final dl0.j<fl.e> a;

    private t(dl0.j<fl.e> jVar) {
        this.a = jVar;
    }

    public static t a(dl0.j<fl.e> jVar) {
        return new t(jVar);
    }

    public static s c(fl.e eVar) {
        return new s(eVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c((fl.e) this.a.get());
    }
}
