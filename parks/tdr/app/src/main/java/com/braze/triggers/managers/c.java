package com.braze.triggers.managers;

import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.triggers.managers.c;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(com.braze.triggers.events.b bVar, com.braze.triggers.actions.g gVar, long j5, final long j6) throws NoWhenBranchMatchedException {
        long j7;
        t.f(bVar, "triggerEvent");
        t.f(gVar, "action");
        if (bVar instanceof com.braze.triggers.events.h) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.A
                public final Object invoke() {
                    return c.a();
                }
            }, 7, (Object) null);
            return true;
        }
        long jNowInSeconds = DateTimeUtils.nowInSeconds();
        com.braze.triggers.config.c cVar = gVar.f15399b;
        final long j8 = jNowInSeconds + ((long) cVar.f15426d);
        final int i5 = cVar.f15429g;
        if (i5 != -1) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.B
                public final Object invoke() {
                    return c.a(i5);
                }
            }, 7, (Object) null);
            j7 = j5 + ((long) i5);
        } else {
            j7 = j5 + j6;
        }
        final long j9 = j7;
        if (j8 >= j9) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: g3.C
                public final Object invoke() {
                    return c.a(j8, j9);
                }
            }, 6, (Object) null);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: g3.D
            public final Object invoke() {
                return c.a(j6, j9, j8);
            }
        }, 6, (Object) null);
        return false;
    }

    public static final String a() {
        return "Ignoring minimum time interval between triggered actions because the trigger event is a test.";
    }

    public static final String a(int i5) {
        return "Using override minimum display interval: " + i5;
    }

    public static final String a(long j5, long j6) {
        return "Minimum time interval requirement met for matched trigger. Action display time: " + j5 + " . Next viable display time: " + j6;
    }

    public static final String a(long j5, long j6, long j7) {
        return "Minimum time interval requirement and triggered action override time interval requirement of " + j5 + " not met for matched trigger. Returning null. Next viable display time: " + j6 + ". Action display time: " + j7;
    }
}
