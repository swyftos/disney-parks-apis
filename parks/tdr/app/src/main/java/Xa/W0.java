package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u000bJ\u0019\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u001b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"LXa/W0;", "T", "Lcb/x;", "LCa/i;", "context", "LCa/e;", "uCont", "<init>", "(LCa/i;LCa/e;)V", "Lza/G;", "R0", "()V", "", "oldValue", "S0", "(LCa/i;Ljava/lang/Object;)V", "", "Q0", "()Z", "P0", "state", "I0", "(Ljava/lang/Object;)V", "Ljava/lang/ThreadLocal;", "Lza/q;", "e", "Ljava/lang/ThreadLocal;", "threadStateToRecover", "threadLocalIsSet", "Z", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class W0<T> extends p007cb.x<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ThreadLocal<p079za.q<Ca.i, Object>> threadStateToRecover;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public W0(Ca.i iVar, Ca.e<? super T> eVar) {
        X0 x0 = X0.a;
        super(iVar.get(x0) == null ? iVar.plus(x0) : iVar, eVar);
        this.threadStateToRecover = new ThreadLocal<>();
        if (eVar.getContext().get(Ca.f.INSTANCE) instanceof I) {
            return;
        }
        Object objI = p007cb.I.i(iVar, null);
        p007cb.I.f(iVar, objI);
        S0(iVar, objI);
    }

    private final void R0() {
        if (this.threadLocalIsSet) {
            p079za.q<Ca.i, Object> qVar = this.threadStateToRecover.get();
            if (qVar != null) {
                p007cb.I.f(qVar.a(), qVar.b());
            }
            this.threadStateToRecover.remove();
        }
    }

    @Override // p007cb.x, Xa.AbstractC0524a
    protected void I0(Object state) {
        R0();
        Object objA = B.a(state, this.uCont);
        Ca.e<T> eVar = this.uCont;
        Ca.i context = eVar.getContext();
        Object objI = p007cb.I.i(context, null);
        W0<?> w0M = objI != p007cb.I.a ? G.m(eVar, context, objI) : null;
        try {
            this.uCont.resumeWith(objA);
            p079za.G g = p079za.G.a;
        } finally {
            if (w0M == null || w0M.Q0()) {
                p007cb.I.f(context, objI);
            }
        }
    }

    @Override // p007cb.x
    public void P0() {
        R0();
    }

    public final boolean Q0() {
        boolean z = this.threadLocalIsSet && this.threadStateToRecover.get() == null;
        this.threadStateToRecover.remove();
        return !z;
    }

    public final void S0(Ca.i context, Object oldValue) {
        this.threadLocalIsSet = true;
        this.threadStateToRecover.set(p079za.w.a(context, oldValue));
    }
}
