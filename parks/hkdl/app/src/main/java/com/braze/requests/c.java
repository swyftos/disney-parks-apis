package com.braze.requests;

import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class c {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static void a(final Object obj, Function0 function0) throws NoWhenBranchMatchedException {
        try {
            function0.invoke();
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, obj, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: rf.o
                public final Object invoke() {
                    return com.braze.requests.c.a(obj);
                }
            }, 4, (Object) null);
        }
    }

    public static final String a(Object obj) {
        return "Encountered exception while parsing server response for " + obj;
    }
}
