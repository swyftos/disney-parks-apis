package com.braze.managers;

import Xa.C2057k;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.support.BrazeLogger;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class u extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f24204a;

    public u(w wVar) {
        this.f24204a = wVar;
    }

    public static final String a() {
        return "Session seal logic executing in broadcast";
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C4448t.f(context, "context");
        C4448t.f(intent, "intent");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.k3
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.u.a();
            }
        }, 6, (Object) null);
        C2057k.d(BrazeCoroutineScope.INSTANCE, null, null, new t(this.f24204a, goAsync(), null), 3, null);
    }
}
