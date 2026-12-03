package com.braze.dispatch;

import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.requests.o;
import com.braze.storage.s2;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(BrazeConfigurationProvider brazeConfigurationProvider, final s2 s2Var, o oVar, String str) throws NoWhenBranchMatchedException {
        t.f(brazeConfigurationProvider, "configurationProvider");
        t.f(s2Var, "sdkAuthenticationCache");
        t.f(oVar, "brazeRequest");
        t.f(str, "deviceId");
        com.braze.requests.b bVar = (com.braze.requests.b) oVar;
        bVar.f14949f = str;
        bVar.f14950g = brazeConfigurationProvider.getBrazeApiKey().f14797a;
        bVar.f14951h = "41.0.0";
        bVar.f14948e = Long.valueOf(DateTimeUtils.nowInSeconds());
        if (!brazeConfigurationProvider.isSdkAuthenticationEnabled()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: G2.q
                public final Object invoke() {
                    return com.braze.dispatch.g.a();
                }
            }, 6, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: G2.p
                public final Object invoke() {
                    return com.braze.dispatch.g.a(s2Var);
                }
            }, 6, (Object) null);
            bVar.f14953j = s2Var.a();
        }
    }

    public static final String a(s2 s2Var) {
        return "Adding SDK Auth token to request '" + s2Var.a() + "'";
    }

    public static final String a() {
        return "SDK Auth is disabled, not adding signature to request";
    }
}
