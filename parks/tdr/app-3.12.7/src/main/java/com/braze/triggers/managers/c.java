package com.braze.triggers.managers;

import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.triggers.managers.c;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c {
    public final boolean a(com.braze.triggers.events.b triggerEvent, com.braze.triggers.actions.g action, long j10, final long j11) {
        long j12;
        C4448t.f(triggerEvent, "triggerEvent");
        C4448t.f(action, "action");
        if (triggerEvent instanceof com.braze.triggers.events.h) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.A
                @Override // Ka.a
                public final Object invoke() {
                    return c.a();
                }
            }, 7, (Object) null);
            return true;
        }
        long jNowInSeconds = DateTimeUtils.nowInSeconds();
        com.braze.triggers.config.c cVar = action.f24877b;
        final long j13 = jNowInSeconds + ((long) cVar.f24904d);
        final int i10 = cVar.f24907g;
        if (i10 != -1) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.B
                @Override // Ka.a
                public final Object invoke() {
                    return c.a(i10);
                }
            }, 7, (Object) null);
            j12 = j10 + ((long) i10);
        } else {
            j12 = j10 + j11;
        }
        final long j14 = j12;
        if (j13 >= j14) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: f3.C
                @Override // Ka.a
                public final Object invoke() {
                    return c.a(j13, j14);
                }
            }, 6, (Object) null);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: f3.D
            @Override // Ka.a
            public final Object invoke() {
                return c.a(j11, j14, j13);
            }
        }, 6, (Object) null);
        return false;
    }

    public static final String a() {
        return "Ignoring minimum time interval between triggered actions because the trigger event is a test.";
    }

    public static final String a(int i10) {
        return "Using override minimum display interval: " + i10;
    }

    public static final String a(long j10, long j11) {
        return "Minimum time interval requirement met for matched trigger. Action display time: " + j10 + " . Next viable display time: " + j11;
    }

    public static final String a(long j10, long j11, long j12) {
        return "Minimum time interval requirement and triggered action override time interval requirement of " + j10 + " not met for matched trigger. Returning null. Next viable display time: " + j11 + ". Action display time: " + j12;
    }
}
