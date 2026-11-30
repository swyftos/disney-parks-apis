package com.braze.coroutine;

import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.m0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e extends AbstractCoroutineContextElement implements m0 {
    public e(m0.b bVar) {
        super(bVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleException(CoroutineContext coroutineContext, Throwable th2) throws NoWhenBranchMatchedException {
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f.a, BrazeLogger.Priority.E, th2, false, (Function0) new d(th2), 4, (Object) null);
            com.braze.events.d dVar = f.b;
            if (dVar != null) {
                dVar.b(th2, Throwable.class);
            }
        } catch (Exception unused) {
        }
    }
}
