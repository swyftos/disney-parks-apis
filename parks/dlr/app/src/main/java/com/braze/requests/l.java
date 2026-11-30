package com.braze.requests;

import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class l {
    public static final String b(String str) {
        return "No RequestEndpointDestination found for name: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final m a(final String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "name");
        try {
            return m.valueOf(str);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: wf.l0
                public final Object invoke() {
                    return com.braze.requests.l.b(str);
                }
            }, 4, (Object) null);
            return null;
        }
    }
}
