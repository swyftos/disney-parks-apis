package ac;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: NewThreadScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class d extends Tb.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadFactory f14992b;

    public d(ThreadFactory threadFactory) {
        this.f14992b = threadFactory;
    }

    @Override // Tb.f
    public Tb.f.a a() {
        return new e(this.f14992b);
    }
}
