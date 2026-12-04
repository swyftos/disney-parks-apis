package com.braze.events.internal.dispatchmanager;

import com.braze.models.q;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final c a(q qVar) throws NoWhenBranchMatchedException {
        if (qVar == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: J2.a
                public final Object invoke() {
                    return com.braze.events.internal.dispatchmanager.a.a();
                }
            }, 7, (Object) null);
        }
        return new c(b.FLUSH_PENDING_BRAZE_EVENTS, null, qVar, null, 10);
    }

    public static final String a() {
        return "There should be a session ID here";
    }
}
