package p019d2;

import androidx.work.ListenableWorker;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: PeriodicWorkRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q extends w {
    q(a aVar) {
        super(aVar.f16941b, aVar.f16942c, aVar.f16943d);
    }

    /* JADX INFO: compiled from: PeriodicWorkRequest.java */
    public static final class a extends w.a<a, q> {
        public a(Class<? extends ListenableWorker> cls, long j5, TimeUnit timeUnit) {
            super(cls);
            this.f16942c.e(timeUnit.toMillis(j5));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // d2.w.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public q c() {
            if (this.f16940a && this.f16942c.f18084j.h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            if (this.f16942c.f18091q) {
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
            }
            return new q(this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // d2.w.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a d() {
            return this;
        }
    }
}
