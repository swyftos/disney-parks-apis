package Xa;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u000bJ\u0019\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u001b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"LXa/Y0;", "T", "Lcb/x;", "LCa/i;", "context", "LCa/e;", "uCont", "<init>", "(LCa/i;LCa/e;)V", "Lza/G;", "U0", "()V", "", "oldValue", "V0", "(LCa/i;Ljava/lang/Object;)V", "", "T0", "()Z", "S0", "state", "O0", "(Ljava/lang/Object;)V", "Ljava/lang/ThreadLocal;", "Lza/q;", "e", "Ljava/lang/ThreadLocal;", "threadStateToRecover", "threadLocalIsSet", "Z", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Y0<T> extends p039cb.x<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ThreadLocal<p337za.q<Ca.i, Object>> threadStateToRecover;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public Y0(Ca.i iVar, Ca.e<? super T> eVar) {
        Z0 z10 = Z0.f13393a;
        super(iVar.get(z10) == null ? iVar.plus(z10) : iVar, eVar);
        this.threadStateToRecover = new ThreadLocal<>();
        if (eVar.getContext().get(Ca.f.INSTANCE) instanceof K) {
            return;
        }
        Object objI = p039cb.I.i(iVar, null);
        p039cb.I.f(iVar, objI);
        V0(iVar, objI);
    }

    private final void U0() {
        if (this.threadLocalIsSet) {
            p337za.q<Ca.i, Object> qVar = this.threadStateToRecover.get();
            if (qVar != null) {
                p039cb.I.f(qVar.a(), qVar.b());
            }
            this.threadStateToRecover.remove();
        }
    }

    @Override // p039cb.x, Xa.AbstractC2037a
    protected void O0(Object state) {
        U0();
        Object objA = D.a(state, this.uCont);
        Ca.e<T> eVar = this.uCont;
        Ca.i context = eVar.getContext();
        Object objI = p039cb.I.i(context, null);
        Y0<?> y0M = objI != p039cb.I.f23262a ? I.m(eVar, context, objI) : null;
        try {
            this.uCont.resumeWith(objA);
            p337za.G g10 = p337za.G.f62060a;
        } finally {
            if (y0M == null || y0M.T0()) {
                p039cb.I.f(context, objI);
            }
        }
    }

    @Override // p039cb.x
    public void S0() {
        U0();
    }

    public final boolean T0() {
        boolean z10 = this.threadLocalIsSet && this.threadStateToRecover.get() == null;
        this.threadStateToRecover.remove();
        return !z10;
    }

    public final void V0(Ca.i context, Object oldValue) {
        this.threadLocalIsSet = true;
        this.threadStateToRecover.set(p337za.w.a(context, oldValue));
    }
}
