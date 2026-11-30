package org.chromium.net.impl;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class s1 {
    private final AtomicInteger a = new AtomicInteger(1);
    private final Runnable b;

    public s1(Runnable runnable) {
        this.b = runnable;
    }

    public void a() {
        if (this.a.decrementAndGet() == 0) {
            this.b.run();
        }
    }

    public void b() {
        this.a.incrementAndGet();
    }
}
