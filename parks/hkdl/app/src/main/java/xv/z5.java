package xv;

import com.disney.hkdlprofile.LightBoxNavigator;
import com.disney.hkdlprofile.listeners.HKDLProfileNavigationListener;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class z5 implements dl0.e<HKDLProfileNavigationListener> {
    private final dl0.j<LightBoxNavigator> lightBoxNavigatorProvider;
    private final e5 module;

    private z5(e5 e5Var, dl0.j<LightBoxNavigator> jVar) {
        this.module = e5Var;
        this.lightBoxNavigatorProvider = jVar;
    }

    public static z5 a(e5 e5Var, dl0.j<LightBoxNavigator> jVar) {
        return new z5(e5Var, jVar);
    }

    public static HKDLProfileNavigationListener c(e5 e5Var, LightBoxNavigator lightBoxNavigator) {
        return (HKDLProfileNavigationListener) dl0.i.e(e5Var.u(lightBoxNavigator));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HKDLProfileNavigationListener get() {
        return c(this.module, (LightBoxNavigator) this.lightBoxNavigatorProvider.get());
    }
}
