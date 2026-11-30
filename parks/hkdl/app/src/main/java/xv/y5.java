package xv;

import com.disney.hkdlprofile.LightBoxNavigator;
import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class y5 implements dl0.e<LightBoxNavigator> {
    private final dl0.j<LightBoxSessionManager> lightBoxSessionManagerProvider;
    private final e5 module;

    private y5(e5 e5Var, dl0.j<LightBoxSessionManager> jVar) {
        this.module = e5Var;
        this.lightBoxSessionManagerProvider = jVar;
    }

    public static y5 a(e5 e5Var, dl0.j<LightBoxSessionManager> jVar) {
        return new y5(e5Var, jVar);
    }

    public static LightBoxNavigator c(e5 e5Var, LightBoxSessionManager lightBoxSessionManager) {
        return (LightBoxNavigator) dl0.i.e(e5Var.t(lightBoxSessionManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LightBoxNavigator get() {
        return c(this.module, (LightBoxSessionManager) this.lightBoxSessionManagerProvider.get());
    }
}
