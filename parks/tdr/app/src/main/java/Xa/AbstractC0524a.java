package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: renamed from: Xa.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractCoroutine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0004¢\u0006\u0004\b\u001b\u0010\u0010J\u001b\u0010\u001e\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b\u001e\u0010\u0010J\u0019\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001f\u0010\u0010J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0011H\u0000¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0010¢\u0006\u0004\b#\u0010\u0018JG\u0010*\u001a\u00020\u000e\"\u0004\b\u0001\u0010$2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00028\u00012\"\u0010)\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00190(¢\u0006\u0004\b*\u0010+R\u001d\u00102\u001a\u00020\u00068\u0006¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u00101\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010/R\u0014\u00107\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"LXa/a;", "T", "LXa/B0;", "LXa/w0;", "LCa/e;", "LXa/J;", "LCa/i;", "parentContext", "", "initParentJob", "active", "<init>", "(LCa/i;ZZ)V", "value", "Lza/G;", "M0", "(Ljava/lang/Object;)V", "", "cause", "handled", "J0", "(Ljava/lang/Throwable;Z)V", "", "A", "()Ljava/lang/String;", "", "state", "p0", "Lza/r;", "result", "resumeWith", "I0", "exception", "Y", "(Ljava/lang/Throwable;)V", "k0", "R", "LXa/L;", "start", "receiver", "Lkotlin/Function2;", "block", "O0", "(LXa/L;Ljava/lang/Object;LKa/p;)V", "c", "LCa/i;", "getContext", "()LCa/i;", "getContext$annotations", "()V", "context", "getCoroutineContext", "coroutineContext", "a", "()Z", "isActive", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC0524a<T> extends B0 implements InterfaceC0568w0, Ca.e<T>, J {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Ca.i context;

    public AbstractC0524a(Ca.i iVar, boolean z, boolean z2) {
        super(z2);
        if (z) {
            a0((InterfaceC0568w0) iVar.get(InterfaceC0568w0.INSTANCE));
        }
        this.context = iVar.plus(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Xa.B0
    public String A() {
        return N.a(this) + " was cancelled";
    }

    protected void I0(Object state) {
        s(state);
    }

    public final <R> void O0(L start, R receiver, Ka.p<? super R, ? super Ca.e<? super T>, ? extends Object> block) {
        start.b(block, receiver, this);
    }

    @Override // Xa.B0
    public final void Y(Throwable exception) {
        kotlinx.coroutines.a.a(this.context, exception);
    }

    @Override // Xa.B0, Xa.InterfaceC0568w0
    public boolean a() {
        return super.a();
    }

    @Override // Ca.e
    public final Ca.i getContext() {
        return this.context;
    }

    @Override // Xa.J
    public Ca.i getCoroutineContext() {
        return this.context;
    }

    @Override // Xa.B0
    public String k0() {
        String strG = G.g(this.context);
        if (strG == null) {
            return super.k0();
        }
        return '\"' + strG + "\":" + super.k0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Xa.B0
    protected final void p0(Object state) {
        if (!(state instanceof A)) {
            M0(state);
        } else {
            A a = (A) state;
            J0(a.cause, a.a());
        }
    }

    @Override // Ca.e
    public final void resumeWith(Object result) {
        Object objJ0 = j0(B.b(result));
        if (objJ0 == C0.b) {
            return;
        }
        I0(objJ0);
    }

    protected void M0(T value) {
    }

    protected void J0(Throwable cause, boolean handled) {
    }
}
