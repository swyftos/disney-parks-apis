package Xa;

import java.util.concurrent.CancellationException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1344q;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: Xa.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0016\u001a\u00020\u000f*\u00020\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0018\u001a\u00020\u000f*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001a\u001a\u00020\u000f*\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LXa/w0;", "", "invokeImmediately", "LXa/A0;", "handler", "LXa/c0;", "i", "(LXa/w0;ZLXa/A0;)LXa/c0;", "parent", "LXa/y;", "a", "(LXa/w0;)LXa/y;", "handle", "f", "(LXa/w0;LXa/c0;)LXa/c0;", "Lza/G;", "e", "(LXa/w0;LCa/e;)Ljava/lang/Object;", "LCa/i;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "c", "(LCa/i;Ljava/util/concurrent/CancellationException;)V", "h", "(LXa/w0;)V", "g", "(LCa/i;)V", "kotlinx-coroutines-core"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48, xs = "kotlinx/coroutines/JobKt")
public final /* synthetic */ class C0574z0 {

    /* JADX INFO: renamed from: Xa.z0$a */
    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    /* synthetic */ class a extends C1344q implements Ka.l<Throwable, p079za.G> {
        a(Object obj) {
            super(1, obj, A0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        public final void a(Throwable th) {
            ((A0) this.receiver).x(th);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ p079za.G invoke(Throwable th) {
            a(th);
            return p079za.G.a;
        }
    }

    public static final InterfaceC0571y a(InterfaceC0568w0 interfaceC0568w0) {
        return new C0570x0(interfaceC0568w0);
    }

    public static /* synthetic */ InterfaceC0571y b(InterfaceC0568w0 interfaceC0568w0, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC0568w0 = null;
        }
        return C0572y0.a(interfaceC0568w0);
    }

    public static final void c(Ca.i iVar, CancellationException cancellationException) {
        InterfaceC0568w0 interfaceC0568w0 = (InterfaceC0568w0) iVar.get(InterfaceC0568w0.INSTANCE);
        if (interfaceC0568w0 != null) {
            interfaceC0568w0.c(cancellationException);
        }
    }

    public static /* synthetic */ void d(Ca.i iVar, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        C0572y0.c(iVar, cancellationException);
    }

    public static final Object e(InterfaceC0568w0 interfaceC0568w0, Ca.e<? super p079za.G> eVar) {
        InterfaceC0568w0.a.a(interfaceC0568w0, null, 1, null);
        Object objF0 = interfaceC0568w0.F0(eVar);
        return objF0 == Da.b.f() ? objF0 : p079za.G.a;
    }

    public static final InterfaceC0529c0 f(InterfaceC0568w0 interfaceC0568w0, InterfaceC0529c0 interfaceC0529c0) {
        return j(interfaceC0568w0, false, new C0533e0(interfaceC0529c0), 1, null);
    }

    public static final void g(Ca.i iVar) {
        InterfaceC0568w0 interfaceC0568w0 = (InterfaceC0568w0) iVar.get(InterfaceC0568w0.INSTANCE);
        if (interfaceC0568w0 != null) {
            C0572y0.h(interfaceC0568w0);
        }
    }

    public static final void h(InterfaceC0568w0 interfaceC0568w0) {
        if (!interfaceC0568w0.a()) {
            throw interfaceC0568w0.h();
        }
    }

    public static final InterfaceC0529c0 i(InterfaceC0568w0 interfaceC0568w0, boolean z, A0 a0) {
        return interfaceC0568w0 instanceof B0 ? ((B0) interfaceC0568w0).c0(z, a0) : interfaceC0568w0.q0(a0.w(), z, new a(a0));
    }

    public static /* synthetic */ InterfaceC0529c0 j(InterfaceC0568w0 interfaceC0568w0, boolean z, A0 a0, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return C0572y0.i(interfaceC0568w0, z, a0);
    }
}
