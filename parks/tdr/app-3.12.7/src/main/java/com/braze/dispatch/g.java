package com.braze.dispatch;

import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.requests.o;
import com.braze.storage.s2;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g {
    public final void a(BrazeConfigurationProvider configurationProvider, final s2 sdkAuthenticationCache, o brazeRequest, String deviceId) {
        C4448t.f(configurationProvider, "configurationProvider");
        C4448t.f(sdkAuthenticationCache, "sdkAuthenticationCache");
        C4448t.f(brazeRequest, "brazeRequest");
        C4448t.f(deviceId, "deviceId");
        com.braze.requests.b bVar = (com.braze.requests.b) brazeRequest;
        bVar.f24427f = deviceId;
        bVar.f24428g = configurationProvider.getBrazeApiKey().f24275a;
        bVar.f24429h = "41.0.0";
        bVar.f24426e = Long.valueOf(DateTimeUtils.nowInSeconds());
        if (!configurationProvider.isSdkAuthenticationEnabled()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: F2.q
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.dispatch.g.a();
                }
            }, 6, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: F2.p
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.dispatch.g.a(sdkAuthenticationCache);
                }
            }, 6, (Object) null);
            bVar.f24431j = sdkAuthenticationCache.a();
        }
    }

    public static final String a(s2 s2Var) {
        return "Adding SDK Auth token to request '" + s2Var.a() + "'";
    }

    public static final String a() {
        return "SDK Auth is disabled, not adding signature to request";
    }
}
