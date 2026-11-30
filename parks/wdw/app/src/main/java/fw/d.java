package fw;

import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager.b> {
    private final c module;

    private d(c cVar) {
        this.module = cVar;
    }

    public static d a(c cVar) {
        return new d(cVar);
    }

    public static com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager.b c(c cVar) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager.b) i.e(cVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager.b get() {
        return c(this.module);
    }
}
