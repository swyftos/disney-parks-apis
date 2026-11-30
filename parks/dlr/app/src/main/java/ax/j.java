package ax;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: classes32.dex */
public final class j implements tk0.e<MAHeaderHelper> {
    private final f module;

    private j(f fVar) {
        this.module = fVar;
    }

    public static j a(f fVar) {
        return new j(fVar);
    }

    public static MAHeaderHelper c(f fVar) {
        return (MAHeaderHelper) tk0.i.e(fVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper get() {
        return c(this.module);
    }
}
