package yj;

import android.app.Application;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class zf {
    public static final aj.c f = new aj.c("GdprControllerImpl");
    public final u3 a;
    public final cj.c b;
    public final bj.a c;
    public final wa d;
    public final bj.d e;

    public zf(Application application, u3 u3Var, cj.c cVar, bj.a aVar, wa waVar) {
        this.a = u3Var;
        this.b = cVar;
        this.c = aVar;
        this.d = waVar;
        this.e = ni.a.h(application).getPreferencesStore();
    }

    public final void a() {
        u3 u3Var = this.a;
        u3Var.a.c(new File(u3Var.b));
        f.j("Wiped storage.");
    }

    public final void b() {
        aj.c cVar = f;
        cVar.f("GdprController, clearAndFlushAll");
        this.e.p();
        this.c.e();
        cVar.j("Wiped preferences.");
        wa waVar = this.d;
        ri.c cVar2 = new ri.c() { // from class: yj.xf
            @Override // yj.ri.c
            public final void a() {
                this.a.a();
            }
        };
        ri.b bVar = new ri.b() { // from class: yj.yf
            @Override // yj.ri.b
            public final void a() {
                this.a.a();
            }
        };
        Intrinsics.checkNotNullParameter(cVar2, "onSuccess");
        Intrinsics.checkNotNullParameter(bVar, "onError");
        p8 p8Var = waVar.e;
        p8Var.getClass();
        Intrinsics.checkNotNullParameter(cVar2, "onSuccess");
        Intrinsics.checkNotNullParameter(bVar, "onError");
        ri riVar = p8Var.j;
        if (riVar != null) {
            p8Var.a.c();
            Intrinsics.checkNotNullParameter(cVar2, "onSuccess");
            Intrinsics.checkNotNullParameter(bVar, "onError");
            Intrinsics.checkNotNullExpressionValue(riVar.a.submit(new ri.a(riVar, cVar2, bVar)), "threadExecutor.submit(Di…able(onSuccess, onError))");
        }
    }
}
