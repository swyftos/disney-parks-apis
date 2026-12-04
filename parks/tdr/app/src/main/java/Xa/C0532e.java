package Xa;

import java.util.concurrent.locks.LockSupport;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Xa.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"LXa/e;", "T", "LXa/a;", "LCa/i;", "parentContext", "Ljava/lang/Thread;", "blockedThread", "LXa/g0;", "eventLoop", "<init>", "(LCa/i;Ljava/lang/Thread;LXa/g0;)V", "", "state", "Lza/G;", "s", "(Ljava/lang/Object;)V", "P0", "()Ljava/lang/Object;", "d", "Ljava/lang/Thread;", "e", "LXa/g0;", "", "e0", "()Z", "isScopedCoroutine", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class C0532e<T> extends AbstractC0524a<T> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Thread blockedThread;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final AbstractC0537g0 eventLoop;

    public C0532e(Ca.i iVar, Thread thread, AbstractC0537g0 abstractC0537g0) {
        super(iVar, true, true);
        this.blockedThread = thread;
        this.eventLoop = abstractC0537g0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T P0() throws Throwable {
        C0528c.a();
        try {
            AbstractC0537g0 abstractC0537g0 = this.eventLoop;
            if (abstractC0537g0 != null) {
                AbstractC0537g0.e1(abstractC0537g0, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    AbstractC0537g0 abstractC0537g1 = this.eventLoop;
                    long jH1 = abstractC0537g1 != null ? abstractC0537g1.h1() : Long.MAX_VALUE;
                    if (b0()) {
                        AbstractC0537g0 abstractC0537g2 = this.eventLoop;
                        if (abstractC0537g2 != null) {
                            AbstractC0537g0.Z0(abstractC0537g2, false, 1, null);
                        }
                        C0528c.a();
                        T t = (T) C0.h(S());
                        A a = t instanceof A ? (A) t : null;
                        if (a == null) {
                            return t;
                        }
                        throw a.cause;
                    }
                    C0528c.a();
                    LockSupport.parkNanos(this, jH1);
                } catch (Throwable th) {
                    AbstractC0537g0 abstractC0537g3 = this.eventLoop;
                    if (abstractC0537g3 != null) {
                        AbstractC0537g0.Z0(abstractC0537g3, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            v(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            C0528c.a();
            throw th2;
        }
    }

    @Override // Xa.B0
    protected boolean e0() {
        return true;
    }

    @Override // Xa.B0
    protected void s(Object state) {
        if (C1346t.a(Thread.currentThread(), this.blockedThread)) {
            return;
        }
        Thread thread = this.blockedThread;
        C0528c.a();
        LockSupport.unpark(thread);
    }
}
