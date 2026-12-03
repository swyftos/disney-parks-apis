package Ya;

import Ca.i;
import Ka.l;
import Xa.C0525a0;
import Xa.C0572y0;
import Xa.I0;
import Xa.InterfaceC0529c0;
import Xa.InterfaceC0546l;
import Xa.T;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u000bJ#\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J%\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00103\u001a\u00020\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"LYa/d;", "LYa/e;", "LXa/T;", "Landroid/os/Handler;", "handler", "", "name", "", "invokeImmediately", "<init>", "(Landroid/os/Handler;Ljava/lang/String;Z)V", "(Landroid/os/Handler;Ljava/lang/String;)V", "LCa/i;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lza/G;", "d1", "(LCa/i;Ljava/lang/Runnable;)V", "V0", "(LCa/i;)Z", "U0", "", "timeMillis", "LXa/l;", "continuation", "w0", "(JLXa/l;)V", "LXa/c0;", "j0", "(JLjava/lang/Runnable;LCa/i;)LXa/c0;", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "Landroid/os/Handler;", "c", "Ljava/lang/String;", "d", "Z", "e", "LYa/d;", "e1", "()LYa/d;", "immediate", "kotlinx-coroutines-android"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class d extends e implements T {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Handler handler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean invokeImmediately;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final d immediate;

    private d(Handler handler, String str, boolean z) {
        super(null);
        this.handler = handler;
        this.name = str;
        this.invokeImmediately = z;
        this.immediate = z ? this : new d(handler, str, true);
    }

    private final void d1(i context, Runnable block) {
        C0572y0.c(context, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C0525a0.b().U0(context, block);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f1(d dVar, Runnable runnable) {
        dVar.handler.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(InterfaceC0546l interfaceC0546l, d dVar) {
        interfaceC0546l.d(dVar, G.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h1(d dVar, Runnable runnable, Throwable th) {
        dVar.handler.removeCallbacks(runnable);
        return G.a;
    }

    @Override // Xa.I
    public void U0(i context, Runnable block) {
        if (this.handler.post(block)) {
            return;
        }
        d1(context, block);
    }

    @Override // Xa.I
    public boolean V0(i context) {
        return (this.invokeImmediately && C1346t.a(Looper.myLooper(), this.handler.getLooper())) ? false : true;
    }

    @Override // Xa.F0
    /* JADX INFO: renamed from: e1, reason: from getter and merged with bridge method [inline-methods] */
    public d Y0() {
        return this.immediate;
    }

    public boolean equals(Object other) {
        if (!(other instanceof d)) {
            return false;
        }
        d dVar = (d) other;
        return dVar.handler == this.handler && dVar.invokeImmediately == this.invokeImmediately;
    }

    public int hashCode() {
        return (this.invokeImmediately ? 1231 : 1237) ^ System.identityHashCode(this.handler);
    }

    @Override // Ya.e, Xa.T
    public InterfaceC0529c0 j0(long timeMillis, final Runnable block, i context) {
        if (this.handler.postDelayed(block, Pa.f.f(timeMillis, 4611686018427387903L))) {
            return new InterfaceC0529c0() { // from class: Ya.c
                @Override // Xa.InterfaceC0529c0
                public final void g() {
                    d.f1(this.a, block);
                }
            };
        }
        d1(context, block);
        return I0.a;
    }

    @Override // Xa.F0, Xa.I
    /* JADX INFO: renamed from: toString */
    public String getName() {
        String strZ0 = Z0();
        if (strZ0 == null) {
            strZ0 = this.name;
            if (strZ0 == null) {
                strZ0 = this.handler.toString();
            }
            if (this.invokeImmediately) {
                return strZ0 + ".immediate";
            }
        }
        return strZ0;
    }

    @Override // Xa.T
    public void w0(long timeMillis, final InterfaceC0546l<? super G> continuation) {
        final Runnable runnable = new Runnable() { // from class: Ya.a
            @Override // java.lang.Runnable
            public final void run() {
                d.g1(continuation, this);
            }
        };
        if (this.handler.postDelayed(runnable, Pa.f.f(timeMillis, 4611686018427387903L))) {
            continuation.g(new l() { // from class: Ya.b
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return d.h1(this.a, runnable, (Throwable) obj);
                }
            });
        } else {
            d1(continuation.getContext(), runnable);
        }
    }

    public /* synthetic */ d(Handler handler, String str, int i, C1338k c1338k) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public d(Handler handler, String str) {
        this(handler, str, false);
    }
}
