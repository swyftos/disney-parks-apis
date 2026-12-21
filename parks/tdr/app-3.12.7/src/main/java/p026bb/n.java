package p026bb;

import Ca.i;
import Ca.j;
import Da.b;
import Ka.p;
import Ka.q;
import Ua.s;
import Xa.A0;
import p012ab.e;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.d;
import p144kotlin.coroutines.jvm.internal.h;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import p337za.r;

/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\u00020\u0004B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000e2\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010'R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00106\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Lbb/n;", "T", "Lab/e;", "Lkotlin/coroutines/jvm/internal/d;", "Lkotlin/coroutines/jvm/internal/e;", "collector", "LCa/i;", "collectContext", "<init>", "(Lab/e;LCa/i;)V", "LCa/e;", "Lza/G;", "uCont", "value", "", "f", "(LCa/e;Ljava/lang/Object;)Ljava/lang/Object;", "currentContext", "previousContext", "d", "(LCa/i;LCa/i;Ljava/lang/Object;)V", "Lbb/h;", "exception", "g", "(Lbb/h;Ljava/lang/Object;)V", "Ljava/lang/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "Lza/r;", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "releaseIntercepted", "()V", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "j", "Lab/e;", "k", "LCa/i;", "", "l", "I", "collectContextSize", "m", "lastEmissionContext", "n", "LCa/e;", "completion_", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "getContext", "()LCa/i;", "context", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n<T> extends d implements e<T>, p144kotlin.coroutines.jvm.internal.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final e<T> collector;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public final i collectContext;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public final int collectContextSize;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private i lastEmissionContext;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private Ca.e<? super G> completion_;

    /* JADX WARN: Multi-variable type inference failed */
    public n(e<? super T> eVar, i iVar) {
        super(k.f22883a, j.f1408a);
        this.collector = eVar;
        this.collectContext = iVar;
        this.collectContextSize = ((Number) iVar.fold(0, new p() { // from class: bb.m
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(n.e(((Integer) obj).intValue(), (i.b) obj2));
            }
        })).intValue();
    }

    private final void d(i currentContext, i previousContext, T value) {
        if (previousContext instanceof h) {
            g((h) previousContext, value);
        }
        q.b(this, currentContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(int i10, i.b bVar) {
        return i10 + 1;
    }

    private final Object f(Ca.e<? super G> uCont, T value) {
        i context = uCont.getContext();
        A0.g(context);
        i iVar = this.lastEmissionContext;
        if (iVar != context) {
            d(context, iVar, value);
            this.lastEmissionContext = context;
        }
        this.completion_ = uCont;
        q qVar = Function3.f22893a;
        e<T> eVar = this.collector;
        C4448t.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        C4448t.d(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = qVar.invoke(eVar, value, this);
        if (!C4448t.a(objInvoke, b.f())) {
            this.completion_ = null;
        }
        return objInvoke;
    }

    private final void g(h exception, Object value) {
        throw new IllegalStateException(s.j("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + exception.e + ", but then emission attempt of value '" + value + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // p012ab.e
    public Object emit(T t10, Ca.e<? super G> eVar) {
        try {
            Object objF = f(eVar, t10);
            if (objF == b.f()) {
                h.c(eVar);
            }
            return objF == b.f() ? objF : G.f62060a;
        } catch (Throwable th) {
            this.lastEmissionContext = new h(th, eVar.getContext());
            throw th;
        }
    }

    @Override // p144kotlin.coroutines.jvm.internal.a, p144kotlin.coroutines.jvm.internal.e
    public p144kotlin.coroutines.jvm.internal.e getCallerFrame() {
        Ca.e<? super G> eVar = this.completion_;
        if (eVar instanceof p144kotlin.coroutines.jvm.internal.e) {
            return (p144kotlin.coroutines.jvm.internal.e) eVar;
        }
        return null;
    }

    @Override // p144kotlin.coroutines.jvm.internal.d, Ca.e
    public i getContext() {
        i iVar = this.lastEmissionContext;
        return iVar == null ? j.f1408a : iVar;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    protected Object invokeSuspend(Object result) {
        Throwable thE = r.e(result);
        if (thE != null) {
            this.lastEmissionContext = new h(thE, getContext());
        }
        Ca.e<? super G> eVar = this.completion_;
        if (eVar != null) {
            eVar.resumeWith(result);
        }
        return b.f();
    }

    @Override // p144kotlin.coroutines.jvm.internal.d, p144kotlin.coroutines.jvm.internal.a
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
