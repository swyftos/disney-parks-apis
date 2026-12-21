package Ya;

import Ca.i;
import Ka.l;
import Xa.A0;
import Xa.C2042c0;
import Xa.InterfaceC2046e0;
import Xa.InterfaceC2063n;
import Xa.K0;
import Xa.V;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u000bJ#\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J%\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00103\u001a\u00020\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"LYa/d;", "LYa/e;", "LXa/V;", "Landroid/os/Handler;", "handler", "", "name", "", "invokeImmediately", "<init>", "(Landroid/os/Handler;Ljava/lang/String;Z)V", "(Landroid/os/Handler;Ljava/lang/String;)V", "LCa/i;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lza/G;", "e1", "(LCa/i;Ljava/lang/Runnable;)V", "W0", "(LCa/i;)Z", "V0", "", "timeMillis", "LXa/n;", "continuation", "y0", "(JLXa/n;)V", "LXa/e0;", "m0", "(JLjava/lang/Runnable;LCa/i;)LXa/e0;", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "Landroid/os/Handler;", "c", "Ljava/lang/String;", "d", "Z", "e", "LYa/d;", "f1", "()LYa/d;", "immediate", "kotlinx-coroutines-android"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends e implements V {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Handler handler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean invokeImmediately;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final d immediate;

    private d(Handler handler, String str, boolean z10) {
        super(null);
        this.handler = handler;
        this.name = str;
        this.invokeImmediately = z10;
        this.immediate = z10 ? this : new d(handler, str, true);
    }

    private final void e1(i context, Runnable block) {
        A0.c(context, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C2042c0.b().V0(context, block);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(d dVar, Runnable runnable) {
        dVar.handler.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h1(InterfaceC2063n interfaceC2063n, d dVar) {
        interfaceC2063n.i(dVar, G.f62060a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i1(d dVar, Runnable runnable, Throwable th) {
        dVar.handler.removeCallbacks(runnable);
        return G.f62060a;
    }

    @Override // Xa.K
    public void V0(i context, Runnable block) {
        if (this.handler.post(block)) {
            return;
        }
        e1(context, block);
    }

    @Override // Xa.K
    public boolean W0(i context) {
        return (this.invokeImmediately && C4448t.a(Looper.myLooper(), this.handler.getLooper())) ? false : true;
    }

    public boolean equals(Object other) {
        if (!(other instanceof d)) {
            return false;
        }
        d dVar = (d) other;
        return dVar.handler == this.handler && dVar.invokeImmediately == this.invokeImmediately;
    }

    @Override // Xa.H0
    /* JADX INFO: renamed from: f1, reason: from getter and merged with bridge method [inline-methods] */
    public d Z0() {
        return this.immediate;
    }

    public int hashCode() {
        return (this.invokeImmediately ? 1231 : 1237) ^ System.identityHashCode(this.handler);
    }

    @Override // Ya.e, Xa.V
    public InterfaceC2046e0 m0(long timeMillis, final Runnable block, i context) {
        if (this.handler.postDelayed(block, Pa.f.f(timeMillis, 4611686018427387903L))) {
            return new InterfaceC2046e0() { // from class: Ya.c
                @Override // Xa.InterfaceC2046e0
                public final void g() {
                    d.g1(this.f13773a, block);
                }
            };
        }
        e1(context, block);
        return K0.f13370a;
    }

    @Override // Xa.H0, Xa.K
    /* JADX INFO: renamed from: toString */
    public String getName() {
        String strA1 = a1();
        if (strA1 == null) {
            strA1 = this.name;
            if (strA1 == null) {
                strA1 = this.handler.toString();
            }
            if (this.invokeImmediately) {
                return strA1 + ".immediate";
            }
        }
        return strA1;
    }

    @Override // Xa.V
    public void y0(long timeMillis, final InterfaceC2063n<? super G> continuation) {
        final Runnable runnable = new Runnable() { // from class: Ya.a
            @Override // java.lang.Runnable
            public final void run() {
                d.h1(continuation, this);
            }
        };
        if (this.handler.postDelayed(runnable, Pa.f.f(timeMillis, 4611686018427387903L))) {
            continuation.m(new l() { // from class: Ya.b
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return d.i1(this.f13771a, runnable, (Throwable) obj);
                }
            });
        } else {
            e1(continuation.getContext(), runnable);
        }
    }

    public /* synthetic */ d(Handler handler, String str, int i10, C4440k c4440k) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public d(Handler handler, String str) {
        this(handler, str, false);
    }
}
