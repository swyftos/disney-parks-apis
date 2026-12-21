package W4;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class p<T> implements q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f12693a = new CountDownLatch(1);

    /* synthetic */ p(C2007o c2007o) {
    }

    @Override // W4.InterfaceC1996d
    public final void a() {
        this.f12693a.countDown();
    }

    @Override // W4.InterfaceC1998f
    public final void b(Exception exc) {
        this.f12693a.countDown();
    }

    public final void c() throws InterruptedException {
        this.f12693a.await();
    }

    public final boolean d(long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.f12693a.await(j10, timeUnit);
    }

    @Override // W4.InterfaceC1999g
    public final void onSuccess(T t10) {
        this.f12693a.countDown();
    }
}
