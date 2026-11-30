package o90;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.l;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class c implements e<b> {
    private final j<l> p0Provider;
    private final j<o> p1Provider;
    private final j<com.disney.wdpro.commons.i18n.a> p2Provider;

    private c(j<l> jVar, j<o> jVar2, j<com.disney.wdpro.commons.i18n.a> jVar3) {
        this.p0Provider = jVar;
        this.p1Provider = jVar2;
        this.p2Provider = jVar3;
    }

    public static c a(j<l> jVar, j<o> jVar2, j<com.disney.wdpro.commons.i18n.a> jVar3) {
        return new c(jVar, jVar2, jVar3);
    }

    public static b c(l lVar, o oVar, com.disney.wdpro.commons.i18n.a aVar) {
        return new b(lVar, oVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((l) this.p0Provider.get(), (o) this.p1Provider.get(), (com.disney.wdpro.commons.i18n.a) this.p2Provider.get());
    }
}
