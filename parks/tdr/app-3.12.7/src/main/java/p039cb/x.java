package p039cb;

import Ca.i;
import Da.b;
import Xa.AbstractC2037a;
import Xa.D;
import kotlinx.coroutines.DispatchException;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.e;

/* JADX INFO: compiled from: Scopes.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B\u001d\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\u000fR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0017\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcb/x;", "T", "LXa/a;", "Lkotlin/coroutines/jvm/internal/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "LCa/i;", "context", "LCa/e;", "uCont", "<init>", "(LCa/i;LCa/e;)V", "", "state", "Lza/G;", "t", "(Ljava/lang/Object;)V", "S0", "()V", "O0", "d", "LCa/e;", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "", "h0", "()Z", "isScopedCoroutine", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class x<T> extends AbstractC2037a<T> implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Ca.e<T> uCont;

    /* JADX WARN: Multi-variable type inference failed */
    public x(i iVar, Ca.e<? super T> eVar) {
        super(iVar, true, true);
        this.uCont = eVar;
    }

    @Override // Xa.AbstractC2037a
    protected void O0(Object state) {
        Ca.e<T> eVar = this.uCont;
        eVar.resumeWith(D.a(state, eVar));
    }

    @Override // p144kotlin.coroutines.jvm.internal.e
    public final e getCallerFrame() {
        Ca.e<T> eVar = this.uCont;
        if (eVar instanceof e) {
            return (e) eVar;
        }
        return null;
    }

    @Override // Xa.D0
    protected final boolean h0() {
        return true;
    }

    @Override // Xa.D0
    protected void t(Object state) throws DispatchException {
        C2485h.b(b.c(this.uCont), D.a(state, this.uCont));
    }

    public void S0() {
    }
}
