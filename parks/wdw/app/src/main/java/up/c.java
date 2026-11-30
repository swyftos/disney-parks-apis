package up;

import com.disney.wdpro.analytics.o;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements jm0.e<b> {
    private final j<o> crashHelperProvider;
    private final j<wp.a> secretConfigProvider;

    private c(j<o> jVar, j<wp.a> jVar2) {
        this.crashHelperProvider = jVar;
        this.secretConfigProvider = jVar2;
    }

    public static c a(j<o> jVar, j<wp.a> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(o oVar, wp.a aVar) {
        return new b(oVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((o) this.crashHelperProvider.get(), (wp.a) this.secretConfigProvider.get());
    }
}
