package bw;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: classes32.dex */
public final class b implements e<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> {
    private final a module;

    private b(a aVar) {
        this.module = aVar;
    }

    public static com.disney.wdpro.hawkeye.ui.hub.manage.media.b a(a aVar) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.b) i.e(aVar.a());
    }

    public static b b(a aVar) {
        return new b(aVar);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.hub.manage.media.b get() {
        return a(this.module);
    }
}
