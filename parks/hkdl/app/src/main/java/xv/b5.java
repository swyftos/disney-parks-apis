package xv;

import com.disney.hkdlprofile.listeners.HKDLProfileNavigationListener;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b5 implements dl0.e<com.disney.wdpro.aligator.c.b> {
    private final dl0.j<v10.s> deepLinkDispatcherProvider;
    private final dl0.j<ew.d> hkdlProfileManagerProvider;
    private final v4 module;
    private final dl0.j<HKDLProfileNavigationListener> profileNavigationListenerProvider;

    private b5(v4 v4Var, dl0.j<v10.s> jVar, dl0.j<ew.d> jVar2, dl0.j<HKDLProfileNavigationListener> jVar3) {
        this.module = v4Var;
        this.deepLinkDispatcherProvider = jVar;
        this.hkdlProfileManagerProvider = jVar2;
        this.profileNavigationListenerProvider = jVar3;
    }

    public static b5 a(v4 v4Var, dl0.j<v10.s> jVar, dl0.j<ew.d> jVar2, dl0.j<HKDLProfileNavigationListener> jVar3) {
        return new b5(v4Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.aligator.c.b c(v4 v4Var, v10.s sVar, ew.d dVar, HKDLProfileNavigationListener hKDLProfileNavigationListener) {
        return (com.disney.wdpro.aligator.c.b) dl0.i.e(v4Var.g(sVar, dVar, hKDLProfileNavigationListener));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.aligator.c.b get() {
        return c(this.module, (v10.s) this.deepLinkDispatcherProvider.get(), (ew.d) this.hkdlProfileManagerProvider.get(), (HKDLProfileNavigationListener) this.profileNavigationListenerProvider.get());
    }
}
