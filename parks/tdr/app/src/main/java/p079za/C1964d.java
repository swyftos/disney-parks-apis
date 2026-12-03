package p079za;

import Ca.e;
import Ca.i;
import Ca.j;
import Da.b;
import Ka.q;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.a;
import p032kotlin.coroutines.jvm.internal.h;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.V;

/* JADX INFO: renamed from: za.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeepRecursive.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004BE\u00124\u0010\u0007\u001a0\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00028\u00012\u0006\u0010\b\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00028\u0001¢\u0006\u0004\b\u0012\u0010\u0013RH\u0010\u0016\u001a4\b\u0001\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005j\u0002`\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R \u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lza/d;", "T", "R", "Lza/c;", "LCa/e;", "Lkotlin/Function3;", "", "block", "value", "<init>", "(LKa/q;Ljava/lang/Object;)V", "Lza/r;", "result", "Lza/G;", "resumeWith", "(Ljava/lang/Object;)V", "a", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "Lkotlin/DeepRecursiveFunctionBlock;", "LKa/q;", "function", "Ljava/lang/Object;", "c", "LCa/e;", "cont", "d", "LCa/i;", "getContext", "()LCa/i;", "context", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class C1964d<T, R> extends AbstractC1963c<T, R> implements e<R> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private q<? super AbstractC1963c<?, ?>, Object, ? super e<Object>, ? extends Object> function;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Object value;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private e<Object> cont;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Object result;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1964d(q<? super AbstractC1963c<T, R>, ? super T, ? super e<? super R>, ? extends Object> block, T t) {
        super(null);
        C1346t.f(block, "block");
        this.function = block;
        this.value = t;
        C1346t.d(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.cont = this;
        this.result = C1962b.a;
    }

    @Override // p079za.AbstractC1963c
    public Object a(T t, e<? super R> eVar) {
        C1346t.d(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.cont = eVar;
        this.value = t;
        Object objF = b.f();
        if (objF == b.f()) {
            h.c(eVar);
        }
        return objF;
    }

    public final R b() {
        while (true) {
            R r = (R) this.result;
            e<Object> eVar = this.cont;
            if (eVar == null) {
                s.b(r);
                return r;
            }
            if (r.d(C1962b.a, r)) {
                try {
                    q<? super AbstractC1963c<?, ?>, Object, ? super e<Object>, ? extends Object> qVar = this.function;
                    Object obj = this.value;
                    Object objE = !(qVar instanceof a) ? b.e(qVar, this, obj, eVar) : ((q) V.f(qVar, 3)).invoke(this, obj, eVar);
                    if (objE != b.f()) {
                        eVar.resumeWith(r.b(objE));
                    }
                } catch (Throwable th) {
                    r.Companion companion = r.INSTANCE;
                    eVar.resumeWith(r.b(s.a(th)));
                }
            } else {
                this.result = C1962b.a;
                eVar.resumeWith(r);
            }
        }
    }

    @Override // Ca.e
    public i getContext() {
        return j.a;
    }

    @Override // Ca.e
    public void resumeWith(Object result) {
        this.cont = null;
        this.result = result;
    }
}
