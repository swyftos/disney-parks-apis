package h20;

import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class e implements dl0.e<d> {
    private final j<o20.j> speedTrackerProvider;

    private e(j<o20.j> jVar) {
        this.speedTrackerProvider = jVar;
    }

    public static e a(j<o20.j> jVar) {
        return new e(jVar);
    }

    public static d c(o20.j jVar) {
        return new d(jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((o20.j) this.speedTrackerProvider.get());
    }
}
