package xv;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<MAHeaderHelper> {
    private final g module;

    private l(g gVar) {
        this.module = gVar;
    }

    public static l a(g gVar) {
        return new l(gVar);
    }

    public static MAHeaderHelper c(g gVar) {
        return (MAHeaderHelper) jm0.i.e(gVar.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper get() {
        return c(this.module);
    }
}
