package fc;

import Tb.f;
import bc.h;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: RxJavaSchedulersHook.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e f33445a = new e();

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
        return f33445a;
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
