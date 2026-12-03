package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C0819m;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class S1 extends FutureTask implements Comparable {
    private final long a;
    final boolean b;
    private final String c;
    final /* synthetic */ U1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    S1(U1 u1, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.d = u1;
        C0819m.l(str);
        long andIncrement = U1.l.getAndIncrement();
        this.a = andIncrement;
        this.c = str;
        this.b = z;
        if (andIncrement == Long.MAX_VALUE) {
            u1.a.b().r().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        S1 s1 = (S1) obj;
        boolean z = this.b;
        if (z != s1.b) {
            return !z ? 1 : -1;
        }
        long j = this.a;
        long j2 = s1.a;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.d.a.b().t().b("Two tasks share the same index. index", Long.valueOf(this.a));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        this.d.a.b().r().b(this.c, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    S1(U1 u1, Callable callable, boolean z, String str) {
        super(callable);
        this.d = u1;
        C0819m.l("Task exception on worker thread");
        long andIncrement = U1.l.getAndIncrement();
        this.a = andIncrement;
        this.c = "Task exception on worker thread";
        this.b = z;
        if (andIncrement == Long.MAX_VALUE) {
            u1.a.b().r().a("Tasks index overflow");
        }
    }
}
