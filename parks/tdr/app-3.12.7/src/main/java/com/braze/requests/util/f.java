package com.braze.requests.util;

import android.content.SharedPreferences;
import com.braze.requests.util.f;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f24560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f24562e;

    public f(int i10, int i11, SharedPreferences storage) {
        C4448t.f(storage, "storage");
        this.f24558a = i10;
        this.f24559b = i11;
        this.f24560c = storage;
        this.f24561d = storage.getLong("last_call_at_ms", 0L);
        this.f24562e = storage.getFloat("current_token_count", Pa.f.c(this.f24558a, 1));
    }

    public final double a(long j10) {
        return Math.min((((j10 - this.f24561d) / ((double) Pa.f.c(this.f24559b, 1))) / ((double) 1000)) + this.f24562e, Pa.f.c(this.f24558a, 1));
    }

    public final long b() {
        double dA = a(DateTimeUtils.nowInMillisecondsSystemClock());
        this.f24562e = dA;
        this.f24560c.edit().putFloat("current_token_count", (float) dA).apply();
        double d10 = this.f24562e;
        if (d10 >= 1.0d) {
            return 0L;
        }
        return Math.max(0L, (long) ((((double) 1) - d10) * ((double) Pa.f.c(this.f24559b, 1)) * ((double) 1000)));
    }

    public final String toString() {
        return "(capacity=" + Pa.f.c(this.f24558a, 1) + ", refillRate=" + Pa.f.c(this.f24559b, 1) + ", lastCallAt='" + DateTimeUtils.formatDateFromMillis$default(this.f24561d, null, null, 3, null) + "', lastCallAt raw value='" + this.f24561d + "', currentTokenCount=" + a(DateTimeUtils.nowInMillisecondsSystemClock()) + ")";
    }

    public final void a() {
        long jNowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
        double dA = a(jNowInMillisecondsSystemClock);
        this.f24562e = dA;
        this.f24560c.edit().putFloat("current_token_count", (float) dA).apply();
        this.f24561d = jNowInMillisecondsSystemClock;
        this.f24560c.edit().putLong("last_call_at_ms", jNowInMillisecondsSystemClock).apply();
        double d10 = this.f24562e;
        if (d10 < 1.0d) {
            return;
        }
        double d11 = d10 - ((double) 1);
        this.f24562e = d11;
        this.f24560c.edit().putFloat("current_token_count", (float) d11).apply();
    }

    public static final String b(int i10, int i11) {
        return "TokenBucketRateLimiter updated with new capacity: " + i10 + " and refill rate: " + i11;
    }

    public final void a(final int i10, final int i11) {
        if (i10 < 1 || i11 < 1) {
            return;
        }
        if (this.f24558a == i10 && this.f24559b == i11) {
            return;
        }
        this.f24558a = i10;
        this.f24559b = i11;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: Z2.c
            @Override // Ka.a
            public final Object invoke() {
                return f.b(i10, i11);
            }
        }, 6, (Object) null);
    }
}
