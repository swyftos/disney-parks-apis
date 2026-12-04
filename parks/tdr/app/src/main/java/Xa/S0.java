package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0010\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\fj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\t\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0011"}, d2 = {"LXa/S0;", "", "<init>", "()V", "LXa/g0;", "a", "()LXa/g0;", "Lza/G;", "c", "eventLoop", "d", "(LXa/g0;)V", "Ljava/lang/ThreadLocal;", "Lkotlinx/coroutines/internal/CommonThreadLocal;", "b", "Ljava/lang/ThreadLocal;", "ref", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class S0 {
    public static final S0 a = new S0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final ThreadLocal<AbstractC0537g0> ref = p007cb.J.a(new p007cb.B("ThreadLocalEventLoop"));

    private S0() {
    }

    public final AbstractC0537g0 a() {
        return ref.get();
    }

    public final AbstractC0537g0 b() {
        ThreadLocal<AbstractC0537g0> threadLocal = ref;
        AbstractC0537g0 abstractC0537g0 = threadLocal.get();
        if (abstractC0537g0 != null) {
            return abstractC0537g0;
        }
        AbstractC0537g0 abstractC0537g0A = C0543j0.a();
        threadLocal.set(abstractC0537g0A);
        return abstractC0537g0A;
    }

    public final void c() {
        ref.set(null);
    }

    public final void d(AbstractC0537g0 eventLoop) {
        ref.set(eventLoop);
    }
}
