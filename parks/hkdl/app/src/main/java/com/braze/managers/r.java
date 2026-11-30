package com.braze.managers;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.storage.p1;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class r {
    public final com.braze.events.d a;
    public final p1 b;
    public final SharedPreferences c;
    public boolean d;

    public r(Context context, com.braze.events.d dVar, p1 p1Var) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(dVar, "eventPublisher");
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        this.a = dVar;
        this.b = p1Var;
        this.c = context.getSharedPreferences("com.appboy.storage.sessions.messaging_session", 0);
    }

    public static final String c() {
        return "Publishing new messaging session event.";
    }

    public static final String d() {
        return "Messaging session not started.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a() throws NoWhenBranchMatchedException {
        final long jR = this.b.r();
        if (jR != -1 && !this.d) {
            final long j = this.c.getLong("messaging_session_timestamp", -1L);
            final long jNowInSeconds = DateTimeUtils.nowInSeconds();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.t6
                public final Object invoke() {
                    return com.braze.managers.r.a(jR, jNowInSeconds, j);
                }
            }, 7, (Object) null);
            if (j + jR < jNowInSeconds) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b() throws NoWhenBranchMatchedException {
        if (!a()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.r6
                public final Object invoke() {
                    return com.braze.managers.r.d();
                }
            }, 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.q6
            public final Object invoke() {
                return com.braze.managers.r.c();
            }
        }, 7, (Object) null);
        this.a.b(com.braze.events.internal.n.a, com.braze.events.internal.n.class);
        this.d = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e() throws NoWhenBranchMatchedException {
        final long jNowInSeconds = DateTimeUtils.nowInSeconds();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.s6
            public final Object invoke() {
                return com.braze.managers.r.a(jNowInSeconds);
            }
        }, 7, (Object) null);
        this.c.edit().putLong("messaging_session_timestamp", jNowInSeconds).apply();
        this.d = false;
    }

    public static final String a(long j, long j2, long j3) {
        return "Messaging session timeout: " + j + ", current diff: " + (j2 - j3);
    }

    public static final String a(long j) {
        return "Messaging session stopped. Adding new messaging session timestamp: " + j;
    }
}
