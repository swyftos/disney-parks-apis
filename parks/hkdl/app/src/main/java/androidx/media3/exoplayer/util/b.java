package androidx.media3.exoplayer.util;

import java.util.concurrent.Executor;
import z5.m;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface b extends Executor {

    class a implements b {
        final /* synthetic */ Executor a;
        final /* synthetic */ m b;

        a(Executor executor, m mVar) {
            this.a = executor;
            this.b = mVar;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.a.execute(runnable);
        }

        @Override // androidx.media3.exoplayer.util.b
        public void release() {
            this.b.accept(this.a);
        }
    }

    static <T extends Executor> b A(T t, m<T> mVar) {
        return new a(t, mVar);
    }

    void release();
}
