package Xa;

import java.util.concurrent.CancellationException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4446q;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0016\u001a\u00020\u000f*\u00020\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0018\u001a\u00020\u000f*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001a\u001a\u00020\u000f*\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LXa/y0;", "", "invokeImmediately", "LXa/C0;", "handler", "LXa/e0;", "i", "(LXa/y0;ZLXa/C0;)LXa/e0;", "parent", "LXa/A;", "a", "(LXa/y0;)LXa/A;", "handle", "f", "(LXa/y0;LXa/e0;)LXa/e0;", "Lza/G;", "e", "(LXa/y0;LCa/e;)Ljava/lang/Object;", "LCa/i;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "c", "(LCa/i;Ljava/util/concurrent/CancellationException;)V", "h", "(LXa/y0;)V", "g", "(LCa/i;)V", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/JobKt")
public final /* synthetic */ class B0 {

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class a extends C4446q implements Ka.l<Throwable, p337za.G> {
        a(Object obj) {
            super(1, obj, C0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        public final void a(Throwable th) {
            ((C0) this.receiver).x(th);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ p337za.G invoke(Throwable th) {
            a(th);
            return p337za.G.f62060a;
        }
    }

    public static final A a(InterfaceC2085y0 interfaceC2085y0) {
        return new C2087z0(interfaceC2085y0);
    }

    public static /* synthetic */ A b(InterfaceC2085y0 interfaceC2085y0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC2085y0 = null;
        }
        return A0.a(interfaceC2085y0);
    }

    public static final void c(Ca.i iVar, CancellationException cancellationException) {
        InterfaceC2085y0 interfaceC2085y0 = (InterfaceC2085y0) iVar.get(InterfaceC2085y0.INSTANCE);
        if (interfaceC2085y0 != null) {
            interfaceC2085y0.c(cancellationException);
        }
    }

    public static /* synthetic */ void d(Ca.i iVar, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        A0.c(iVar, cancellationException);
    }

    public static final Object e(InterfaceC2085y0 interfaceC2085y0, Ca.e<? super p337za.G> eVar) {
        InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
        Object objH0 = interfaceC2085y0.H0(eVar);
        return objH0 == Da.b.f() ? objH0 : p337za.G.f62060a;
    }

    public static final InterfaceC2046e0 f(InterfaceC2085y0 interfaceC2085y0, InterfaceC2046e0 interfaceC2046e0) {
        return j(interfaceC2085y0, false, new C2050g0(interfaceC2046e0), 1, null);
    }

    public static final void g(Ca.i iVar) {
        InterfaceC2085y0 interfaceC2085y0 = (InterfaceC2085y0) iVar.get(InterfaceC2085y0.INSTANCE);
        if (interfaceC2085y0 != null) {
            A0.h(interfaceC2085y0);
        }
    }

    public static final void h(InterfaceC2085y0 interfaceC2085y0) {
        if (!interfaceC2085y0.a()) {
            throw interfaceC2085y0.D();
        }
    }

    public static final InterfaceC2046e0 i(InterfaceC2085y0 interfaceC2085y0, boolean z10, C0 c10) {
        return interfaceC2085y0 instanceof D0 ? ((D0) interfaceC2085y0).f0(z10, c10) : interfaceC2085y0.t0(c10.w(), z10, new a(c10));
    }

    public static /* synthetic */ InterfaceC2046e0 j(InterfaceC2085y0 interfaceC2085y0, boolean z10, C0 c10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return A0.i(interfaceC2085y0, z10, c10);
    }
}
