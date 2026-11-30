package com.braze.triggers.managers;

import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(com.braze.triggers.events.b bVar, com.braze.triggers.actions.g gVar, long j, final long j2) throws NoWhenBranchMatchedException {
        long j3;
        Intrinsics.checkNotNullParameter(bVar, "triggerEvent");
        Intrinsics.checkNotNullParameter(gVar, com.disney.wdpro.analytics.f.KEY_TRACK_ACTION);
        if (bVar instanceof com.braze.triggers.events.h) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.a0
                public final Object invoke() {
                    return com.braze.triggers.managers.c.a();
                }
            }, 7, (Object) null);
            return true;
        }
        long jNowInSeconds = DateTimeUtils.nowInSeconds();
        com.braze.triggers.config.c cVar = gVar.b;
        final long j4 = jNowInSeconds + ((long) cVar.d);
        final int i = cVar.g;
        if (i != -1) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.b0
                public final Object invoke() {
                    return com.braze.triggers.managers.c.a(i);
                }
            }, 7, (Object) null);
            j3 = j + ((long) i);
        } else {
            j3 = j + j2;
        }
        final long j5 = j3;
        if (j4 >= j5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: fg.c0
                public final Object invoke() {
                    return com.braze.triggers.managers.c.a(j4, j5);
                }
            }, 6, (Object) null);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: fg.d0
            public final Object invoke() {
                return com.braze.triggers.managers.c.a(j2, j5, j4);
            }
        }, 6, (Object) null);
        return false;
    }

    public static final String a() {
        return "Ignoring minimum time interval between triggered actions because the trigger event is a test.";
    }

    public static final String a(int i) {
        return "Using override minimum display interval: " + i;
    }

    public static final String a(long j, long j2) {
        return "Minimum time interval requirement met for matched trigger. Action display time: " + j + " . Next viable display time: " + j2;
    }

    public static final String a(long j, long j2, long j3) {
        return "Minimum time interval requirement and triggered action override time interval requirement of " + j + " not met for matched trigger. Returning null. Next viable display time: " + j2 + ". Action display time: " + j3;
    }
}
