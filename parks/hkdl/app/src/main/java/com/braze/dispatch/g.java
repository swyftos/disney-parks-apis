package com.braze.dispatch;

import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.requests.n;
import com.braze.storage.h1;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class g {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(BrazeConfigurationProvider brazeConfigurationProvider, final h1 h1Var, n nVar, String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter(h1Var, "sdkAuthenticationCache");
        Intrinsics.checkNotNullParameter(nVar, "brazeRequest");
        Intrinsics.checkNotNullParameter(str, "deviceId");
        com.braze.requests.b bVar = (com.braze.requests.b) nVar;
        bVar.e = str;
        bVar.f = brazeConfigurationProvider.getBrazeApiKey().a;
        bVar.g = "40.0.2";
        bVar.d = Long.valueOf(DateTimeUtils.nowInSeconds());
        if (!brazeConfigurationProvider.isSdkAuthenticationEnabled()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: af.t
                public final Object invoke() {
                    return com.braze.dispatch.g.a();
                }
            }, 6, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: af.s
                public final Object invoke() {
                    return com.braze.dispatch.g.a(h1Var);
                }
            }, 6, (Object) null);
            bVar.i = h1Var.a();
        }
    }

    public static final String a(h1 h1Var) {
        return "Adding SDK Auth token to request '" + h1Var.a() + "'";
    }

    public static final String a() {
        return "SDK Auth is disabled, not adding signature to request";
    }
}
