package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LXa/N0;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "LXa/I;", "dispatcher", "LXa/l;", "Lza/G;", "continuation", "<init>", "(LXa/I;LXa/l;)V", "run", "()V", "a", "LXa/I;", "b", "LXa/l;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class N0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final I dispatcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final InterfaceC0546l<p079za.G> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public N0(I i, InterfaceC0546l<? super p079za.G> interfaceC0546l) {
        this.dispatcher = i;
        this.continuation = interfaceC0546l;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.continuation.d(this.dispatcher, p079za.G.a);
    }
}
