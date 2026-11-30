package ak;

import android.app.Application;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class p5 {
    public static final cj.c a = new cj.c("SingletonProvider");

    public static void a(Context context, androidx.view.e0 e0Var, zi.a aVar) {
        if (wj.c.c() != null) {
            return;
        }
        Application application = (Application) context.getApplicationContext();
        if (wj.c.c() == null) {
            synchronized (uh.j.class) {
                try {
                    if (wj.c.c() == null) {
                        wj.b bVarJ = wj.b.j(application);
                        cj.c cVar = a;
                        cVar.f("Initializing the Runtime...");
                        wj.c cVarD = wj.c.d(application);
                        cVar.k("Contentsquare SDK 4.40.0 starting in app: " + application.getPackageName());
                        oe oeVarL = bVarJ.l();
                        oeVarL.e = cVarD.e();
                        oeVarL.a();
                        cVarD.a().f(aVar);
                        s4.a();
                        cVar.f("CsRuntimeModule SDK singleton is now initialized.");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
        new zj.b(new zj.a.C0343a(application), e0Var);
    }
}
