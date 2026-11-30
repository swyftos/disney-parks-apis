package ev;

import com.disney.wdpro.analytics.o;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class d implements e<c> {
    private final j<o> crashHelperProvider;

    private d(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static d a(j<o> jVar) {
        return new d(jVar);
    }

    public static c c(o oVar) {
        return new c(oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((o) this.crashHelperProvider.get());
    }
}
