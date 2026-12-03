package X4;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class J {
    private final Object a = new Object();
    private Queue b;
    private boolean c;

    J() {
    }

    public final void a(I i) {
        synchronized (this.a) {
            try {
                if (this.b == null) {
                    this.b = new ArrayDeque();
                }
                this.b.add(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(AbstractC0766j abstractC0766j) {
        I i;
        synchronized (this.a) {
            if (this.b != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.a) {
                        try {
                            i = (I) this.b.poll();
                            if (i == null) {
                                this.c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    i.d(abstractC0766j);
                }
            }
        }
    }
}
