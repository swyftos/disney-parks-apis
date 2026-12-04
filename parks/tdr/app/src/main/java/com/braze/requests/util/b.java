package com.braze.requests.util;

import android.os.SystemClock;
import com.braze.requests.util.b;
import com.braze.support.BrazeLogger;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f15069g = (int) TimeUnit.SECONDS.toMillis(45);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Na.d f15074e = Na.e.a(SystemClock.uptimeMillis());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15075f;

    public b(int i5, int i6, int i7, int i8) {
        this.f15070a = i5;
        this.f15071b = i6;
        this.f15072c = i7;
        this.f15073d = i8;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int a(final int i5) throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.a
            public final Object invoke() {
                return b.a(this.f5626a);
            }
        }, 7, (Object) null);
        Na.d dVar = this.f15074e;
        int i6 = this.f15075f * this.f15073d;
        t.f(dVar, "random");
        final int iMin = Math.min(i5, i6) + dVar.e(Math.abs(i5 - i6) + 1);
        this.f15075f = Math.max(this.f15072c, Math.min(this.f15070a, iMin));
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.b
            public final Object invoke() {
                return com.braze.requests.util.b.a(this.f5627a, i5, iMin);
            }
        }, 7, (Object) null);
        return this.f15075f;
    }

    public final String toString() {
        int i5 = this.f15070a;
        int i6 = this.f15071b;
        int i7 = this.f15072c;
        int i8 = this.f15073d;
        Na.d dVar = this.f15074e;
        int i9 = this.f15075f;
        return "ExponentialBackoffStateProvider(maxSleepDurationMs=" + i5 + ", defaultNormalFlushIntervalMs=" + i6 + ", minSleepDurationMs=" + i7 + ", scaleFactor=" + i8 + ", randomSleepDurationGenerator=" + dVar + ", lastSleepDurationMs=" + i9 + ", isBackingOff=" + (i9 != 0) + ")";
    }

    public static final String a(b bVar) {
        return "Computing new sleep delay. Previous sleep delay: " + bVar.f15075f;
    }

    public static final String a(b bVar, int i5, int i6) {
        return "New sleep duration: " + bVar.f15075f + " ms. Default sleep duration: " + i5 + " ms. Max sleep: " + bVar.f15070a + " ms. Min sleep: " + bVar.f15072c + " ms. Scale factor: " + bVar.f15073d + " randomValueBetweenSleepIntervals: " + i6;
    }
}
