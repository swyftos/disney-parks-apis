package g7;

import h6.k;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface a extends Executor {

    /* JADX INFO: renamed from: g7.a$a, reason: collision with other inner class name */
    class C0207a implements a {
        final /* synthetic */ Executor a;
        final /* synthetic */ k b;

        C0207a(Executor executor, k kVar) {
            this.a = executor;
            this.b = kVar;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.a.execute(runnable);
        }

        @Override // g7.a
        public void release() {
            this.b.accept(this.a);
        }
    }

    static <T extends Executor> a o0(T t, k<T> kVar) {
        return new C0207a(t, kVar);
    }

    void release();
}
