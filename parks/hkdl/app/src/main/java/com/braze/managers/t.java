package com.braze.managers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class t extends BroadcastReceiver {
    public final /* synthetic */ v a;

    public t(v vVar) {
        this.a = vVar;
    }

    public static final String a() {
        return "Session seal logic executing in broadcast";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ff.v6
            public final Object invoke() {
                return com.braze.managers.t.a();
            }
        }, 6, (Object) null);
        kotlinx.coroutines.i.d(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new s(this.a, goAsync(), null), 3, (Object) null);
    }
}
