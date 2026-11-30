package ss;

import com.disney.wdpro.analytics.o;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class b implements e<a> {
    private final j<o> crashHelperProvider;

    private b(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static b a(j<o> jVar) {
        return new b(jVar);
    }

    public static a c(o oVar) {
        return new a(oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((o) this.crashHelperProvider.get());
    }
}
