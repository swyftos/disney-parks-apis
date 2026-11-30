package jp;

import e5.d;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class a implements d {
    private AtomicInteger callbackCount = new AtomicInteger(0);
    private transient b mCallbacks;

    public synchronized void b(d.a aVar) {
        try {
            if (this.mCallbacks == null) {
                this.mCallbacks = new b();
            }
            this.mCallbacks.a(aVar);
            this.callbackCount.incrementAndGet();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void c(int i) {
        b bVar = this.mCallbacks;
        if (bVar != null) {
            bVar.d(this, i, (Object) null);
        }
    }

    public synchronized void d(d.a aVar) {
        b bVar = this.mCallbacks;
        if (bVar != null) {
            bVar.i(aVar);
            this.callbackCount.decrementAndGet();
        }
    }
}
