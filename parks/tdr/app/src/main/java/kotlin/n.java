package kotlin;

import Ca.i;
import Ca.j;
import Da.b;
import Ka.p;
import Ka.q;
import Ua.s;
import Xa.C0572y0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p002ab.e;
import p032kotlin.coroutines.jvm.internal.d;
import p032kotlin.coroutines.jvm.internal.h;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.r;

/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@p032kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\u00020\u0004B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000e2\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010&R\u001e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00105\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lbb/n;", "T", "Lab/e;", "Lkotlin/coroutines/jvm/internal/d;", "Lkotlin/coroutines/jvm/internal/e;", "collector", "LCa/i;", "collectContext", "<init>", "(Lab/e;LCa/i;)V", "LCa/e;", "Lza/G;", "uCont", "value", "", "i", "(LCa/e;Ljava/lang/Object;)Ljava/lang/Object;", "currentContext", "previousContext", "f", "(LCa/i;LCa/i;Ljava/lang/Object;)V", "Lbb/h;", "exception", "j", "(Lbb/h;Ljava/lang/Object;)V", "Ljava/lang/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "Lza/r;", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "releaseIntercepted", "()V", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "Lab/e;", "k", "LCa/i;", "", "l", "I", "collectContextSize", "m", "lastEmissionContext", "n", "LCa/e;", "completion_", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "getContext", "()LCa/i;", "context", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class n<T> extends d implements e<T>, p032kotlin.coroutines.jvm.internal.e {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final e<T> collector;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final i collectContext;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final int collectContextSize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private i lastEmissionContext;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private Ca.e<? super G> completion_;

    /* JADX WARN: Multi-variable type inference failed */
    public n(e<? super T> eVar, i iVar) {
        super(k.a, j.a);
        this.collector = eVar;
        this.collectContext = iVar;
        this.collectContextSize = ((Number) iVar.fold(0, new p() { // from class: bb.m
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(n.h(((Integer) obj).intValue(), (i.b) obj2));
            }
        })).intValue();
    }

    private final void f(i currentContext, i previousContext, T value) {
        if (previousContext instanceof h) {
            j((h) previousContext, value);
        }
        q.b(this, currentContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h(int i, i.b bVar) {
        return i + 1;
    }

    private final Object i(Ca.e<? super G> uCont, T value) {
        i context = uCont.getContext();
        C0572y0.g(context);
        i iVar = this.lastEmissionContext;
        if (iVar != context) {
            f(context, iVar, value);
            this.lastEmissionContext = context;
        }
        this.completion_ = uCont;
        q qVar = Function3.a;
        e<T> eVar = this.collector;
        C1346t.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        C1346t.d(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = qVar.invoke(eVar, value, this);
        if (!C1346t.a(objInvoke, b.f())) {
            this.completion_ = null;
        }
        return objInvoke;
    }

    private final void j(h exception, Object value) {
        throw new IllegalStateException(s.j("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + exception.e + ", but then emission attempt of value '" + value + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // p002ab.e
    public Object emit(T t, Ca.e<? super G> eVar) {
        try {
            Object objI = i(eVar, t);
            if (objI == b.f()) {
                h.c(eVar);
            }
            return objI == b.f() ? objI : G.a;
        } catch (Throwable th) {
            this.lastEmissionContext = new h(th, eVar.getContext());
            throw th;
        }
    }

    @Override // p032kotlin.coroutines.jvm.internal.a, p032kotlin.coroutines.jvm.internal.e
    public p032kotlin.coroutines.jvm.internal.e getCallerFrame() {
        Ca.e<? super G> eVar = this.completion_;
        if (eVar instanceof p032kotlin.coroutines.jvm.internal.e) {
            return (p032kotlin.coroutines.jvm.internal.e) eVar;
        }
        return null;
    }

    @Override // p032kotlin.coroutines.jvm.internal.d, Ca.e
    public i getContext() {
        i iVar = this.lastEmissionContext;
        return iVar == null ? j.a : iVar;
    }

    @Override // p032kotlin.coroutines.jvm.internal.a
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // p032kotlin.coroutines.jvm.internal.a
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

    @Override // p032kotlin.coroutines.jvm.internal.d, p032kotlin.coroutines.jvm.internal.a
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
