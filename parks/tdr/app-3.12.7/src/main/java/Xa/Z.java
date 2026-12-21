package Xa;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.DispatchException;
import p039cb.C2484g;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH ¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8 X \u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001e¨\u0006 "}, d2 = {"LXa/Z;", "T", "Leb/h;", "Lkotlinx/coroutines/SchedulerTask;", "", "resumeMode", "<init>", "(I)V", "", "g", "()Ljava/lang/Object;", "takenState", "", "cause", "Lza/G;", "b", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "state", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "d", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "run", "()V", "exception", "f", "(Ljava/lang/Throwable;)V", "c", "I", "LCa/e;", "()LCa/e;", "delegate", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Z<T> extends p065eb.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int resumeMode;

    public Z(int i10) {
        this.resumeMode = i10;
    }

    public abstract Ca.e<T> c();

    public Throwable d(Object state) {
        C c10 = state instanceof C ? (C) state : null;
        if (c10 != null) {
            return c10.cause;
        }
        return null;
    }

    public final void f(Throwable exception) {
        kotlinx.coroutines.a.a(c().getContext(), new O("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", exception));
    }

    public abstract Object g();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Ca.e<T> eVarC = c();
            C4448t.d(eVarC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C2484g c2484g = (C2484g) eVarC;
            Ca.e<T> eVar = c2484g.continuation;
            Object obj = c2484g.countOrElement;
            Ca.i context = eVar.getContext();
            Object objI = p039cb.I.i(context, obj);
            InterfaceC2085y0 interfaceC2085y0 = null;
            Y0<?> y0M = objI != p039cb.I.f23262a ? I.m(eVar, context, objI) : null;
            try {
                Ca.i context2 = eVar.getContext();
                Object objG = g();
                Throwable thD = d(objG);
                if (thD == null && C2038a0.b(this.resumeMode)) {
                    interfaceC2085y0 = (InterfaceC2085y0) context2.get(InterfaceC2085y0.INSTANCE);
                }
                if (interfaceC2085y0 != null && !interfaceC2085y0.a()) {
                    CancellationException cancellationExceptionD = interfaceC2085y0.D();
                    b(objG, cancellationExceptionD);
                    p337za.r.Companion companion = p337za.r.INSTANCE;
                    eVar.resumeWith(p337za.r.b(p337za.s.a(cancellationExceptionD)));
                } else if (thD != null) {
                    p337za.r.Companion companion2 = p337za.r.INSTANCE;
                    eVar.resumeWith(p337za.r.b(p337za.s.a(thD)));
                } else {
                    p337za.r.Companion companion3 = p337za.r.INSTANCE;
                    eVar.resumeWith(p337za.r.b(e(objG)));
                }
                p337za.G g10 = p337za.G.f62060a;
            } finally {
                if (y0M == null || y0M.T0()) {
                    p039cb.I.f(context, objI);
                }
            }
        } catch (DispatchException e10) {
            kotlinx.coroutines.a.a(c().getContext(), e10.getCause());
        } catch (Throwable th) {
            f(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T e(Object state) {
        return state;
    }

    public void b(Object takenState, Throwable cause) {
    }
}
