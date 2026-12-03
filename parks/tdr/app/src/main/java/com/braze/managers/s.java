package com.braze.managers;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.b3;
import com.braze.storage.e2;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.events.d f14717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b3 f14718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e2 f14719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14720d;

    public s(Context context, com.braze.events.d dVar, b3 b3Var) {
        kotlin.jvm.internal.t.f(context, "applicationContext");
        kotlin.jvm.internal.t.f(dVar, "eventPublisher");
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        this.f14717a = dVar;
        this.f14718b = b3Var;
        this.f14719c = new e2(context);
    }

    public static final String c() {
        return "Publishing new messaging session event.";
    }

    public static final String d() {
        return "Messaging session not started.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a() throws NoWhenBranchMatchedException {
        final long jR = this.f14718b.r();
        if (jR != -1 && !this.f14720d) {
            Long l5 = this.f14719c.readLong(DataStoreKey.MESSAGING_SESSION_END_TIMESTAMP, -1L);
            final long jLongValue = l5 != null ? l5.longValue() : -1L;
            final long jNowInSeconds = DateTimeUtils.nowInSeconds();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.i3
                public final Object invoke() {
                    return com.braze.managers.s.a(jR, jNowInSeconds, jLongValue);
                }
            }, 7, (Object) null);
            if (jLongValue + jR < jNowInSeconds) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b() throws NoWhenBranchMatchedException {
        if (!a()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.h3
                public final Object invoke() {
                    return com.braze.managers.s.d();
                }
            }, 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.g3
            public final Object invoke() {
                return com.braze.managers.s.c();
            }
        }, 7, (Object) null);
        this.f14717a.b(com.braze.events.internal.n.f14480a, com.braze.events.internal.n.class);
        this.f14720d = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e() throws NoWhenBranchMatchedException {
        final long jNowInSeconds = DateTimeUtils.nowInSeconds();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.f3
            public final Object invoke() {
                return com.braze.managers.s.a(jNowInSeconds);
            }
        }, 7, (Object) null);
        this.f14719c.writeData(DataStoreKey.MESSAGING_SESSION_END_TIMESTAMP, Long.valueOf(jNowInSeconds));
        this.f14720d = false;
    }

    public static final String a(long j5, long j6, long j7) {
        return "Messaging session timeout: " + j5 + ", current diff: " + (j6 - j7);
    }

    public static final String a(long j5) {
        return "Messaging session stopped. Adding new messaging session timestamp: " + j5;
    }
}
