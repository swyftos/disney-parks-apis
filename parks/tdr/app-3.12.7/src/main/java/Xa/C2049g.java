package Xa;

import java.util.concurrent.locks.LockSupport;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: Xa.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"LXa/g;", "T", "LXa/a;", "LCa/i;", "parentContext", "Ljava/lang/Thread;", "blockedThread", "LXa/i0;", "eventLoop", "<init>", "(LCa/i;Ljava/lang/Thread;LXa/i0;)V", "", "state", "Lza/G;", "t", "(Ljava/lang/Object;)V", "S0", "()Ljava/lang/Object;", "d", "Ljava/lang/Thread;", "e", "LXa/i0;", "", "h0", "()Z", "isScopedCoroutine", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class C2049g<T> extends AbstractC2037a<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Thread blockedThread;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final AbstractC2054i0 eventLoop;

    public C2049g(Ca.i iVar, Thread thread, AbstractC2054i0 abstractC2054i0) {
        super(iVar, true, true);
        this.blockedThread = thread;
        this.eventLoop = abstractC2054i0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T S0() throws Throwable {
        C2041c.a();
        try {
            AbstractC2054i0 abstractC2054i0 = this.eventLoop;
            if (abstractC2054i0 != null) {
                AbstractC2054i0.f1(abstractC2054i0, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    AbstractC2054i0 abstractC2054i1 = this.eventLoop;
                    long jI1 = abstractC2054i1 != null ? abstractC2054i1.i1() : Long.MAX_VALUE;
                    if (h()) {
                        AbstractC2054i0 abstractC2054i2 = this.eventLoop;
                        if (abstractC2054i2 != null) {
                            AbstractC2054i0.a1(abstractC2054i2, false, 1, null);
                        }
                        C2041c.a();
                        T t10 = (T) E0.h(Y());
                        C c10 = t10 instanceof C ? (C) t10 : null;
                        if (c10 == null) {
                            return t10;
                        }
                        throw c10.cause;
                    }
                    C2041c.a();
                    LockSupport.parkNanos(this, jI1);
                } catch (Throwable th) {
                    AbstractC2054i0 abstractC2054i3 = this.eventLoop;
                    if (abstractC2054i3 != null) {
                        AbstractC2054i0.a1(abstractC2054i3, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            w(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            C2041c.a();
            throw th2;
        }
    }

    @Override // Xa.D0
    protected boolean h0() {
        return true;
    }

    @Override // Xa.D0
    protected void t(Object state) {
        if (C4448t.a(Thread.currentThread(), this.blockedThread)) {
            return;
        }
        Thread thread = this.blockedThread;
        C2041c.a();
        LockSupport.unpark(thread);
    }
}
