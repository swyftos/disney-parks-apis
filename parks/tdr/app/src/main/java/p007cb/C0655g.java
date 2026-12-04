package p007cb;

import Ca.i;
import Xa.AbstractC0537g0;
import Xa.B;
import Xa.C0550n;
import Xa.I;
import Xa.InterfaceC0546l;
import Xa.N;
import Xa.S0;
import Xa.X;
import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.DispatchException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.e;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: renamed from: cb.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001e\u0010-\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b*\u0010+\u0012\u0004\b,\u0010\u0010R\u0014\u0010/\u001a\u00020\u001c8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b.\u0010+R\u001a\u00101\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0014R\u001c\u00104\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0013\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0<8\u0002X\u0082\u0004¨\u0006>"}, d2 = {"Lcb/g;", "T", "LXa/X;", "Lkotlin/coroutines/jvm/internal/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "LCa/e;", "LXa/I;", "dispatcher", "continuation", "<init>", "(LXa/I;LCa/e;)V", "", "q", "()Z", "Lza/G;", "k", "()V", "s", "LXa/n;", "l", "()LXa/n;", "LXa/l;", "", "t", "(LXa/l;)Ljava/lang/Throwable;", "cause", "r", "(Ljava/lang/Throwable;)Z", "", "j", "()Ljava/lang/Object;", "Lza/r;", "result", "resumeWith", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "d", "LXa/I;", "e", "LCa/e;", "f", "Ljava/lang/Object;", "get_state$kotlinx_coroutines_core$annotations", "_state", "g", "countOrElement", "n", "reusableCancellableContinuation", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "c", "()LCa/e;", "delegate", "LCa/i;", "getContext", "()LCa/i;", "context", "Lkotlinx/atomicfu/AtomicRef;", "_reusableCancellableContinuation", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0655g<T> extends X<T> implements e, Ca.e<T> {
    private static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(C0655g.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final I dispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Ca.e<T> continuation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Object _state;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Object countOrElement;

    /* JADX WARN: Multi-variable type inference failed */
    public C0655g(I i, Ca.e<? super T> eVar) {
        super(-1);
        this.dispatcher = i;
        this.continuation = eVar;
        this._state = C0656h.a;
        this.countOrElement = I.g(getContext());
    }

    private final C0550n<?> n() {
        Object obj = h.get(this);
        if (obj instanceof C0550n) {
            return (C0550n) obj;
        }
        return null;
    }

    @Override // p032kotlin.coroutines.jvm.internal.e
    public e getCallerFrame() {
        Ca.e<T> eVar = this.continuation;
        if (eVar instanceof e) {
            return (e) eVar;
        }
        return null;
    }

    @Override // Ca.e
    public i getContext() {
        return this.continuation.getContext();
    }

    @Override // Xa.X
    public Object j() {
        Object obj = this._state;
        this._state = C0656h.a;
        return obj;
    }

    public final void k() {
        while (h.get(this) == C0656h.b) {
        }
    }

    public final C0550n<T> l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                h.set(this, C0656h.b);
                return null;
            }
            if (obj instanceof C0550n) {
                if (b.a(h, this, obj, C0656h.b)) {
                    return (C0550n) obj;
                }
            } else if (obj != C0656h.b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final boolean q() {
        return h.get(this) != null;
    }

    public final boolean r(Throwable cause) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            B b = C0656h.b;
            if (C1346t.a(obj, b)) {
                if (b.a(h, this, b, cause)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (b.a(h, this, obj, (Object) null)) {
                    return false;
                }
            }
        }
    }

    @Override // Ca.e
    public void resumeWith(Object result) throws DispatchException {
        Object objB = B.b(result);
        if (C0656h.d(this.dispatcher, getContext())) {
            this._state = objB;
            this.resumeMode = 0;
            C0656h.c(this.dispatcher, getContext(), this);
            return;
        }
        AbstractC0537g0 abstractC0537g0B = S0.a.b();
        if (abstractC0537g0B.f1()) {
            this._state = objB;
            this.resumeMode = 0;
            abstractC0537g0B.b1(this);
            return;
        }
        abstractC0537g0B.d1(true);
        try {
            i context = getContext();
            Object objI = I.i(context, this.countOrElement);
            try {
                this.continuation.resumeWith(result);
                G g = G.a;
                I.f(context, objI);
                while (abstractC0537g0B.i1()) {
                }
            } catch (Throwable th) {
                I.f(context, objI);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                i(th2);
            } finally {
                abstractC0537g0B.Y0(true);
            }
        }
    }

    public final void s() {
        k();
        C0550n<?> c0550nN = n();
        if (c0550nN != null) {
            c0550nN.t();
        }
    }

    public final Throwable t(InterfaceC0546l<?> continuation) {
        B b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            b = C0656h.b;
            if (obj != b) {
                if (obj instanceof Throwable) {
                    if (b.a(h, this, obj, (Object) null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!b.a(h, this, b, continuation));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.dispatcher + ", " + N.c(this.continuation) + ']';
    }

    @Override // Xa.X
    public Ca.e<T> c() {
        return this;
    }
}
