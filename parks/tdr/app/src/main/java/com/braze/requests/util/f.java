package com.braze.requests.util;

import android.content.SharedPreferences;
import com.braze.requests.util.f;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f15082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f15083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f15084e;

    public f(int i5, int i6, SharedPreferences sharedPreferences) {
        t.f(sharedPreferences, "storage");
        this.f15080a = i5;
        this.f15081b = i6;
        this.f15082c = sharedPreferences;
        this.f15083d = sharedPreferences.getLong("last_call_at_ms", 0L);
        this.f15084e = sharedPreferences.getFloat("current_token_count", Pa.f.c(this.f15080a, 1));
    }

    public final double a(long j5) {
        return Math.min((((j5 - this.f15083d) / ((double) Pa.f.c(this.f15081b, 1))) / ((double) 1000)) + this.f15084e, Pa.f.c(this.f15080a, 1));
    }

    public final long b() {
        double dA = a(DateTimeUtils.nowInMillisecondsSystemClock());
        this.f15084e = dA;
        this.f15082c.edit().putFloat("current_token_count", (float) dA).apply();
        double d5 = this.f15084e;
        if (d5 >= 1.0d) {
            return 0L;
        }
        return Math.max(0L, (long) ((((double) 1) - d5) * ((double) Pa.f.c(this.f15081b, 1)) * ((double) 1000)));
    }

    public final String toString() {
        return "(capacity=" + Pa.f.c(this.f15080a, 1) + ", refillRate=" + Pa.f.c(this.f15081b, 1) + ", lastCallAt='" + DateTimeUtils.formatDateFromMillis$default(this.f15083d, null, null, 3, null) + "', lastCallAt raw value='" + this.f15083d + "', currentTokenCount=" + a(DateTimeUtils.nowInMillisecondsSystemClock()) + ")";
    }

    public final void a() {
        long jNowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
        double dA = a(jNowInMillisecondsSystemClock);
        this.f15084e = dA;
        this.f15082c.edit().putFloat("current_token_count", (float) dA).apply();
        this.f15083d = jNowInMillisecondsSystemClock;
        this.f15082c.edit().putLong("last_call_at_ms", jNowInMillisecondsSystemClock).apply();
        double d5 = this.f15084e;
        if (d5 < 1.0d) {
            return;
        }
        double d6 = d5 - ((double) 1);
        this.f15084e = d6;
        this.f15082c.edit().putFloat("current_token_count", (float) d6).apply();
    }

    public static final String b(int i5, int i6) {
        return "TokenBucketRateLimiter updated with new capacity: " + i5 + " and refill rate: " + i6;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final int i5, final int i6) throws NoWhenBranchMatchedException {
        if (i5 < 1 || i6 < 1) {
            return;
        }
        if (this.f15080a == i5 && this.f15081b == i6) {
            return;
        }
        this.f15080a = i5;
        this.f15081b = i6;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: a3.c
            public final Object invoke() {
                return f.b(i5, i6);
            }
        }, 6, (Object) null);
    }
}
