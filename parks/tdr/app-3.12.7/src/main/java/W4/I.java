package W4;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f12674a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f12675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12676c;

    I() {
    }

    public final void a(H h10) {
        synchronized (this.f12674a) {
            try {
                if (this.f12675b == null) {
                    this.f12675b = new ArrayDeque();
                }
                this.f12675b.add(h10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(AbstractC2002j abstractC2002j) {
        H h10;
        synchronized (this.f12674a) {
            if (this.f12675b != null && !this.f12676c) {
                this.f12676c = true;
                while (true) {
                    synchronized (this.f12674a) {
                        try {
                            h10 = (H) this.f12675b.poll();
                            if (h10 == null) {
                                this.f12676c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    h10.d(abstractC2002j);
                }
            }
        }
    }
}
