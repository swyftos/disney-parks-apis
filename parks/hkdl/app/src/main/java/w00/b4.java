package w00;

import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b4 implements dl0.e<LocationManager> {
    private final dl0.j<Context> contextProvider;
    private final k1 module;

    private b4(k1 k1Var, dl0.j<Context> jVar) {
        this.module = k1Var;
        this.contextProvider = jVar;
    }

    public static b4 a(k1 k1Var, dl0.j<Context> jVar) {
        return new b4(k1Var, jVar);
    }

    public static LocationManager c(k1 k1Var, Context context) {
        return (LocationManager) dl0.i.e(k1Var.P0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationManager get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
