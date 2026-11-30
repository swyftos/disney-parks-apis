package ak;

import android.app.Application;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class wg extends lg {

    @NotNull
    public final l1 q;

    @Nullable
    public final l7 r;

    @Nullable
    public w3<View> s;

    @NotNull
    public final gm t;

    @NotNull
    public final a7 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg(@NotNull Application application, @NotNull l1 l1Var, @NotNull gj.t tVar, @NotNull f2<ui.a> f2Var, @Nullable l7 l7Var) {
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

    @Override // ak.lg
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

    @Override // ak.lg
    public final void b(@NotNull fk fkVar) {
        Intrinsics.checkNotNullParameter(fkVar, "gestureResult");
        Intrinsics.checkNotNullParameter(fkVar, "gestureResult");
        w3<View> w3Var = this.s;
        if (w3Var != null) {
            fkVar.k = w3Var;
            dl dlVarA = this.t.a(new vl.a(w3Var, this.e, this.f));
            if (dlVarA != null) {
                if (fkVar.b == 6 && this.r != null && zi.c.a(pi.a.INSTANCE.a(), "heatmap")) {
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
