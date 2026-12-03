package kotlin;

import Da.b;
import Za.v;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p002ab.e;
import p079za.G;

/* JADX INFO: compiled from: SendingCollector.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@p032kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lbb/r;", "T", "Lab/e;", "LZa/v;", "channel", "<init>", "(LZa/v;)V", "value", "Lza/G;", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "a", "LZa/v;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class r<T> implements e<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final v<T> channel;

    /* JADX WARN: Multi-variable type inference failed */
    public r(v<? super T> vVar) {
        this.channel = vVar;
    }

    @Override // p002ab.e
    public Object emit(T t, Ca.e<? super G> eVar) {
        Object objB = this.channel.b(t, eVar);
        return objB == b.f() ? objB : G.a;
    }
}
