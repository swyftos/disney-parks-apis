package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3037o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f29171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f29172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f29173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f29174d;

    C3037o(r rVar) {
        C3027m.c(rVar, "ticker");
        this.f29171a = rVar;
    }

    public static C3037o b(r rVar) {
        C3037o c3037o = new C3037o(rVar);
        c3037o.e();
        return c3037o;
    }

    public static C3037o c(r rVar) {
        return new C3037o(rVar);
    }

    private final long h() {
        return this.f29172b ? (this.f29171a.a() - this.f29174d) + this.f29173c : this.f29173c;
    }

    public final long a(TimeUnit timeUnit) {
        return timeUnit.convert(h(), TimeUnit.NANOSECONDS);
    }

    public final C3037o d() {
        this.f29173c = 0L;
        this.f29172b = false;
        return this;
    }

    public final C3037o e() {
        C3027m.e(!this.f29172b, "This stopwatch is already running.");
        this.f29172b = true;
        this.f29174d = this.f29171a.a();
        return this;
    }

    public final C3037o f() {
        long jA = this.f29171a.a();
        C3027m.e(this.f29172b, "This stopwatch is already stopped.");
        this.f29172b = false;
        this.f29173c += jA - this.f29174d;
        return this;
    }

    public final boolean g() {
        return this.f29172b;
    }

    public final String toString() {
        String str;
        long jH = h();
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(jH, timeUnit2) <= 0) {
            timeUnit = TimeUnit.HOURS;
            if (timeUnit.convert(jH, timeUnit2) <= 0) {
                timeUnit = TimeUnit.MINUTES;
                if (timeUnit.convert(jH, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.SECONDS;
                    if (timeUnit.convert(jH, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MILLISECONDS;
                        if (timeUnit.convert(jH, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.MICROSECONDS;
                            if (timeUnit.convert(jH, timeUnit2) <= 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(jH / timeUnit2.convert(1L, timeUnit)));
        switch (C3032n.f29164a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "h";
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        return str2 + " " + str;
    }
}
