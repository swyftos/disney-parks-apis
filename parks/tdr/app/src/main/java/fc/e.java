package fc;

import Tb.f;
import bc.h;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: RxJavaSchedulersHook.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class e {
    private static final e a = new e();

    protected e() {
    }

    public static f a() {
        return b(new h("RxComputationScheduler-"));
    }

    public static f b(ThreadFactory threadFactory) {
        if (threadFactory != null) {
            return new ac.b(threadFactory);
        }
        throw new NullPointerException("threadFactory == null");
    }

    public static f c() {
        return d(new h("RxIoScheduler-"));
    }

    public static f d(ThreadFactory threadFactory) {
        if (threadFactory != null) {
            return new ac.a(threadFactory);
        }
        throw new NullPointerException("threadFactory == null");
    }

    public static f e() {
        return f(new h("RxNewThreadScheduler-"));
    }

    public static f f(ThreadFactory threadFactory) {
        if (threadFactory != null) {
            return new ac.d(threadFactory);
        }
        throw new NullPointerException("threadFactory == null");
    }

    public static e h() {
        return a;
    }

    public f g() {
        return null;
    }

    public f i() {
        return null;
    }

    public f j() {
        return null;
    }

    public Xb.a k(Xb.a aVar) {
        return aVar;
    }
}
