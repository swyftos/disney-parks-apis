package Xa;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.DispatchException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.C0655g;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH ¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8 X \u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001e¨\u0006 "}, d2 = {"LXa/X;", "T", "Leb/h;", "Lkotlinx/coroutines/SchedulerTask;", "", "resumeMode", "<init>", "(I)V", "", "j", "()Ljava/lang/Object;", "takenState", "", "cause", "Lza/G;", "b", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "state", "h", "(Ljava/lang/Object;)Ljava/lang/Object;", "f", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "run", "()V", "exception", "i", "(Ljava/lang/Throwable;)V", "c", "I", "LCa/e;", "()LCa/e;", "delegate", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class X<T> extends p013eb.h {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int resumeMode;

    public X(int i) {
        this.resumeMode = i;
    }

    public abstract Ca.e<T> c();

    public Throwable f(Object state) {
        A a = state instanceof A ? (A) state : null;
        if (a != null) {
            return a.cause;
        }
        return null;
    }

    public final void i(Throwable exception) {
        kotlinx.coroutines.a.a(c().getContext(), new M("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", exception));
    }

    public abstract Object j();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Ca.e<T> eVarC = c();
            C1346t.d(eVarC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C0655g c0655g = (C0655g) eVarC;
            Ca.e<T> eVar = c0655g.continuation;
            Object obj = c0655g.countOrElement;
            Ca.i context = eVar.getContext();
            Object objI = p007cb.I.i(context, obj);
            InterfaceC0568w0 interfaceC0568w0 = null;
            W0<?> w0M = objI != p007cb.I.a ? G.m(eVar, context, objI) : null;
            try {
                Ca.i context2 = eVar.getContext();
                Object objJ = j();
                Throwable thF = f(objJ);
                if (thF == null && Y.b(this.resumeMode)) {
                    interfaceC0568w0 = (InterfaceC0568w0) context2.get(InterfaceC0568w0.INSTANCE);
                }
                if (interfaceC0568w0 != null && !interfaceC0568w0.a()) {
                    CancellationException cancellationExceptionH = interfaceC0568w0.h();
                    b(objJ, cancellationExceptionH);
                    p079za.r.Companion companion = p079za.r.INSTANCE;
                    eVar.resumeWith(p079za.r.b(p079za.s.a(cancellationExceptionH)));
                } else if (thF != null) {
                    p079za.r.Companion companion2 = p079za.r.INSTANCE;
                    eVar.resumeWith(p079za.r.b(p079za.s.a(thF)));
                } else {
                    p079za.r.Companion companion3 = p079za.r.INSTANCE;
                    eVar.resumeWith(p079za.r.b(h(objJ)));
                }
                p079za.G g = p079za.G.a;
            } finally {
                if (w0M == null || w0M.Q0()) {
                    p007cb.I.f(context, objI);
                }
            }
        } catch (DispatchException e) {
            kotlinx.coroutines.a.a(c().getContext(), e.getCause());
        } catch (Throwable th) {
            i(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T h(Object state) {
        return state;
    }

    public void b(Object takenState, Throwable cause) {
    }
}
