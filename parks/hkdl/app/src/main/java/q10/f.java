package q10;

import com.disney.wdpro.dash.dash_secure.h;
import dl0.j;
import hp.t0;
import java.util.Optional;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class f implements dl0.e<e> {
    private final j<bp.a> appVersionUtilsProvider;
    private final j<b> channelHelperProvider;
    private final j<Optional<h>> dashSecureManagerProvider;
    private final j<t0> themeableHeaderDaoProvider;

    private f(j<t0> jVar, j<Optional<h>> jVar2, j<b> jVar3, j<bp.a> jVar4) {
        this.themeableHeaderDaoProvider = jVar;
        this.dashSecureManagerProvider = jVar2;
        this.channelHelperProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static f a(j<t0> jVar, j<Optional<h>> jVar2, j<b> jVar3, j<bp.a> jVar4) {
        return new f(jVar, jVar2, jVar3, jVar4);
    }

    public static e c(t0 t0Var, Optional<h> optional, b bVar, bp.a aVar) {
        return new e(t0Var, optional, bVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((t0) this.themeableHeaderDaoProvider.get(), (Optional) this.dashSecureManagerProvider.get(), (b) this.channelHelperProvider.get(), (bp.a) this.appVersionUtilsProvider.get());
    }
}
