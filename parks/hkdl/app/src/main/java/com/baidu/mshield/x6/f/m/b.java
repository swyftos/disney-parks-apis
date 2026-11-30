package com.baidu.mshield.x6.f.m;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b implements ThreadFactory {
    public static final AtomicInteger a = new AtomicInteger(1);
    public final AtomicInteger b;
    public String c;
    public int d;

    public b() {
        this(5);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.c + this.b.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        int i = this.d;
        if (i != 5) {
            thread.setPriority(i);
            return thread;
        }
        thread.setPriority(5);
        return thread;
    }

    public b(int i) {
        this.b = new AtomicInteger(1);
        this.c = "fin-" + a.getAndIncrement() + "-thread-";
        this.d = i;
    }
}
