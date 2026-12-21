package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2608m;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class S1 extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f29724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f29725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f29726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ U1 f29727d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    S1(U1 u10, Runnable runnable, boolean z10, String str) {
        super(runnable, null);
        this.f29727d = u10;
        C2608m.l(str);
        long andIncrement = U1.f29745l.getAndIncrement();
        this.f29724a = andIncrement;
        this.f29726c = str;
        this.f29725b = z10;
        if (andIncrement == Long.MAX_VALUE) {
            u10.f30193a.b().r().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        S1 s10 = (S1) obj;
        boolean z10 = this.f29725b;
        if (z10 != s10.f29725b) {
            return !z10 ? 1 : -1;
        }
        long j10 = this.f29724a;
        long j11 = s10.f29724a;
        if (j10 < j11) {
            return -1;
        }
        if (j10 > j11) {
            return 1;
        }
        this.f29727d.f30193a.b().t().b("Two tasks share the same index. index", Long.valueOf(this.f29724a));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        this.f29727d.f30193a.b().r().b(this.f29726c, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    S1(U1 u10, Callable callable, boolean z10, String str) {
        super(callable);
        this.f29727d = u10;
        C2608m.l("Task exception on worker thread");
        long andIncrement = U1.f29745l.getAndIncrement();
        this.f29724a = andIncrement;
        this.f29726c = "Task exception on worker thread";
        this.f29725b = z10;
        if (andIncrement == Long.MAX_VALUE) {
            u10.f30193a.b().r().a("Tasks index overflow");
        }
    }
}
