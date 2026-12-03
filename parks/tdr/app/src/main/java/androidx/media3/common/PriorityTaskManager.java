package androidx.media3.common;

import N0.G;
import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class PriorityTaskManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f9841a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityQueue<Integer> f9842b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9843c = Integer.MIN_VALUE;

    public static class PriorityTooLowException extends IOException {
    }

    public void a(int i5) {
        synchronized (this.f9841a) {
            this.f9842b.add(Integer.valueOf(i5));
            this.f9843c = Math.max(this.f9843c, i5);
        }
    }

    public void b(int i5) {
        synchronized (this.f9841a) {
            this.f9842b.remove(Integer.valueOf(i5));
            this.f9843c = this.f9842b.isEmpty() ? Integer.MIN_VALUE : ((Integer) G.h(this.f9842b.peek())).intValue();
            this.f9841a.notifyAll();
        }
    }
}
