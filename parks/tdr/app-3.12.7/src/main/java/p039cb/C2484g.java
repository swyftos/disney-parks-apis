package p039cb;

import Ca.i;
import Xa.AbstractC2054i0;
import Xa.C2067p;
import Xa.D;
import Xa.InterfaceC2063n;
import Xa.K;
import Xa.P;
import Xa.U0;
import Xa.Z;
import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.DispatchException;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.e;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: renamed from: cb.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001e\u0010-\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b*\u0010+\u0012\u0004\b,\u0010\u0010R\u0014\u0010.\u001a\u00020\u001c8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010+R\u001a\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0014R\u001c\u00103\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b8\u00109R\u0013\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0;8\u0002X\u0082\u0004¨\u0006="}, d2 = {"Lcb/g;", "T", "LXa/Z;", "Lkotlin/coroutines/jvm/internal/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "LCa/e;", "LXa/K;", "dispatcher", "continuation", "<init>", "(LXa/K;LCa/e;)V", "", "s", "()Z", "Lza/G;", "k", "()V", "u", "LXa/p;", "n", "()LXa/p;", "LXa/n;", "", "v", "(LXa/n;)Ljava/lang/Throwable;", "cause", "t", "(Ljava/lang/Throwable;)Z", "", "g", "()Ljava/lang/Object;", "Lza/r;", "result", "resumeWith", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "d", "LXa/K;", "e", "LCa/e;", "f", "Ljava/lang/Object;", "get_state$kotlinx_coroutines_core$annotations", "_state", "countOrElement", "q", "reusableCancellableContinuation", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "c", "()LCa/e;", "delegate", "LCa/i;", "getContext", "()LCa/i;", "context", "Lkotlinx/atomicfu/AtomicRef;", "_reusableCancellableContinuation", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2484g<T> extends Z<T> implements e, Ca.e<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f23277h = AtomicReferenceFieldUpdater.newUpdater(C2484g.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final K dispatcher;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final Ca.e<T> continuation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Object _state;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final Object countOrElement;

    /* JADX WARN: Multi-variable type inference failed */
    public C2484g(K k10, Ca.e<? super T> eVar) {
        super(-1);
        this.dispatcher = k10;
        this.continuation = eVar;
        this._state = C2485h.f23282a;
        this.countOrElement = I.g(getContext());
    }

    private final C2067p<?> q() {
        Object obj = f23277h.get(this);
        if (obj instanceof C2067p) {
            return (C2067p) obj;
        }
        return null;
    }

    @Override // Xa.Z
    public Object g() {
        Object obj = this._state;
        this._state = C2485h.f23282a;
        return obj;
    }

    @Override // p144kotlin.coroutines.jvm.internal.e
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

    public final void k() {
        while (f23277h.get(this) == C2485h.f23283b) {
        }
    }

    public final C2067p<T> n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23277h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f23277h.set(this, C2485h.f23283b);
                return null;
            }
            if (obj instanceof C2067p) {
                if (b.a(f23277h, this, obj, C2485h.f23283b)) {
                    return (C2067p) obj;
                }
            } else if (obj != C2485h.f23283b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    @Override // Ca.e
    public void resumeWith(Object result) throws DispatchException {
        Object objB = D.b(result);
        if (C2485h.d(this.dispatcher, getContext())) {
            this._state = objB;
            this.resumeMode = 0;
            C2485h.c(this.dispatcher, getContext(), this);
            return;
        }
        AbstractC2054i0 abstractC2054i0B = U0.f13386a.b();
        if (abstractC2054i0B.g1()) {
            this._state = objB;
            this.resumeMode = 0;
            abstractC2054i0B.c1(this);
            return;
        }
        abstractC2054i0B.e1(true);
        try {
            i context = getContext();
            Object objI = I.i(context, this.countOrElement);
            try {
                this.continuation.resumeWith(result);
                G g10 = G.f62060a;
                I.f(context, objI);
                while (abstractC2054i0B.j1()) {
                }
            } catch (Throwable th) {
                I.f(context, objI);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                f(th2);
            } finally {
                abstractC2054i0B.Z0(true);
            }
        }
    }

    public final boolean s() {
        return f23277h.get(this) != null;
    }

    public final boolean t(Throwable cause) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23277h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            B b10 = C2485h.f23283b;
            if (C4448t.a(obj, b10)) {
                if (b.a(f23277h, this, b10, cause)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (b.a(f23277h, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.dispatcher + ", " + P.c(this.continuation) + ']';
    }

    public final void u() {
        k();
        C2067p<?> c2067pQ = q();
        if (c2067pQ != null) {
            c2067pQ.v();
        }
    }

    public final Throwable v(InterfaceC2063n<?> continuation) {
        B b10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23277h;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            b10 = C2485h.f23283b;
            if (obj != b10) {
                if (obj instanceof Throwable) {
                    if (b.a(f23277h, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!b.a(f23277h, this, b10, continuation));
        return null;
    }

    @Override // Xa.Z
    public Ca.e<T> c() {
        return this;
    }
}
