package androidx.media3.common;

import M0.G;
import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class PriorityTaskManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f19193a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityQueue<Integer> f19194b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19195c = Integer.MIN_VALUE;

    public static class PriorityTooLowException extends IOException {
    }

    public void a(int i10) {
        synchronized (this.f19193a) {
            this.f19194b.add(Integer.valueOf(i10));
            this.f19195c = Math.max(this.f19195c, i10);
        }
    }

    public void b(int i10) {
        synchronized (this.f19193a) {
            this.f19194b.remove(Integer.valueOf(i10));
            this.f19195c = this.f19194b.isEmpty() ? Integer.MIN_VALUE : ((Integer) G.h(this.f19194b.peek())).intValue();
            this.f19193a.notifyAll();
        }
    }
}
