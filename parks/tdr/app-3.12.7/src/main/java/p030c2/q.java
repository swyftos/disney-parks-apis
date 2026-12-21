package p030c2;

import androidx.work.ListenableWorker;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: PeriodicWorkRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class q extends w {
    q(a aVar) {
        super(aVar.f23153b, aVar.f23154c, aVar.f23155d);
    }

    /* JADX INFO: compiled from: PeriodicWorkRequest.java */
    public static final class a extends w.a<a, q> {
        public a(Class<? extends ListenableWorker> cls, long j10, TimeUnit timeUnit) {
            super(cls);
            this.f23154c.e(timeUnit.toMillis(j10));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // c2.w.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public q c() {
            if (this.f23152a && this.f23154c.f47046j.h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            if (this.f23154c.f47053q) {
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
            }
            return new q(this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // c2.w.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a d() {
            return this;
        }
    }
}
