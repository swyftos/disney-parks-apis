package Xa;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.CompletionHandlerException;
import p039cb.C2484g;
import p144kotlin.KotlinNothingValueException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: Xa.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006B\u001d\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'J[\u0010/\u001a\u0004\u0018\u00010\u001e\"\u0004\b\u0001\u0010(2\u0006\u0010\"\u001a\u00020)2\u0006\u0010*\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b/\u00100JK\u00102\u001a\u0004\u0018\u000101\"\u0004\b\u0001\u0010(2\u0006\u0010*\u001a\u00028\u00012\b\u0010.\u001a\u0004\u0018\u00010\u001e2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0002042\b\u0010*\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0016H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0016H\u0016¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\rH\u0001¢\u0006\u0004\b:\u0010\u000fJ\u0011\u0010;\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\b;\u0010<J!\u0010>\u001a\u00020\u00162\b\u0010=\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0010¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b@\u0010\u0013J\u0017\u0010A\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\bA\u0010BJ\u001f\u0010D\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020C2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bD\u0010EJC\u0010G\u001a\u00020\u0016\"\u0004\b\u0001\u0010(2\u001e\u0010-\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00160+2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010F\u001a\u00028\u0001¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\u00102\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u0011\u0010M\u001a\u0004\u0018\u00010\u001eH\u0001¢\u0006\u0004\bM\u0010<J\u000f\u0010N\u001a\u00020\u0016H\u0000¢\u0006\u0004\bN\u00108J\u001d\u0010Q\u001a\u00020\u00162\f\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000OH\u0016¢\u0006\u0004\bQ\u0010!J-\u0010S\u001a\u00020\u00162\u0006\u0010F\u001a\u00028\u00002\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010RH\u0016¢\u0006\u0004\bS\u0010TJC\u0010U\u001a\u00020\u0016\"\b\b\u0001\u0010(*\u00028\u00002\u0006\u0010F\u001a\u00028\u00012 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0016¢\u0006\u0004\bU\u0010VJ#\u0010X\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010W\u001a\u00020\tH\u0016¢\u0006\u0004\bX\u0010YJ)\u0010[\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00160Rj\u0002`ZH\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010]\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020CH\u0000¢\u0006\u0004\b]\u0010^JI\u0010_\u001a\u00020\u0016\"\u0004\b\u0001\u0010(2\u0006\u0010*\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2\"\b\u0002\u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0000¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u0016H\u0000¢\u0006\u0004\ba\u00108JO\u0010b\u001a\u0004\u0018\u00010\u001e\"\b\b\u0001\u0010(*\u00028\u00002\u0006\u0010F\u001a\u00028\u00012\b\u0010.\u001a\u0004\u0018\u00010\u001e2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0016¢\u0006\u0004\bb\u0010cJ\u0019\u0010e\u001a\u0004\u0018\u00010\u001e2\u0006\u0010d\u001a\u00020\u0010H\u0016¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020\u00162\u0006\u0010g\u001a\u00020\u001eH\u0016¢\u0006\u0004\bh\u0010!J\u001b\u0010j\u001a\u00020\u0016*\u00020i2\u0006\u0010F\u001a\u00028\u0000H\u0016¢\u0006\u0004\bj\u0010kJ\u001f\u0010l\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\bl\u0010mJ\u001b\u0010n\u001a\u0004\u0018\u00010\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\bn\u0010oJ\u000f\u0010q\u001a\u00020pH\u0016¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020pH\u0014¢\u0006\u0004\bs\u0010rR \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bn\u0010t\u001a\u0004\bu\u0010vR\u001a\u0010z\u001a\u00020,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bl\u0010w\u001a\u0004\bx\u0010yR\u0016\u0010|\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b{\u0010\u001dR\u0014\u0010~\u001a\u00020p8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b}\u0010rR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010<R\u0016\u0010\u0081\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\u000fR\u001f\u0010\u0084\u0001\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\r\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004R\u0015\u0010\u0088\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0087\u00018\u0002X\u0082\u0004R\u0015\u0010\u0089\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0087\u00018\u0002X\u0082\u0004¨\u0006\u008a\u0001"}, d2 = {"LXa/p;", "T", "LXa/Z;", "LXa/n;", "Lkotlin/coroutines/jvm/internal/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "LXa/a1;", "LCa/e;", "delegate", "", "resumeMode", "<init>", "(LCa/e;I)V", "", "K", "()Z", "", "cause", "u", "(Ljava/lang/Throwable;)Z", "Lcb/y;", "segment", "Lza/G;", "s", "(Lcb/y;Ljava/lang/Throwable;)V", "X", "V", "LXa/e0;", "H", "()LXa/e0;", "", "handler", "I", "(Ljava/lang/Object;)V", "state", "L", "(Ljava/lang/Object;Ljava/lang/Object;)V", "mode", "x", "(I)V", "R", "LXa/L0;", "proposedUpdate", "Lkotlin/Function3;", "LCa/i;", "onCancellation", "idempotent", "U", "(LXa/L0;Ljava/lang/Object;ILKa/q;Ljava/lang/Object;)Ljava/lang/Object;", "Lcb/B;", "W", "(Ljava/lang/Object;Ljava/lang/Object;LKa/q;)Lcb/B;", "", "n", "(Ljava/lang/Object;)Ljava/lang/Void;", "w", "()V", "G", "P", "g", "()Ljava/lang/Object;", "takenState", "b", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "t", "N", "(Ljava/lang/Throwable;)V", "LXa/m;", "q", "(LXa/m;Ljava/lang/Throwable;)V", "value", "r", "(LKa/q;Ljava/lang/Throwable;Ljava/lang/Object;)V", "LXa/y0;", "parent", "y", "(LXa/y0;)Ljava/lang/Throwable;", "A", "O", "Lza/r;", "result", "resumeWith", "Lkotlin/Function1;", "Q", "(Ljava/lang/Object;LKa/l;)V", "o", "(Ljava/lang/Object;LKa/q;)V", "index", "a", "(Lcb/y;I)V", "Lkotlinx/coroutines/CompletionHandler;", "m", "(LKa/l;)V", "J", "(LXa/m;)V", "S", "(Ljava/lang/Object;ILKa/q;)V", "v", "l", "(Ljava/lang/Object;Ljava/lang/Object;LKa/q;)Ljava/lang/Object;", "exception", "j", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "token", "p", "LXa/K;", "i", "(LXa/K;Ljava/lang/Object;)V", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "d", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "", "toString", "()Ljava/lang/String;", "M", "LCa/e;", "c", "()LCa/e;", "LCa/i;", "getContext", "()LCa/i;", "context", "z", "parentHandle", "C", "stateDebugRepresentation", "B", "h", "isCompleted", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "Lkotlinx/atomicfu/AtomicInt;", "_decisionAndIndex", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C2067p<T> extends Z<T> implements InterfaceC2063n<T>, p144kotlin.coroutines.jvm.internal.e, a1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f13434f = AtomicIntegerFieldUpdater.newUpdater(C2067p.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13435g = AtomicReferenceFieldUpdater.newUpdater(C2067p.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13436h = AtomicReferenceFieldUpdater.newUpdater(C2067p.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Ca.e<T> delegate;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Ca.i context;

    /* JADX WARN: Multi-variable type inference failed */
    public C2067p(Ca.e<? super T> eVar, int i10) {
        super(i10);
        this.delegate = eVar;
        this.context = eVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C2043d.f13401a;
    }

    private final String C() {
        Object objB = B();
        if (objB instanceof L0) {
            return "Active";
        }
        return objB instanceof C2072s ? "Cancelled" : "Completed";
    }

    private final InterfaceC2046e0 H() {
        InterfaceC2085y0 interfaceC2085y0 = (InterfaceC2085y0) getContext().get(InterfaceC2085y0.INSTANCE);
        if (interfaceC2085y0 == null) {
            return null;
        }
        InterfaceC2046e0 interfaceC2046e0J = B0.j(interfaceC2085y0, false, new C2074t(this), 1, null);
        androidx.concurrent.futures.b.a(f13436h, this, null, interfaceC2046e0J);
        return interfaceC2046e0J;
    }

    private final void I(Object handler) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13435g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C2043d) {
                if (androidx.concurrent.futures.b.a(f13435g, this, obj, handler)) {
                    return;
                }
            } else if ((obj instanceof InterfaceC2061m) || (obj instanceof p039cb.y)) {
                L(handler, obj);
            } else {
                if (obj instanceof C) {
                    C c10 = (C) obj;
                    if (!c10.c()) {
                        L(handler, obj);
                    }
                    if (obj instanceof C2072s) {
                        if (obj == null) {
                            c10 = null;
                        }
                        Throwable th = c10 != null ? c10.cause : null;
                        if (handler instanceof InterfaceC2061m) {
                            q((InterfaceC2061m) handler, th);
                            return;
                        } else {
                            C4448t.d(handler, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            s((p039cb.y) handler, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj instanceof CompletedContinuation) {
                    CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                    if (completedContinuation.cancelHandler != null) {
                        L(handler, obj);
                    }
                    if (handler instanceof p039cb.y) {
                        return;
                    }
                    C4448t.d(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    InterfaceC2061m interfaceC2061m = (InterfaceC2061m) handler;
                    if (completedContinuation.c()) {
                        q(interfaceC2061m, completedContinuation.cancelCause);
                        return;
                    } else {
                        if (androidx.concurrent.futures.b.a(f13435g, this, obj, CompletedContinuation.b(completedContinuation, null, interfaceC2061m, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (handler instanceof p039cb.y) {
                        return;
                    }
                    C4448t.d(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (androidx.concurrent.futures.b.a(f13435g, this, obj, new CompletedContinuation(obj, (InterfaceC2061m) handler, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    private final boolean K() {
        if (!C2038a0.c(this.resumeMode)) {
            return false;
        }
        Ca.e<T> eVar = this.delegate;
        C4448t.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C2484g) eVar).s();
    }

    private final void L(Object handler, Object state) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + handler + ", already has " + state).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G R(Ka.l lVar, Throwable th, Object obj, Ca.i iVar) {
        lVar.invoke(th);
        return p337za.G.f62060a;
    }

    public static /* synthetic */ void T(C2067p c2067p, Object obj, int i10, Ka.q qVar, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i11 & 4) != 0) {
            qVar = null;
        }
        c2067p.S(obj, i10, qVar);
    }

    private final <R> Object U(L0 state, R proposedUpdate, int resumeMode, Ka.q<? super Throwable, ? super R, ? super Ca.i, p337za.G> onCancellation, Object idempotent) {
        if (proposedUpdate instanceof C) {
            return proposedUpdate;
        }
        if ((C2038a0.b(resumeMode) || idempotent != null) && !(onCancellation == null && !(state instanceof InterfaceC2061m) && idempotent == null)) {
            return new CompletedContinuation(proposedUpdate, state instanceof InterfaceC2061m ? (InterfaceC2061m) state : null, onCancellation, idempotent, null, 16, null);
        }
        return proposedUpdate;
    }

    private final boolean V() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f13434f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f13434f.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
        return true;
    }

    private final <R> p039cb.B W(R proposedUpdate, Object idempotent, Ka.q<? super Throwable, ? super R, ? super Ca.i, p337za.G> onCancellation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13435g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof L0)) {
                Object obj2 = idempotent;
                if ((obj instanceof CompletedContinuation) && obj2 != null && ((CompletedContinuation) obj).idempotentResume == obj2) {
                    return C2069q.f13440a;
                }
                return null;
            }
            C2067p<T> c2067p = this;
            R r10 = proposedUpdate;
            Object obj3 = idempotent;
            Ka.q<? super Throwable, ? super R, ? super Ca.i, p337za.G> qVar = onCancellation;
            if (androidx.concurrent.futures.b.a(f13435g, c2067p, obj, c2067p.U((L0) obj, r10, this.resumeMode, qVar, obj3))) {
                c2067p.w();
                return C2069q.f13440a;
            }
            this = c2067p;
            proposedUpdate = r10;
            onCancellation = qVar;
            idempotent = obj3;
        }
    }

    private final boolean X() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f13434f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f13434f.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    private final Void n(Object proposedUpdate) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + proposedUpdate).toString());
    }

    private final void s(p039cb.y<?> segment, Throwable cause) {
        int i10 = f13434f.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            segment.s(i10, cause, getContext());
        } catch (Throwable th) {
            kotlinx.coroutines.a.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    private final boolean u(Throwable cause) {
        if (!K()) {
            return false;
        }
        Ca.e<T> eVar = this.delegate;
        C4448t.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C2484g) eVar).t(cause);
    }

    private final void w() {
        if (K()) {
            return;
        }
        v();
    }

    private final void x(int mode) {
        if (V()) {
            return;
        }
        C2038a0.a(this, mode);
    }

    private final InterfaceC2046e0 z() {
        return (InterfaceC2046e0) f13436h.get(this);
    }

    public final Object A() {
        InterfaceC2085y0 interfaceC2085y0;
        boolean zK = K();
        if (X()) {
            if (z() == null) {
                H();
            }
            if (zK) {
                O();
            }
            return Da.b.f();
        }
        if (zK) {
            O();
        }
        Object objB = B();
        if (objB instanceof C) {
            throw ((C) objB).cause;
        }
        if (!C2038a0.b(this.resumeMode) || (interfaceC2085y0 = (InterfaceC2085y0) getContext().get(InterfaceC2085y0.INSTANCE)) == null || interfaceC2085y0.a()) {
            return e(objB);
        }
        CancellationException cancellationExceptionD = interfaceC2085y0.D();
        b(objB, cancellationExceptionD);
        throw cancellationExceptionD;
    }

    public final Object B() {
        return f13435g.get(this);
    }

    public void G() {
        InterfaceC2046e0 interfaceC2046e0H = H();
        if (interfaceC2046e0H != null && h()) {
            interfaceC2046e0H.g();
            f13436h.set(this, K0.f13370a);
        }
    }

    public final void J(InterfaceC2061m handler) {
        I(handler);
    }

    protected String M() {
        return "CancellableContinuation";
    }

    public final void N(Throwable cause) {
        if (u(cause)) {
            return;
        }
        t(cause);
        w();
    }

    public final void O() {
        Throwable thV;
        Ca.e<T> eVar = this.delegate;
        C2484g c2484g = eVar instanceof C2484g ? (C2484g) eVar : null;
        if (c2484g == null || (thV = c2484g.v(this)) == null) {
            return;
        }
        v();
        t(thV);
    }

    public final boolean P() {
        Object obj = f13435g.get(this);
        if ((obj instanceof CompletedContinuation) && ((CompletedContinuation) obj).idempotentResume != null) {
            v();
            return false;
        }
        f13434f.set(this, 536870911);
        f13435g.set(this, C2043d.f13401a);
        return true;
    }

    public void Q(T value, final Ka.l<? super Throwable, p337za.G> onCancellation) {
        S(value, this.resumeMode, onCancellation != null ? new Ka.q() { // from class: Xa.o
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C2067p.R(onCancellation, (Throwable) obj, obj2, (Ca.i) obj3);
            }
        } : null);
    }

    public final <R> void S(R proposedUpdate, int resumeMode, Ka.q<? super Throwable, ? super R, ? super Ca.i, p337za.G> onCancellation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13435g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof L0)) {
                C2067p<T> c2067p = this;
                R r10 = proposedUpdate;
                Ka.q<? super Throwable, ? super R, ? super Ca.i, p337za.G> qVar = onCancellation;
                if (obj instanceof C2072s) {
                    C2072s c2072s = (C2072s) obj;
                    if (c2072s.e()) {
                        if (qVar != null) {
                            c2067p.r(qVar, c2072s.cause, r10);
                            return;
                        }
                        return;
                    }
                }
                c2067p.n(r10);
                throw new KotlinNothingValueException();
            }
            C2067p<T> c2067p2 = this;
            R r11 = proposedUpdate;
            int i10 = resumeMode;
            Ka.q<? super Throwable, ? super R, ? super Ca.i, p337za.G> qVar2 = onCancellation;
            if (androidx.concurrent.futures.b.a(f13435g, c2067p2, obj, c2067p2.U((L0) obj, r11, i10, qVar2, null))) {
                c2067p2.w();
                c2067p2.x(i10);
                return;
            } else {
                this = c2067p2;
                proposedUpdate = r11;
                resumeMode = i10;
                onCancellation = qVar2;
            }
        }
    }

    @Override // Xa.a1
    public void a(p039cb.y<?> segment, int index) {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f13434f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if ((i10 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, ((i10 >> 29) << 29) + index));
        I(segment);
    }

    @Override // Xa.Z
    public void b(Object takenState, Throwable cause) {
        Throwable th;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13435g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof L0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C) {
                return;
            }
            if (obj instanceof CompletedContinuation) {
                CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                if (completedContinuation.c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th2 = cause;
                th = th2;
                if (androidx.concurrent.futures.b.a(f13435g, this, obj, CompletedContinuation.b(completedContinuation, null, null, null, null, th2, 15, null))) {
                    completedContinuation.d(this, th);
                    return;
                }
            } else {
                th = cause;
                if (androidx.concurrent.futures.b.a(f13435g, this, obj, new CompletedContinuation(obj, null, null, null, th, 14, null))) {
                    return;
                }
            }
            cause = th;
        }
    }

    @Override // Xa.Z
    public final Ca.e<T> c() {
        return this.delegate;
    }

    @Override // Xa.Z
    public Throwable d(Object state) {
        Throwable thD = super.d(state);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Xa.Z
    public <T> T e(Object state) {
        return state instanceof CompletedContinuation ? (T) ((CompletedContinuation) state).result : state;
    }

    @Override // Xa.Z
    public Object g() {
        return B();
    }

    @Override // p144kotlin.coroutines.jvm.internal.e
    public p144kotlin.coroutines.jvm.internal.e getCallerFrame() {
        Ca.e<T> eVar = this.delegate;
        if (eVar instanceof p144kotlin.coroutines.jvm.internal.e) {
            return (p144kotlin.coroutines.jvm.internal.e) eVar;
        }
        return null;
    }

    @Override // Ca.e
    public Ca.i getContext() {
        return this.context;
    }

    @Override // Xa.InterfaceC2063n
    public boolean h() {
        return !(B() instanceof L0);
    }

    @Override // Xa.InterfaceC2063n
    public void i(K k10, T t10) {
        Ca.e<T> eVar = this.delegate;
        C2484g c2484g = eVar instanceof C2484g ? (C2484g) eVar : null;
        T(this, t10, (c2484g != null ? c2484g.dispatcher : null) == k10 ? 4 : this.resumeMode, null, 4, null);
    }

    @Override // Xa.InterfaceC2063n
    public Object j(Throwable exception) {
        return W(new C(exception, false, 2, null), null, null);
    }

    @Override // Xa.InterfaceC2063n
    public <R extends T> Object l(R value, Object idempotent, Ka.q<? super Throwable, ? super R, ? super Ca.i, p337za.G> onCancellation) {
        return W(value, idempotent, onCancellation);
    }

    @Override // Xa.InterfaceC2063n
    public void m(Ka.l<? super Throwable, p337za.G> handler) {
        r.c(this, new InterfaceC2061m.a(handler));
    }

    @Override // Xa.InterfaceC2063n
    public <R extends T> void o(R value, Ka.q<? super Throwable, ? super R, ? super Ca.i, p337za.G> onCancellation) {
        S(value, this.resumeMode, onCancellation);
    }

    @Override // Xa.InterfaceC2063n
    public void p(Object token) {
        x(this.resumeMode);
    }

    public final void q(InterfaceC2061m handler, Throwable cause) {
        try {
            handler.b(cause);
        } catch (Throwable th) {
            kotlinx.coroutines.a.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> void r(Ka.q<? super Throwable, ? super R, ? super Ca.i, p337za.G> onCancellation, Throwable cause, R value) {
        try {
            onCancellation.invoke(cause, value, getContext());
        } catch (Throwable th) {
            kotlinx.coroutines.a.a(getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th));
        }
    }

    @Override // Ca.e
    public void resumeWith(Object result) {
        T(this, D.c(result, this), this.resumeMode, null, 4, null);
    }

    public boolean t(Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13435g;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof L0)) {
                return false;
            }
        } while (!androidx.concurrent.futures.b.a(f13435g, this, obj, new C2072s(this, cause, (obj instanceof InterfaceC2061m) || (obj instanceof p039cb.y))));
        L0 l10 = (L0) obj;
        if (l10 instanceof InterfaceC2061m) {
            q((InterfaceC2061m) obj, cause);
        } else if (l10 instanceof p039cb.y) {
            s((p039cb.y) obj, cause);
        }
        w();
        x(this.resumeMode);
        return true;
    }

    public String toString() {
        return M() + '(' + P.c(this.delegate) + "){" + C() + "}@" + P.b(this);
    }

    public final void v() {
        InterfaceC2046e0 interfaceC2046e0Z = z();
        if (interfaceC2046e0Z == null) {
            return;
        }
        interfaceC2046e0Z.g();
        f13436h.set(this, K0.f13370a);
    }

    public Throwable y(InterfaceC2085y0 parent) {
        return parent.D();
    }
}
