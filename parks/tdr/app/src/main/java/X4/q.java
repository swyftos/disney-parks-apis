package X4;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class q<T> implements r<T> {
    private final CountDownLatch a = new CountDownLatch(1);

    /* synthetic */ q(C0772p c0772p) {
    }

    @Override // X4.InterfaceC0760d
    public final void a() {
        this.a.countDown();
    }

    @Override // X4.InterfaceC0762f
    public final void b(Exception exc) {
        this.a.countDown();
    }

    public final void c() throws InterruptedException {
        this.a.await();
    }

    public final boolean d(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.a.await(j, timeUnit);
    }

    @Override // X4.InterfaceC0763g
    public final void onSuccess(T t) {
        this.a.countDown();
    }
}
