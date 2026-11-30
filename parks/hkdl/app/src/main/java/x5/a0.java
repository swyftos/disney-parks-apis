package x5;

import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f22895a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityQueue<Integer> f22896b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22897c = Integer.MIN_VALUE;

    public static class a extends IOException {
        public a(int i6, int i7) {
            super("Priority too low [priority=" + i6 + ", highest=" + i7 + "]");
        }
    }

    public void a(int i6) {
        synchronized (this.f22895a) {
            this.f22896b.add(Integer.valueOf(i6));
            this.f22897c = Math.max(this.f22897c, i6);
        }
    }

    public void b(int i6) throws InterruptedException {
        synchronized (this.f22895a) {
            while (this.f22897c != i6) {
                try {
                    this.f22895a.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void c(int i6) throws a {
        synchronized (this.f22895a) {
            try {
                if (this.f22897c != i6) {
                    throw new a(i6, this.f22897c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(int i6) {
        synchronized (this.f22895a) {
            this.f22896b.remove(Integer.valueOf(i6));
            this.f22897c = this.f22896b.isEmpty() ? Integer.MIN_VALUE : ((Integer) t0.i(this.f22896b.peek())).intValue();
            this.f22895a.notifyAll();
        }
    }
}
