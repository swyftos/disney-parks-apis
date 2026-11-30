package tw;

import com.disney.wdpro.ma.support.images.MADrawable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class p implements tk0.e<MADrawable> {
    private final h module;

    private p(h hVar) {
        this.module = hVar;
    }

    public static p a(h hVar) {
        return new p(hVar);
    }

    public static MADrawable c(h hVar) {
        return (MADrawable) tk0.i.e(hVar.h());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADrawable get() {
        return c(this.module);
    }
}
