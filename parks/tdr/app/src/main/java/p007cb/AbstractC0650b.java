package p007cb;

import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.AbstractC0650b;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: cb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u0004\u0018\u00018\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0019\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u001b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000eR\u0013\u0010\u0003\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0014R\u0014\u0010\u001e\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000eR\u0013\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001f8\u0002X\u0082\u0004R\u0013\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001f8\u0002X\u0082\u0004¨\u0006\""}, d2 = {"Lcb/b;", "N", "", "prev", "<init>", "(Lcb/b;)V", "value", "", "o", "(Lcb/b;)Z", "Lza/G;", "c", "()V", "m", "()Z", "n", "g", "()Ljava/lang/Object;", "nextOrClosed", "d", "()Lcb/b;", "aliveSegmentLeft", "e", "aliveSegmentRight", "f", "next", "l", "isTail", "h", "k", "isRemoved", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC0650b<N extends AbstractC0650b<N>> {
    private static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(AbstractC0650b.class, Object.class, "_next$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(AbstractC0650b.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC0650b(N n) {
        this._prev$volatile = n;
    }

    private final N d() {
        N n = (N) h();
        while (n != null && n.k()) {
            n = (N) b.get(n);
        }
        return n;
    }

    private final N e() {
        AbstractC0650b abstractC0650bF;
        N n = (N) f();
        C1346t.c(n);
        while (n.k() && (abstractC0650bF = n.f()) != null) {
            n = (N) abstractC0650bF;
        }
        return n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object g() {
        return a.get(this);
    }

    public final void c() {
        b.set(this, null);
    }

    public final N f() {
        Object objG = g();
        if (objG == C0649a.a) {
            return null;
        }
        return (N) objG;
    }

    public final N h() {
        return (N) b.get(this);
    }

    public abstract boolean k();

    public final boolean l() {
        return f() == null;
    }

    public final boolean m() {
        return b.a(a, this, (Object) null, C0649a.a);
    }

    public final void n() {
        Object obj;
        if (l()) {
            return;
        }
        while (true) {
            AbstractC0650b abstractC0650bD = d();
            AbstractC0650b abstractC0650bE = e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            do {
                obj = atomicReferenceFieldUpdater.get(abstractC0650bE);
            } while (!b.a(atomicReferenceFieldUpdater, abstractC0650bE, obj, ((AbstractC0650b) obj) == null ? null : abstractC0650bD));
            if (abstractC0650bD != null) {
                a.set(abstractC0650bD, abstractC0650bE);
            }
            if (!abstractC0650bE.k() || abstractC0650bE.l()) {
                if (abstractC0650bD == null || !abstractC0650bD.k()) {
                    return;
                }
            }
        }
    }

    public final boolean o(N value) {
        return b.a(a, this, (Object) null, value);
    }
}
