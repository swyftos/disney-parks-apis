package p019d2;

import androidx.work.ListenableWorker;
import androidx.work.OverwritingInputMerger;

/* JADX INFO: compiled from: OneTimeWorkRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n extends w {
    n(a aVar) {
        super(aVar.f16941b, aVar.f16942c, aVar.f16943d);
    }

    public static n e(Class<? extends ListenableWorker> cls) {
        return new a(cls).b();
    }

    /* JADX INFO: compiled from: OneTimeWorkRequest.java */
    public static final class a extends w.a<a, n> {
        public a(Class<? extends ListenableWorker> cls) {
            super(cls);
            this.f16942c.f18078d = OverwritingInputMerger.class.getName();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // d2.w.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public n c() {
            if (this.f16940a && this.f16942c.f18084j.h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new n(this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // d2.w.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a d() {
            return this;
        }
    }
}
