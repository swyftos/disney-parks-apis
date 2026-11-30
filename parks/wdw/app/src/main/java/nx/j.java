package nx;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements jm0.e<MAHeaderHelper> {
    private final f module;

    private j(f fVar) {
        this.module = fVar;
    }

    public static j a(f fVar) {
        return new j(fVar);
    }

    public static MAHeaderHelper c(f fVar) {
        return (MAHeaderHelper) jm0.i.e(fVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper get() {
        return c(this.module);
    }
}
