package Xa;

import java.util.concurrent.CancellationException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: renamed from: Xa.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\bg\u0018\u0000 #2\u00020\u0001:\u0001$J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\t\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nH¦@¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0019\u001a\u00020\u00182\u0018\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0016H&¢\u0006\u0004\b\u0019\u0010\u001aJ=\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00062\u0018\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0016H'¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\bR\u0014\u0010\"\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\b¨\u0006%"}, d2 = {"LXa/w0;", "LCa/i$b;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "h", "()Ljava/util/concurrent/CancellationException;", "", "start", "()Z", "cause", "Lza/G;", "c", "(Ljava/util/concurrent/CancellationException;)V", "LXa/u;", "child", "LXa/s;", "R", "(LXa/u;)LXa/s;", "F0", "(LCa/e;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "handler", "LXa/c0;", "G", "(LKa/l;)LXa/c0;", "onCancelling", "invokeImmediately", "q0", "(ZZLKa/l;)LXa/c0;", "a", "isActive", "b0", "isCompleted", "L", "b", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface InterfaceC0568w0 extends Ca.i.b {

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: Xa.w0$a */
    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {
        public static /* synthetic */ void a(InterfaceC0568w0 interfaceC0568w0, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            interfaceC0568w0.c(cancellationException);
        }

        public static <R> R b(InterfaceC0568w0 interfaceC0568w0, R r, Ka.p<? super R, ? super Ca.i.b, ? extends R> pVar) {
            return (R) Ca.i.b.a.a(interfaceC0568w0, r, pVar);
        }

        public static <E extends Ca.i.b> E c(InterfaceC0568w0 interfaceC0568w0, Ca.i.c<E> cVar) {
            return (E) Ca.i.b.a.b(interfaceC0568w0, cVar);
        }

        public static Ca.i d(InterfaceC0568w0 interfaceC0568w0, Ca.i.c<?> cVar) {
            return Ca.i.b.a.c(interfaceC0568w0, cVar);
        }

        public static Ca.i e(InterfaceC0568w0 interfaceC0568w0, Ca.i iVar) {
            return Ca.i.b.a.d(interfaceC0568w0, iVar);
        }
    }

    /* JADX INFO: renamed from: Xa.w0$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LXa/w0$b;", "LCa/i$c;", "LXa/w0;", "<init>", "()V", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion implements Ca.i.c<InterfaceC0568w0> {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }
    }

    Object F0(Ca.e<? super p079za.G> eVar);

    InterfaceC0529c0 G(Ka.l<? super Throwable, p079za.G> handler);

    InterfaceC0559s R(InterfaceC0563u child);

    boolean a();

    boolean b0();

    void c(CancellationException cause);

    CancellationException h();

    InterfaceC0529c0 q0(boolean onCancelling, boolean invokeImmediately, Ka.l<? super Throwable, p079za.G> handler);

    boolean start();
}
