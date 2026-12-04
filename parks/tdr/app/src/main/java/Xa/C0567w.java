package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: renamed from: Xa.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompletableDeferred.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0001\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0001\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000b8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"LXa/w;", "T", "LXa/B0;", "LXa/v;", "LXa/w0;", "parent", "<init>", "(LXa/w0;)V", "K0", "(LCa/e;)Ljava/lang/Object;", "value", "", "U", "(Ljava/lang/Object;)Z", "", "exception", "(Ljava/lang/Throwable;)Z", "L", "()Z", "onCancelComplete", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class C0567w<T> extends B0 implements InterfaceC0565v<T> {
    public C0567w(InterfaceC0568w0 interfaceC0568w0) {
        super(true);
        a0(interfaceC0568w0);
    }

    @Override // Xa.Q
    public Object K0(Ca.e<? super T> eVar) throws Throwable {
        Object objT = t(eVar);
        Da.b.f();
        return objT;
    }

    @Override // Xa.B0
    public boolean L() {
        return true;
    }

    @Override // Xa.InterfaceC0565v
    public boolean T(Throwable exception) {
        return i0(new A(exception, false, 2, null));
    }

    @Override // Xa.InterfaceC0565v
    public boolean U(T value) {
        return i0(value);
    }
}
