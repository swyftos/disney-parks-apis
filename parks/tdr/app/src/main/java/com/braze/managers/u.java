package com.braze.managers;

import Xa.L;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class u extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f14726a;

    public u(w wVar) {
        this.f14726a = wVar;
    }

    public static final String a() {
        return "Session seal logic executing in broadcast";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(intent, "intent");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.k3
            public final Object invoke() {
                return com.braze.managers.u.a();
            }
        }, 6, (Object) null);
        Xa.g.d(BrazeCoroutineScope.INSTANCE, (Ca.i) null, (L) null, new t(this.f14726a, goAsync(), null), 3, (Object) null);
    }
}
