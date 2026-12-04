package com.braze.requests;

import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m {
    public static final String b(String str) {
        return "No RequestEndpointDestination found for name: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final n a(final String str) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(str, "name");
        try {
            return n.valueOf(str);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: X2.M
                public final Object invoke() {
                    return com.braze.requests.m.b(str);
                }
            }, 4, (Object) null);
            return null;
        }
    }
}
