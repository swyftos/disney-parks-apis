package xv;

import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class y3 implements dl0.e<y20.x> {
    private final dl0.j<FlutterParkEngineManager> flutterEngineManagerProvider;
    private final c2 module;

    private y3(c2 c2Var, dl0.j<FlutterParkEngineManager> jVar) {
        this.module = c2Var;
        this.flutterEngineManagerProvider = jVar;
    }

    public static y3 a(c2 c2Var, dl0.j<FlutterParkEngineManager> jVar) {
        return new y3(c2Var, jVar);
    }

    public static y20.x c(c2 c2Var, FlutterParkEngineManager flutterParkEngineManager) {
        return (y20.x) dl0.i.e(c2Var.V(flutterParkEngineManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y20.x get() {
        return c(this.module, (FlutterParkEngineManager) this.flutterEngineManagerProvider.get());
    }
}
