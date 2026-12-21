package G5;

import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: BlockingAnalyticsEventLogger.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class c implements b, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f2330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeUnit f2332c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CountDownLatch f2334e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f2333d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2335f = false;

    public c(e eVar, int i10, TimeUnit timeUnit) {
        this.f2330a = eVar;
        this.f2331b = i10;
        this.f2332c = timeUnit;
    }

    @Override // G5.a
    public void a(String str, Bundle bundle) {
        synchronized (this.f2333d) {
            try {
                F5.f.f().i("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.f2334e = new CountDownLatch(1);
                this.f2335f = false;
                this.f2330a.a(str, bundle);
                F5.f.f().i("Awaiting app exception callback from Analytics...");
                try {
                    if (this.f2334e.await(this.f2331b, this.f2332c)) {
                        this.f2335f = true;
                        F5.f.f().i("App exception callback received from Analytics listener.");
                    } else {
                        F5.f.f().k("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (InterruptedException unused) {
                    F5.f.f().d("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.f2334e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // G5.b
    public void z(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.f2334e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
