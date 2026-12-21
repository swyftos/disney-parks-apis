package p253t4;

import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@VisibleForTesting
final class c extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<a> f51830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f51831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final CountDownLatch f51832c = new CountDownLatch(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f51833d = false;

    public c(a aVar, long j10) {
        this.f51830a = new WeakReference<>(aVar);
        this.f51831b = j10;
        start();
    }

    private final void a() {
        a aVar = this.f51830a.get();
        if (aVar != null) {
            aVar.c();
            this.f51833d = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f51832c.await(this.f51831b, TimeUnit.MILLISECONDS)) {
                return;
            }
            a();
        } catch (InterruptedException unused) {
            a();
        }
    }
}
