package I5;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: OnDemandCounter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f2797a = new AtomicInteger();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f2798b = new AtomicInteger();

    public void a() {
        this.f2798b.getAndIncrement();
    }

    public void b() {
        this.f2797a.getAndIncrement();
    }

    public void c() {
        this.f2798b.set(0);
    }
}
