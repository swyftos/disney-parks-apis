package mw;

import com.disney.wdpro.ma.support.images.MADrawable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class q implements tk0.e<MADrawable> {
    private final j module;

    private q(j jVar) {
        this.module = jVar;
    }

    public static q a(j jVar) {
        return new q(jVar);
    }

    public static MADrawable c(j jVar) {
        return (MADrawable) tk0.i.e(jVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADrawable get() {
        return c(this.module);
    }
}
