package yj;

import android.app.Application;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class p5 {
    public static final aj.c a = new aj.c("SingletonProvider");

    public static void a(Context context, androidx.lifecycle.e0 e0Var, xi.a aVar) {
        if (uj.c.c() != null) {
            return;
        }
        Application application = (Application) context.getApplicationContext();
        if (uj.c.c() == null) {
            synchronized (sh.j.class) {
                try {
                    if (uj.c.c() == null) {
                        uj.b bVarJ = uj.b.j(application);
                        aj.c cVar = a;
                        cVar.f("Initializing the Runtime...");
                        uj.c cVarD = uj.c.d(application);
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
        new xj.b(new xj.a.C0307a(application), e0Var);
    }
}
