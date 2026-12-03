package com.braze.coroutine;

import Ca.i;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e extends Ca.a implements CoroutineExceptionHandler {
    public e(CoroutineExceptionHandler.a aVar) {
        super(aVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleException(i iVar, Throwable th) throws NoWhenBranchMatchedException {
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f.f14328a, BrazeLogger.Priority.E, th, false, (Ka.a) new d(th), 4, (Object) null);
            com.braze.events.d dVar = f.f14329b;
            if (dVar != null) {
                dVar.b(th, Throwable.class);
            }
        } catch (Exception unused) {
        }
    }
}
