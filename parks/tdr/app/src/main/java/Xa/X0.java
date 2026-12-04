package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"LXa/X0;", "LCa/i$b;", "LCa/i$c;", "<init>", "()V", "getKey", "()LCa/i$c;", "key", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class X0 implements Ca.i.b, Ca.i.c<X0> {
    public static final X0 a = new X0();

    private X0() {
    }

    @Override // Ca.i
    public <R> R fold(R r, Ka.p<? super R, ? super Ca.i.b, ? extends R> pVar) {
        return (R) Ca.i.b.a.a(this, r, pVar);
    }

    @Override // Ca.i.b, Ca.i
    public <E extends Ca.i.b> E get(Ca.i.c<E> cVar) {
        return (E) Ca.i.b.a.b(this, cVar);
    }

    @Override // Ca.i
    public Ca.i minusKey(Ca.i.c<?> cVar) {
        return Ca.i.b.a.c(this, cVar);
    }

    @Override // Ca.i
    public Ca.i plus(Ca.i iVar) {
        return Ca.i.b.a.d(this, iVar);
    }

    @Override // Ca.i.b
    public Ca.i.c<?> getKey() {
        return this;
    }
}
