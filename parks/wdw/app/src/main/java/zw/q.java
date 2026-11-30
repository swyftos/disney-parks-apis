package zw;

import com.disney.wdpro.ma.support.images.MADrawable;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements jm0.e<MADrawable> {
    private final j module;

    private q(j jVar) {
        this.module = jVar;
    }

    public static q a(j jVar) {
        return new q(jVar);
    }

    public static MADrawable c(j jVar) {
        return (MADrawable) jm0.i.e(jVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADrawable get() {
        return c(this.module);
    }
}
