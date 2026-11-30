package yj;

import android.app.Application;
import android.view.View;
import com.baidu.platform.comapi.map.MapController;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class wg extends lg {
    public final l1 q;
    public final l7 r;
    public w3<View> s;
    public final gm t;
    public final a7 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg(Application application, l1 l1Var, ej.t tVar, f2<si.a> f2Var, l7 l7Var) {
        super(application, tVar);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(l1Var, "touchTargetDetector");
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(f2Var, "composeInterfaceProvider");
        this.q = l1Var;
        this.r = l7Var;
        this.t = new gm(new b(f2Var), new z());
        this.u = new a7();
    }

    @Override // yj.lg
    public final void a() {
        super.a();
        w3<View> w3Var = this.s;
        if (w3Var != null) {
            w3.a aVar = w3Var.a;
            while (aVar != null) {
                w3.a aVar2 = aVar.b;
                aVar.a.clear();
                aVar.c = null;
                aVar.b = null;
                aVar = aVar2;
            }
            w3Var.a = null;
            w3Var.b = null;
        }
    }

    @Override // yj.lg
    public final void c(fk fkVar) {
        Intrinsics.checkNotNullParameter(fkVar, "gestureResult");
        Intrinsics.checkNotNullParameter(fkVar, "gestureResult");
        w3<View> w3Var = this.s;
        if (w3Var != null) {
            fkVar.k = w3Var;
            dl dlVarA = this.t.a(new vl.a(w3Var, this.e, this.f));
            if (dlVarA != null) {
                if (fkVar.b == 6 && this.r != null && xi.c.a(ni.a.INSTANCE.a(), MapController.HEATMAP_LAYER_TAG)) {
                    fkVar.l = this.r.a(dlVarA, this.e, this.f);
                }
                this.u.getClass();
                Intrinsics.checkNotNullParameter(dlVarA, "gestureTarget");
                dl.b bVar = dlVarA.b;
                fkVar.c = bVar instanceof pm ? new a1(dlVarA.a, ((pm) bVar).a) : new i0(dlVarA.a);
                fkVar.a = dlVarA.c;
            }
        }
    }
}
