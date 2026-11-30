package gy;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements jm0.e<oy.b> {
    private final j module;

    private q(j jVar) {
        this.module = jVar;
    }

    public static q a(j jVar) {
        return new q(jVar);
    }

    public static oy.b c(j jVar) {
        return (oy.b) jm0.i.e(jVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oy.b get() {
        return c(this.module);
    }
}
