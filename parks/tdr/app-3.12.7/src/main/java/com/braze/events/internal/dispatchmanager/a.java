package com.braze.events.internal.dispatchmanager;

import com.braze.models.q;
import com.braze.support.BrazeLogger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {
    public final c a(q qVar) {
        if (qVar == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.a
                @Override // Ka.a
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
