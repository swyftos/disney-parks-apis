package qy;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements jm0.e<MAHeaderHelper> {
    private final g module;

    private k(g gVar) {
        this.module = gVar;
    }

    public static k a(g gVar) {
        return new k(gVar);
    }

    public static MAHeaderHelper c(g gVar) {
        return (MAHeaderHelper) jm0.i.e(gVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper get() {
        return c(this.module);
    }
}
