package p002ab;

import Za.a;
import kotlin.g;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: Context.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "Lab/d;", "", "capacity", "LZa/a;", "onBufferOverflow", "a", "(Lab/d;ILZa/a;)Lab/d;", "c", "(Lab/d;)Lab/d;", "kotlinx-coroutines-core"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class j {
    public static final <T> d<T> a(d<? extends T> dVar, int i, a aVar) {
        if (i < 0 && i != -2 && i != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i).toString());
        }
        if (i == -1 && aVar != a.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i == -1) {
            aVar = a.DROP_OLDEST;
            i = 0;
        }
        int i2 = i;
        a aVar2 = aVar;
        return dVar instanceof kotlin.j ? bb.j.a.a((kotlin.j) dVar, null, i2, aVar2, 1, null) : new g(dVar, null, i2, aVar2, 2, null);
    }

    public static /* synthetic */ d b(d dVar, int i, a aVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        if ((i2 & 2) != 0) {
            aVar = a.SUSPEND;
        }
        return f.c(dVar, i, aVar);
    }

    public static final <T> d<T> c(d<? extends T> dVar) {
        return b(dVar, -1, null, 2, null);
    }
}
