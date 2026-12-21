package com.braze.requests.util;

import android.os.SystemClock;
import com.braze.support.BrazeLogger;
import java.util.concurrent.TimeUnit;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f24547g = (int) TimeUnit.SECONDS.toMillis(45);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f24551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Na.d f24552e = Na.e.a(SystemClock.uptimeMillis());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24553f;

    public b(int i10, int i11, int i12, int i13) {
        this.f24548a = i10;
        this.f24549b = i11;
        this.f24550c = i12;
        this.f24551d = i13;
    }

    public final int a(final int i10) {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Z2.a
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.requests.util.b.a(this.f14087a);
            }
        }, 7, (Object) null);
        Na.d random = this.f24552e;
        int i11 = this.f24553f * this.f24551d;
        C4448t.f(random, "random");
        final int iMin = Math.min(i10, i11) + random.e(Math.abs(i10 - i11) + 1);
        this.f24553f = Math.max(this.f24550c, Math.min(this.f24548a, iMin));
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Z2.b
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.requests.util.b.a(this.f14088a, i10, iMin);
            }
        }, 7, (Object) null);
        return this.f24553f;
    }

    public final String toString() {
        int i10 = this.f24548a;
        int i11 = this.f24549b;
        int i12 = this.f24550c;
        int i13 = this.f24551d;
        Na.d dVar = this.f24552e;
        int i14 = this.f24553f;
        return "ExponentialBackoffStateProvider(maxSleepDurationMs=" + i10 + ", defaultNormalFlushIntervalMs=" + i11 + ", minSleepDurationMs=" + i12 + ", scaleFactor=" + i13 + ", randomSleepDurationGenerator=" + dVar + ", lastSleepDurationMs=" + i14 + ", isBackingOff=" + (i14 != 0) + ")";
    }

    public static final String a(b bVar) {
        return "Computing new sleep delay. Previous sleep delay: " + bVar.f24553f;
    }

    public static final String a(b bVar, int i10, int i11) {
        return "New sleep duration: " + bVar.f24553f + " ms. Default sleep duration: " + i10 + " ms. Max sleep: " + bVar.f24548a + " ms. Min sleep: " + bVar.f24550c + " ms. Scale factor: " + bVar.f24551d + " randomValueBetweenSleepIntervals: " + i11;
    }
}
