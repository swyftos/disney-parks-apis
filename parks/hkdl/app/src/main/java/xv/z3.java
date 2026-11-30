package xv;

import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class z3 implements dl0.e<y20.y> {
    private final dl0.j<FlutterParkEngineManager> flutterEngineManagerProvider;
    private final c2 module;

    private z3(c2 c2Var, dl0.j<FlutterParkEngineManager> jVar) {
        this.module = c2Var;
        this.flutterEngineManagerProvider = jVar;
    }

    public static z3 a(c2 c2Var, dl0.j<FlutterParkEngineManager> jVar) {
        return new z3(c2Var, jVar);
    }

    public static y20.y c(c2 c2Var, FlutterParkEngineManager flutterParkEngineManager) {
        return (y20.y) dl0.i.e(c2Var.W(flutterParkEngineManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y20.y get() {
        return c(this.module, (FlutterParkEngineManager) this.flutterEngineManagerProvider.get());
    }
}
