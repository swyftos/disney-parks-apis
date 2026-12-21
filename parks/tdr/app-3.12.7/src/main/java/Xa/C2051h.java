package Xa;

import p144kotlin.Metadata;

/* JADX INFO: renamed from: Xa.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventLoop.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LXa/h;", "LXa/j0;", "Ljava/lang/Thread;", "thread", "<init>", "(Ljava/lang/Thread;)V", "h", "Ljava/lang/Thread;", "l1", "()Ljava/lang/Thread;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2051h extends AbstractC2056j0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Thread thread;

    public C2051h(Thread thread) {
        this.thread = thread;
    }

    @Override // Xa.AbstractC2058k0
    /* JADX INFO: renamed from: l1, reason: from getter */
    protected Thread getThread() {
        return this.thread;
    }
}
