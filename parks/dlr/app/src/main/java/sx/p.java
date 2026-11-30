package sx;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class p implements tk0.e<MAHeaderHelper> {
    private final j module;

    private p(j jVar) {
        this.module = jVar;
    }

    public static p a(j jVar) {
        return new p(jVar);
    }

    public static MAHeaderHelper c(j jVar) {
        return (MAHeaderHelper) tk0.i.e(jVar.f());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper get() {
        return c(this.module);
    }
}
