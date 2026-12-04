package p007cb;

import Ca.i;
import Xa.I;
import Xa.InterfaceC0529c0;
import Xa.InterfaceC0546l;
import Xa.P;
import Xa.T;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p079za.G;

/* JADX INFO: compiled from: NamedDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J&\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u0017H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ,\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcb/t;", "LXa/I;", "LXa/T;", "dispatcher", "", "name", "<init>", "(LXa/I;Ljava/lang/String;)V", "LCa/i;", "context", "", "V0", "(LCa/i;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lza/G;", "U0", "(LCa/i;Ljava/lang/Runnable;)V", "toString", "()Ljava/lang/String;", "", "timeMillis", "LXa/l;", "continuation", "w0", "(JLXa/l;)V", "LXa/c0;", "j0", "(JLjava/lang/Runnable;LCa/i;)LXa/c0;", "c", "LXa/I;", "d", "Ljava/lang/String;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class t extends I implements T {
    private final /* synthetic */ T b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final I dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public t(I i, String str) {
        T t = i instanceof T ? (T) i : null;
        this.b = t == null ? P.a() : t;
        this.dispatcher = i;
        this.name = str;
    }

    @Override // Xa.I
    public void U0(i context, Runnable block) {
        this.dispatcher.U0(context, block);
    }

    @Override // Xa.I
    public boolean V0(i context) {
        return this.dispatcher.V0(context);
    }

    @Override // Xa.T
    public InterfaceC0529c0 j0(long timeMillis, Runnable block, i context) {
        return this.b.j0(timeMillis, block, context);
    }

    @Override // Xa.I
    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getName() {
        return this.name;
    }

    @Override // Xa.T
    public void w0(long timeMillis, InterfaceC0546l<? super G> continuation) {
        this.b.w0(timeMillis, continuation);
    }
}
