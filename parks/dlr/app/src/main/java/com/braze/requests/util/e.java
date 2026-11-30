package com.braze.requests.util;

import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.braze.requests.util.e;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e {
    public int a;
    public int b;
    public final SharedPreferences c;
    public long d;
    public double e;

    public e(int i, int i2, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "storage");
        this.a = i;
        this.b = i2;
        this.c = sharedPreferences;
        this.d = sharedPreferences.getLong("last_call_at_ms", 0L);
        this.e = sharedPreferences.getFloat("current_token_count", RangesKt.coerceAtLeast(this.a, 1));
    }

    public final double a(long j) {
        return Math.min((((j - this.d) / ((double) RangesKt.coerceAtLeast(this.b, 1))) / ((double) ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT)) + this.e, RangesKt.coerceAtLeast(this.a, 1));
    }

    public final long b() {
        double dA = a(DateTimeUtils.nowInMillisecondsSystemClock());
        this.e = dA;
        this.c.edit().putFloat("current_token_count", (float) dA).apply();
        double d = this.e;
        if (d >= 1.0d) {
            return 0L;
        }
        return Math.max(0L, (long) ((((double) 1) - d) * ((double) RangesKt.coerceAtLeast(this.b, 1)) * ((double) ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT)));
    }

    public final String toString() {
        return "(capacity=" + RangesKt.coerceAtLeast(this.a, 1) + ", refillRate=" + RangesKt.coerceAtLeast(this.b, 1) + ", lastCallAt='" + DateTimeUtils.formatDateFromMillis$default(this.d, null, null, 3, null) + "', lastCallAt raw value='" + this.d + "', currentTokenCount=" + a(DateTimeUtils.nowInMillisecondsSystemClock()) + ")";
    }

    public final void a() {
        long jNowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
        double dA = a(jNowInMillisecondsSystemClock);
        this.e = dA;
        this.c.edit().putFloat("current_token_count", (float) dA).apply();
        this.d = jNowInMillisecondsSystemClock;
        this.c.edit().putLong("last_call_at_ms", jNowInMillisecondsSystemClock).apply();
        double d = this.e;
        if (d < 1.0d) {
            return;
        }
        double d2 = d - ((double) 1);
        this.e = d2;
        this.c.edit().putFloat("current_token_count", (float) d2).apply();
    }

    public static final String b(int i, int i2) {
        return "TokenBucketRateLimiter updated with new capacity: " + i + " and refill rate: " + i2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final int i, final int i2) throws NoWhenBranchMatchedException {
        if (i < 1 || i2 < 1) {
            return;
        }
        if (this.a == i && this.b == i2) {
            return;
        }
        this.a = i;
        this.b = i2;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: zf.c
            public final Object invoke() {
                return e.b(i, i2);
            }
        }, 6, (Object) null);
    }
}
