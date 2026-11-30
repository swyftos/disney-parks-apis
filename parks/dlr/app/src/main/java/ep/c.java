package ep;

import com.disney.wdpro.analytics.o;
import tk0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements tk0.e<b> {
    private final j<o> crashHelperProvider;
    private final j<gp.a> secretConfigProvider;

    private c(j<o> jVar, j<gp.a> jVar2) {
        this.crashHelperProvider = jVar;
        this.secretConfigProvider = jVar2;
    }

    public static c a(j<o> jVar, j<gp.a> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(o oVar, gp.a aVar) {
        return new b(oVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((o) this.crashHelperProvider.get(), (gp.a) this.secretConfigProvider.get());
    }
}
