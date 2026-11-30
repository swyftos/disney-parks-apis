package ak;

import android.app.Application;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class zf {
    public static final cj.c f = new cj.c("GdprControllerImpl");
    public final u3 a;
    public final ej.c b;
    public final dj.a c;
    public final wa d;
    public final dj.d e;

    public zf(Application application, u3 u3Var, ej.c cVar, dj.a aVar, wa waVar) {
        this.a = u3Var;
        this.b = cVar;
        this.c = aVar;
        this.d = waVar;
        this.e = pi.a.h(application).getPreferencesStore();
    }

    public final void a() {
        u3 u3Var = this.a;
        u3Var.a.c(new File(u3Var.b));
        f.j("Wiped storage.");
    }

    public final void b() {
        cj.c cVar = f;
        cVar.f("GdprController, clearAndFlushAll");
        this.e.p();
        this.c.e();
        cVar.j("Wiped preferences.");
        wa waVar = this.d;
        ri.c cVar2 = new ri.c() { // from class: ak.xf
            @Override // ak.ri.c
            public final void a() {
                this.a.a();
            }
        };
        ri.b bVar = new ri.b() { // from class: ak.yf
            @Override // ak.ri.b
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
