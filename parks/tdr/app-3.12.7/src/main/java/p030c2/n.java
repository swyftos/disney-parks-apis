package p030c2;

import androidx.work.ListenableWorker;
import androidx.work.OverwritingInputMerger;

/* JADX INFO: compiled from: OneTimeWorkRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class n extends w {
    n(a aVar) {
        super(aVar.f23153b, aVar.f23154c, aVar.f23155d);
    }

    public static n e(Class<? extends ListenableWorker> cls) {
        return new a(cls).b();
    }

    /* JADX INFO: compiled from: OneTimeWorkRequest.java */
    public static final class a extends w.a<a, n> {
        public a(Class<? extends ListenableWorker> cls) {
            super(cls);
            this.f23154c.f47040d = OverwritingInputMerger.class.getName();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // c2.w.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public n c() {
            if (this.f23152a && this.f23154c.f47046j.h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new n(this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // c2.w.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a d() {
            return this;
        }
    }
}
