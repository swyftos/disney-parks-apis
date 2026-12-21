package Xa;

import java.util.concurrent.CancellationException;
import p144kotlin.Metadata;

/* JADX INFO: renamed from: Xa.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\bg\u0018\u0000 #2\u00020\u0001:\u0001$J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\t\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nH¦@¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0019\u001a\u00020\u00182\u0018\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0016H&¢\u0006\u0004\b\u0019\u0010\u001aJ=\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00062\u0018\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0016H'¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\bR\u0014\u0010\"\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\b¨\u0006%"}, d2 = {"LXa/y0;", "LCa/i$b;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "D", "()Ljava/util/concurrent/CancellationException;", "", "start", "()Z", "cause", "Lza/G;", "c", "(Ljava/util/concurrent/CancellationException;)V", "LXa/w;", "child", "LXa/u;", "U", "(LXa/w;)LXa/u;", "H0", "(LCa/e;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "handler", "LXa/e0;", "K", "(LKa/l;)LXa/e0;", "onCancelling", "invokeImmediately", "t0", "(ZZLKa/l;)LXa/e0;", "a", "isActive", "h", "isCompleted", "L", "b", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC2085y0 extends Ca.i.b {

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f13452a;

    /* JADX INFO: renamed from: Xa.y0$a */
    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ void a(InterfaceC2085y0 interfaceC2085y0, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            interfaceC2085y0.c(cancellationException);
        }

        public static <R> R b(InterfaceC2085y0 interfaceC2085y0, R r10, Ka.p<? super R, ? super Ca.i.b, ? extends R> pVar) {
            return (R) Ca.i.b.a.a(interfaceC2085y0, r10, pVar);
        }

        public static <E extends Ca.i.b> E c(InterfaceC2085y0 interfaceC2085y0, Ca.i.c<E> cVar) {
            return (E) Ca.i.b.a.b(interfaceC2085y0, cVar);
        }

        public static Ca.i d(InterfaceC2085y0 interfaceC2085y0, Ca.i.c<?> cVar) {
            return Ca.i.b.a.c(interfaceC2085y0, cVar);
        }

        public static Ca.i e(InterfaceC2085y0 interfaceC2085y0, Ca.i iVar) {
            return Ca.i.b.a.d(interfaceC2085y0, iVar);
        }
    }

    /* JADX INFO: renamed from: Xa.y0$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LXa/y0$b;", "LCa/i$c;", "LXa/y0;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements Ca.i.c<InterfaceC2085y0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f13452a = new Companion();

        private Companion() {
        }
    }

    CancellationException D();

    Object H0(Ca.e<? super p337za.G> eVar);

    InterfaceC2046e0 K(Ka.l<? super Throwable, p337za.G> handler);

    InterfaceC2076u U(InterfaceC2080w child);

    boolean a();

    void c(CancellationException cause);

    boolean h();

    boolean start();

    InterfaceC2046e0 t0(boolean onCancelling, boolean invokeImmediately, Ka.l<? super Throwable, p337za.G> handler);
}
