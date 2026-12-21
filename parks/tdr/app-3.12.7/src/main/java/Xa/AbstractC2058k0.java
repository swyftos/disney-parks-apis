package Xa;

import java.util.concurrent.locks.LockSupport;
import p144kotlin.Metadata;

/* JADX INFO: renamed from: Xa.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventLoop.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8$X¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"LXa/k0;", "LXa/i0;", "<init>", "()V", "Lza/G;", "n1", "", "now", "LXa/j0$c;", "delayedTask", "m1", "(JLXa/j0$c;)V", "Ljava/lang/Thread;", "l1", "()Ljava/lang/Thread;", "thread", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC2058k0 extends AbstractC2054i0 {
    /* JADX INFO: renamed from: l1 */
    protected abstract Thread getThread();

    protected void m1(long now, AbstractC2056j0.c delayedTask) {
        Q.f13382h.A1(now, delayedTask);
    }

    protected final void n1() {
        Thread thread = getThread();
        if (Thread.currentThread() != thread) {
            C2041c.a();
            LockSupport.unpark(thread);
        }
    }
}
