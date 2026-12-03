package kotlin;

import Ca.i;
import Ca.j;
import Da.b;
import Za.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p002ab.d;
import p002ab.e;
import p032kotlin.jvm.internal.C1338k;
import p079za.G;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@p032kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0094@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lbb/g;", "T", "Lbb/f;", "Lab/d;", "flow", "LCa/i;", "context", "", "capacity", "LZa/a;", "onBufferOverflow", "<init>", "(Lab/d;LCa/i;ILZa/a;)V", "Lbb/d;", "g", "(LCa/i;ILZa/a;)Lbb/d;", "Lab/e;", "collector", "Lza/G;", "n", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class g<T> extends f<T, T> {
    public /* synthetic */ g(d dVar, i iVar, int i, a aVar, int i2, C1338k c1338k) {
        this(dVar, (i2 & 2) != 0 ? j.a : iVar, (i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? a.SUSPEND : aVar);
    }

    @Override // kotlin.d
    protected d<T> g(i context, int capacity, a onBufferOverflow) {
        return new g(this.flow, context, capacity, onBufferOverflow);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.f
    protected Object n(e<? super T> eVar, Ca.e<? super G> eVar2) {
        Object objCollect = this.flow.collect((e<? super S>) eVar, eVar2);
        return objCollect == b.f() ? objCollect : G.a;
    }

    public g(d<? extends T> dVar, i iVar, int i, a aVar) {
        super(dVar, iVar, i, aVar);
    }
}
