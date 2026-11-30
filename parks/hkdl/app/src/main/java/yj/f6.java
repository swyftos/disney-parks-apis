package yj;

import android.app.Activity;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f6 implements t4.b<Activity> {
    public final /* synthetic */ t6 a;

    public f6(t6 t6Var) {
        this.a = t6Var;
    }

    public final void accept(Object obj) {
        Activity activity = (Activity) obj;
        Intrinsics.checkNotNullParameter(activity, "value");
        this.a.b.c();
        this.a.b.d();
        t6 t6Var = this.a;
        Runnable runnable = t6Var.o;
        if (runnable != null) {
            t6Var.l.f("canceling hide event event");
            t6Var.n.removeCallbacks(runnable);
        } else {
            q0.a aVar = (q0.a) q7.b(t6Var.f, 1);
            t6Var.l.j("Starting with Session number: " + aVar.getSessionNumber());
            t6Var.l.f("sending show event");
            t6Var.c.b(aVar);
        }
        t6 t6Var2 = this.a;
        t6Var2.m = activity;
        t6Var2.j.B(activity);
        t6 t6Var3 = this.a;
        o5 o5Var = t6Var3.h;
        t6Var3.e.getClass();
        o5Var.a(n4.b);
        ((rm) this.a.g).a(activity);
        this.a.k.a(activity);
        String canonicalName = activity.getClass().getCanonicalName();
        if (canonicalName != null) {
            wa waVar = this.a.a;
            waVar.getClass();
            Intrinsics.checkNotNullParameter(canonicalName, MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME);
            q7 q7VarD = waVar.k.d();
            Intrinsics.checkNotNullExpressionValue(q7VarD, "csApplicationModule.eventsBuildersFactory");
            fb.a aVar2 = (fb.a) q7.b(q7VarD, 30);
            aVar2.k = canonicalName;
            waVar.c.b(aVar2);
        }
    }
}
