package com.disney.wdpro.park.helpers;

import android.app.Application;
import com.disney.wdpro.park.r0;
import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class b {
    private static final String APP_STARTUP = "Mobile_Android_app_startup_Mbox";
    private static final String PARAM_PARK = "parkApp";

    public static /* synthetic */ void a(String str) {
    }

    public static void b(Application application, r0 r0Var) {
        com.disney.wdpro.commons.n nVarC = r0Var.c();
        com.disney.wdpro.analytics.a aVarB = r0Var.b();
        aVarB.init(nVarC.j());
        HashMap map = new HashMap();
        map.put(PARAM_PARK, nVarC.h());
        aVarB.a(APP_STARTUP, "", map, new com.disney.wdpro.analytics.a.a() { // from class: com.disney.wdpro.park.helpers.a
            public final void processResponse(String str) {
                b.a(str);
            }
        });
    }
}
