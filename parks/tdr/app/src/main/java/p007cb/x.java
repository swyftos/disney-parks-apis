package p007cb;

import Ca.i;
import Da.b;
import Xa.AbstractC0524a;
import Xa.B;
import kotlinx.coroutines.DispatchException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.e;

/* JADX INFO: compiled from: Scopes.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B\u001d\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\u000fR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0017\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcb/x;", "T", "LXa/a;", "Lkotlin/coroutines/jvm/internal/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "LCa/i;", "context", "LCa/e;", "uCont", "<init>", "(LCa/i;LCa/e;)V", "", "state", "Lza/G;", "s", "(Ljava/lang/Object;)V", "P0", "()V", "I0", "d", "LCa/e;", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "", "e0", "()Z", "isScopedCoroutine", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class x<T> extends AbstractC0524a<T> implements e {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Ca.e<T> uCont;

    /* JADX WARN: Multi-variable type inference failed */
    public x(i iVar, Ca.e<? super T> eVar) {
        super(iVar, true, true);
        this.uCont = eVar;
    }

    @Override // Xa.AbstractC0524a
    protected void I0(Object state) {
        Ca.e<T> eVar = this.uCont;
        eVar.resumeWith(B.a(state, eVar));
    }

    @Override // Xa.B0
    protected final boolean e0() {
        return true;
    }

    @Override // p032kotlin.coroutines.jvm.internal.e
    public final e getCallerFrame() {
        Ca.e<T> eVar = this.uCont;
        if (eVar instanceof e) {
            return (e) eVar;
        }
        return null;
    }

    @Override // Xa.B0
    protected void s(Object state) throws DispatchException {
        C0656h.b(b.c(this.uCont), B.a(state, this.uCont));
    }

    public void P0() {
    }
}
