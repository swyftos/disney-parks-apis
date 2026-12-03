package Xa;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.CompletionHandlerException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.C0655g;
import p032kotlin.KotlinNothingValueException;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Xa.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006B\u001d\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'J[\u0010\u0001\u001a\u0004\u0018\u00010\u001e\"\u0004\b\u0001\u0010(2\u0006\u0010\"\u001a\u00020)2\u0006\u0010*\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u0001\u0010/JK\u00101\u001a\u0004\u0018\u000100\"\u0004\b\u0001\u0010(2\u0006\u0010*\u001a\u00028\u00012\b\u0010.\u001a\u0004\u0018\u00010\u001e2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0002¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u0002032\b\u0010*\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0016H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0016H\u0016¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\rH\u0001¢\u0006\u0004\b9\u0010\u000fJ\u0011\u0010:\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\b:\u0010;J!\u0010=\u001a\u00020\u00162\b\u0010<\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0010¢\u0006\u0004\b=\u0010>J\u0019\u0010?\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b?\u0010\u0013J\u0017\u0010@\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b@\u0010AJ\u001f\u0010C\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020B2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bC\u0010DJC\u0010F\u001a\u00020\u0016\"\u0004\b\u0001\u0010(2\u001e\u0010-\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00160+2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010E\u001a\u00028\u0001¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\u00102\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u0011\u0010L\u001a\u0004\u0018\u00010\u001eH\u0001¢\u0006\u0004\bL\u0010;J\u000f\u0010M\u001a\u00020\u0016H\u0000¢\u0006\u0004\bM\u00107J\u001d\u0010P\u001a\u00020\u00162\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000NH\u0016¢\u0006\u0004\bP\u0010!J-\u0010R\u001a\u00020\u00162\u0006\u0010E\u001a\u00028\u00002\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010QH\u0016¢\u0006\u0004\bR\u0010SJC\u0010T\u001a\u00020\u0016\"\b\b\u0001\u0010(*\u00028\u00002\u0006\u0010E\u001a\u00028\u00012 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0016¢\u0006\u0004\bT\u0010UJ#\u0010W\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010V\u001a\u00020\tH\u0016¢\u0006\u0004\bW\u0010XJ)\u0010Z\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00160Qj\u0002`YH\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020BH\u0000¢\u0006\u0004\b\\\u0010]JI\u0010(\u001a\u00020\u0016\"\u0004\b\u0001\u0010(2\u0006\u0010*\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2\"\b\u0002\u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0000¢\u0006\u0004\b(\u0010^J\u000f\u0010_\u001a\u00020\u0016H\u0000¢\u0006\u0004\b_\u00107JO\u0010`\u001a\u0004\u0018\u00010\u001e\"\b\b\u0001\u0010(*\u00028\u00002\u0006\u0010E\u001a\u00028\u00012\b\u0010.\u001a\u0004\u0018\u00010\u001e2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u00020\u00162\u0006\u0010b\u001a\u00020\u001eH\u0016¢\u0006\u0004\bc\u0010!J\u001b\u0010e\u001a\u00020\u0016*\u00020d2\u0006\u0010E\u001a\u00028\u0000H\u0016¢\u0006\u0004\be\u0010fJ\u001f\u0010g\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\bg\u0010hJ\u001b\u0010i\u001a\u0004\u0018\u00010\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\bi\u0010jJ\u000f\u0010l\u001a\u00020kH\u0016¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u00020kH\u0014¢\u0006\u0004\bn\u0010mR \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\be\u0010o\u001a\u0004\bp\u0010qR\u001a\u0010u\u001a\u00020,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b`\u0010r\u001a\u0004\bs\u0010tR\u0016\u0010w\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\u001dR\u0014\u0010y\u001a\u00020k8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bx\u0010mR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bz\u0010;R\u0014\u0010|\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b{\u0010\u000fR\u001c\u0010\u007f\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~R\r\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0002X\u0082\u0004R\u0015\u0010\u0083\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0082\u00018\u0002X\u0082\u0004R\u0015\u0010\u0084\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0082\u00018\u0002X\u0082\u0004¨\u0006\u0085\u0001"}, d2 = {"LXa/n;", "T", "LXa/X;", "LXa/l;", "Lkotlin/coroutines/jvm/internal/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "LXa/Y0;", "LCa/e;", "delegate", "", "resumeMode", "<init>", "(LCa/e;I)V", "", "J", "()Z", "", "cause", "s", "(Ljava/lang/Throwable;)Z", "Lcb/y;", "segment", "Lza/G;", "q", "(Lcb/y;Ljava/lang/Throwable;)V", "W", "U", "LXa/c0;", "F", "()LXa/c0;", "", "handler", "G", "(Ljava/lang/Object;)V", "state", "K", "(Ljava/lang/Object;Ljava/lang/Object;)V", "mode", "v", "(I)V", "R", "LXa/J0;", "proposedUpdate", "Lkotlin/Function3;", "LCa/i;", "onCancellation", "idempotent", "(LXa/J0;Ljava/lang/Object;ILKa/q;Ljava/lang/Object;)Ljava/lang/Object;", "Lcb/B;", "V", "(Ljava/lang/Object;Ljava/lang/Object;LKa/q;)Lcb/B;", "", "l", "(Ljava/lang/Object;)Ljava/lang/Void;", "u", "()V", "E", "O", "j", "()Ljava/lang/Object;", "takenState", "b", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "r", "M", "(Ljava/lang/Throwable;)V", "LXa/k;", "n", "(LXa/k;Ljava/lang/Throwable;)V", "value", "p", "(LKa/q;Ljava/lang/Throwable;Ljava/lang/Object;)V", "LXa/w0;", "parent", "w", "(LXa/w0;)Ljava/lang/Throwable;", "y", "N", "Lza/r;", "result", "resumeWith", "Lkotlin/Function1;", "P", "(Ljava/lang/Object;LKa/l;)V", "m", "(Ljava/lang/Object;LKa/q;)V", "index", "a", "(Lcb/y;I)V", "Lkotlinx/coroutines/CompletionHandler;", "g", "(LKa/l;)V", "H", "(LXa/k;)V", "(Ljava/lang/Object;ILKa/q;)V", "t", "e", "(Ljava/lang/Object;Ljava/lang/Object;LKa/q;)Ljava/lang/Object;", "token", "o", "LXa/I;", "d", "(LXa/I;Ljava/lang/Object;)V", "h", "(Ljava/lang/Object;)Ljava/lang/Object;", "f", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "", "toString", "()Ljava/lang/String;", "L", "LCa/e;", "c", "()LCa/e;", "LCa/i;", "getContext", "()LCa/i;", "context", "x", "parentHandle", "A", "stateDebugRepresentation", "z", "I", "isCompleted", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "Lkotlinx/atomicfu/AtomicInt;", "_decisionAndIndex", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class C0550n<T> extends X<T> implements InterfaceC0546l<T>, p032kotlin.coroutines.jvm.internal.e, Y0 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(C0550n.class, "_decisionAndIndex$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(C0550n.class, Object.class, "_state$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(C0550n.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Ca.e<T> delegate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Ca.i context;

    /* JADX WARN: Multi-variable type inference failed */
    public C0550n(Ca.e<? super T> eVar, int i) {
        super(i);
        this.delegate = eVar;
        this.context = eVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0530d.a;
    }

    private final String A() {
        Object objZ = z();
        if (objZ instanceof J0) {
            return "Active";
        }
        return objZ instanceof C0556q ? "Cancelled" : "Completed";
    }

    private final InterfaceC0529c0 F() {
        InterfaceC0568w0 interfaceC0568w0 = (InterfaceC0568w0) getContext().get(InterfaceC0568w0.INSTANCE);
        if (interfaceC0568w0 == null) {
            return null;
        }
        InterfaceC0529c0 interfaceC0529c0J = C0574z0.j(interfaceC0568w0, false, new r(this), 1, null);
        androidx.concurrent.futures.b.a(h, this, (Object) null, interfaceC0529c0J);
        return interfaceC0529c0J;
    }

    private final void G(Object handler) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0530d) {
                if (androidx.concurrent.futures.b.a(g, this, obj, handler)) {
                    return;
                }
            } else if ((obj instanceof InterfaceC0544k) || (obj instanceof p007cb.y)) {
                K(handler, obj);
            } else {
                if (obj instanceof A) {
                    A a = (A) obj;
                    if (!a.c()) {
                        K(handler, obj);
                    }
                    if (obj instanceof C0556q) {
                        if (obj == null) {
                            a = null;
                        }
                        Throwable th = a != null ? a.cause : null;
                        if (handler instanceof InterfaceC0544k) {
                            n((InterfaceC0544k) handler, th);
                            return;
                        } else {
                            C1346t.d(handler, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            q((p007cb.y) handler, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj instanceof CompletedContinuation) {
                    CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                    if (completedContinuation.cancelHandler != null) {
                        K(handler, obj);
                    }
                    if (handler instanceof p007cb.y) {
                        return;
                    }
                    C1346t.d(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    InterfaceC0544k interfaceC0544k = (InterfaceC0544k) handler;
                    if (completedContinuation.c()) {
                        n(interfaceC0544k, completedContinuation.cancelCause);
                        return;
                    } else {
                        if (androidx.concurrent.futures.b.a(g, this, obj, CompletedContinuation.b(completedContinuation, null, interfaceC0544k, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (handler instanceof p007cb.y) {
                        return;
                    }
                    C1346t.d(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (androidx.concurrent.futures.b.a(g, this, obj, new CompletedContinuation(obj, (InterfaceC0544k) handler, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    private final boolean J() {
        if (!Y.c(this.resumeMode)) {
            return false;
        }
        Ca.e<T> eVar = this.delegate;
        C1346t.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C0655g) eVar).q();
    }

    private final void K(Object handler, Object state) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + handler + ", already has " + state).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Q(Ka.l lVar, Throwable th, Object obj, Ca.i iVar) {
        lVar.invoke(th);
        return p079za.G.a;
    }

    public static /* synthetic */ void S(C0550n c0550n, Object obj, int i, Ka.q qVar, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i2 & 4) != 0) {
            qVar = null;
        }
        c0550n.R(obj, i, qVar);
    }

    private final <R> Object T(J0 state, R proposedUpdate, int resumeMode, Ka.q<? super Throwable, ? super R, ? super Ca.i, p079za.G> onCancellation, Object idempotent) {
        if (proposedUpdate instanceof A) {
            return proposedUpdate;
        }
        if ((Y.b(resumeMode) || idempotent != null) && !(onCancellation == null && !(state instanceof InterfaceC0544k) && idempotent == null)) {
            return new CompletedContinuation(proposedUpdate, state instanceof InterfaceC0544k ? (InterfaceC0544k) state : null, onCancellation, idempotent, null, 16, null);
        }
        return proposedUpdate;
    }

    private final boolean U() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f.compareAndSet(this, i, 1073741824 + (536870911 & i)));
        return true;
    }

    private final <R> p007cb.B V(R proposedUpdate, Object idempotent, Ka.q<? super Throwable, ? super R, ? super Ca.i, p079za.G> onCancellation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof J0)) {
                Object obj2 = idempotent;
                if ((obj instanceof CompletedContinuation) && obj2 != null && ((CompletedContinuation) obj).idempotentResume == obj2) {
                    return C0552o.a;
                }
                return null;
            }
            C0550n<T> c0550n = this;
            R r = proposedUpdate;
            Object obj3 = idempotent;
            Ka.q<? super Throwable, ? super R, ? super Ca.i, p079za.G> qVar = onCancellation;
            if (androidx.concurrent.futures.b.a(g, c0550n, obj, c0550n.T((J0) obj, r, this.resumeMode, qVar, obj3))) {
                c0550n.u();
                return C0552o.a;
            }
            this = c0550n;
            proposedUpdate = r;
            onCancellation = qVar;
            idempotent = obj3;
        }
    }

    private final boolean W() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f.compareAndSet(this, i, 536870912 + (536870911 & i)));
        return true;
    }

    private final Void l(Object proposedUpdate) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + proposedUpdate).toString());
    }

    private final void q(p007cb.y<?> segment, Throwable cause) {
        int i = f.get(this) & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            segment.s(i, cause, getContext());
        } catch (Throwable th) {
            kotlinx.coroutines.a.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    private final boolean s(Throwable cause) {
        if (!J()) {
            return false;
        }
        Ca.e<T> eVar = this.delegate;
        C1346t.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C0655g) eVar).r(cause);
    }

    private final void u() {
        if (J()) {
            return;
        }
        t();
    }

    private final void v(int mode) {
        if (U()) {
            return;
        }
        Y.a(this, mode);
    }

    private final InterfaceC0529c0 x() {
        return (InterfaceC0529c0) h.get(this);
    }

    public void E() {
        InterfaceC0529c0 interfaceC0529c0F = F();
        if (interfaceC0529c0F != null && I()) {
            interfaceC0529c0F.g();
            h.set(this, I0.a);
        }
    }

    public final void H(InterfaceC0544k handler) {
        G(handler);
    }

    public boolean I() {
        return !(z() instanceof J0);
    }

    protected String L() {
        return "CancellableContinuation";
    }

    public final void M(Throwable cause) {
        if (s(cause)) {
            return;
        }
        r(cause);
        u();
    }

    public final void N() {
        Throwable thT;
        Ca.e<T> eVar = this.delegate;
        C0655g c0655g = eVar instanceof C0655g ? (C0655g) eVar : null;
        if (c0655g == null || (thT = c0655g.t(this)) == null) {
            return;
        }
        t();
        r(thT);
    }

    public final boolean O() {
        Object obj = g.get(this);
        if ((obj instanceof CompletedContinuation) && ((CompletedContinuation) obj).idempotentResume != null) {
            t();
            return false;
        }
        f.set(this, 536870911);
        g.set(this, C0530d.a);
        return true;
    }

    public void P(T value, final Ka.l<? super Throwable, p079za.G> onCancellation) {
        R(value, this.resumeMode, onCancellation != null ? new Ka.q() { // from class: Xa.m
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C0550n.Q(onCancellation, (Throwable) obj, obj2, (Ca.i) obj3);
            }
        } : null);
    }

    public final <R> void R(R proposedUpdate, int resumeMode, Ka.q<? super Throwable, ? super R, ? super Ca.i, p079za.G> onCancellation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof J0)) {
                C0550n<T> c0550n = this;
                R r = proposedUpdate;
                Ka.q<? super Throwable, ? super R, ? super Ca.i, p079za.G> qVar = onCancellation;
                if (obj instanceof C0556q) {
                    C0556q c0556q = (C0556q) obj;
                    if (c0556q.e()) {
                        if (qVar != null) {
                            c0550n.p(qVar, c0556q.cause, r);
                            return;
                        }
                        return;
                    }
                }
                c0550n.l(r);
                throw new KotlinNothingValueException();
            }
            C0550n<T> c0550n2 = this;
            R r2 = proposedUpdate;
            int i = resumeMode;
            Ka.q<? super Throwable, ? super R, ? super Ca.i, p079za.G> qVar2 = onCancellation;
            if (androidx.concurrent.futures.b.a(g, c0550n2, obj, c0550n2.T((J0) obj, r2, i, qVar2, null))) {
                c0550n2.u();
                c0550n2.v(i);
                return;
            } else {
                this = c0550n2;
                proposedUpdate = r2;
                resumeMode = i;
                onCancellation = qVar2;
            }
        }
    }

    @Override // Xa.Y0
    public void a(p007cb.y<?> segment, int index) {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            if ((i & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, ((i >> 29) << 29) + index));
        G(segment);
    }

    @Override // Xa.X
    public void b(Object takenState, Throwable cause) {
        Throwable th;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof J0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof A) {
                return;
            }
            if (obj instanceof CompletedContinuation) {
                CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                if (completedContinuation.c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th2 = cause;
                th = th2;
                if (androidx.concurrent.futures.b.a(g, this, obj, CompletedContinuation.b(completedContinuation, null, null, null, null, th2, 15, null))) {
                    completedContinuation.d(this, th);
                    return;
                }
            } else {
                th = cause;
                if (androidx.concurrent.futures.b.a(g, this, obj, new CompletedContinuation(obj, null, null, null, th, 14, null))) {
                    return;
                }
            }
            cause = th;
        }
    }

    @Override // Xa.X
    public final Ca.e<T> c() {
        return this.delegate;
    }

    @Override // Xa.InterfaceC0546l
    public void d(I i, T t) {
        Ca.e<T> eVar = this.delegate;
        C0655g c0655g = eVar instanceof C0655g ? (C0655g) eVar : null;
        S(this, t, (c0655g != null ? c0655g.dispatcher : null) == i ? 4 : this.resumeMode, null, 4, null);
    }

    @Override // Xa.InterfaceC0546l
    public <R extends T> Object e(R value, Object idempotent, Ka.q<? super Throwable, ? super R, ? super Ca.i, p079za.G> onCancellation) {
        return V(value, idempotent, onCancellation);
    }

    @Override // Xa.X
    public Throwable f(Object state) {
        Throwable thF = super.f(state);
        if (thF != null) {
            return thF;
        }
        return null;
    }

    @Override // Xa.InterfaceC0546l
    public void g(Ka.l<? super Throwable, p079za.G> handler) {
        C0554p.c(this, new InterfaceC0544k.a(handler));
    }

    @Override // p032kotlin.coroutines.jvm.internal.e
    public p032kotlin.coroutines.jvm.internal.e getCallerFrame() {
        Ca.e<T> eVar = this.delegate;
        if (eVar instanceof p032kotlin.coroutines.jvm.internal.e) {
            return (p032kotlin.coroutines.jvm.internal.e) eVar;
        }
        return null;
    }

    @Override // Ca.e
    public Ca.i getContext() {
        return this.context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Xa.X
    public <T> T h(Object state) {
        return state instanceof CompletedContinuation ? (T) ((CompletedContinuation) state).result : state;
    }

    @Override // Xa.X
    public Object j() {
        return z();
    }

    @Override // Xa.InterfaceC0546l
    public <R extends T> void m(R value, Ka.q<? super Throwable, ? super R, ? super Ca.i, p079za.G> onCancellation) {
        R(value, this.resumeMode, onCancellation);
    }

    public final void n(InterfaceC0544k handler, Throwable cause) {
        try {
            handler.b(cause);
        } catch (Throwable th) {
            kotlinx.coroutines.a.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    @Override // Xa.InterfaceC0546l
    public void o(Object token) {
        v(this.resumeMode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> void p(Ka.q<? super Throwable, ? super R, ? super Ca.i, p079za.G> onCancellation, Throwable cause, R value) {
        try {
            onCancellation.invoke(cause, value, getContext());
        } catch (Throwable th) {
            kotlinx.coroutines.a.a(getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th));
        }
    }

    public boolean r(Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof J0)) {
                return false;
            }
        } while (!androidx.concurrent.futures.b.a(g, this, obj, new C0556q(this, cause, (obj instanceof InterfaceC0544k) || (obj instanceof p007cb.y))));
        J0 j0 = (J0) obj;
        if (j0 instanceof InterfaceC0544k) {
            n((InterfaceC0544k) obj, cause);
        } else if (j0 instanceof p007cb.y) {
            q((p007cb.y) obj, cause);
        }
        u();
        v(this.resumeMode);
        return true;
    }

    @Override // Ca.e
    public void resumeWith(Object result) {
        S(this, B.c(result, this), this.resumeMode, null, 4, null);
    }

    public final void t() {
        InterfaceC0529c0 interfaceC0529c0X = x();
        if (interfaceC0529c0X == null) {
            return;
        }
        interfaceC0529c0X.g();
        h.set(this, I0.a);
    }

    public String toString() {
        return L() + '(' + N.c(this.delegate) + "){" + A() + "}@" + N.b(this);
    }

    public Throwable w(InterfaceC0568w0 parent) {
        return parent.h();
    }

    public final Object y() {
        InterfaceC0568w0 interfaceC0568w0;
        boolean zJ = J();
        if (W()) {
            if (x() == null) {
                F();
            }
            if (zJ) {
                N();
            }
            return Da.b.f();
        }
        if (zJ) {
            N();
        }
        Object objZ = z();
        if (objZ instanceof A) {
            throw ((A) objZ).cause;
        }
        if (!Y.b(this.resumeMode) || (interfaceC0568w0 = (InterfaceC0568w0) getContext().get(InterfaceC0568w0.INSTANCE)) == null || interfaceC0568w0.a()) {
            return h(objZ);
        }
        CancellationException cancellationExceptionH = interfaceC0568w0.h();
        b(objZ, cancellationExceptionH);
        throw cancellationExceptionH;
    }

    public final Object z() {
        return g.get(this);
    }
}
