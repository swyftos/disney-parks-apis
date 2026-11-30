package e20;

import android.app.Application;
import java.util.HashMap;
import w00.o0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public abstract class b {
    public static /* synthetic */ void a(String str) {
    }

    public static void b(Application application, o0 o0Var) {
        com.disney.wdpro.commons.n nVarC = o0Var.c();
        qm.a aVarB = o0Var.b();
        aVarB.a(nVarC.j());
        HashMap map = new HashMap();
        map.put("parkApp", nVarC.h());
        aVarB.b("Mobile_Android_app_startup_Mbox", "", map, new qm.a.a() { // from class: e20.a
            public final void a(String str) {
                b.a(str);
            }
        });
    }
}
