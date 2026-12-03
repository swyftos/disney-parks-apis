package Za;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p079za.G;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"E", "", "capacity", "LZa/a;", "onBufferOverflow", "Lkotlin/Function1;", "Lza/G;", "onUndeliveredElement", "LZa/g;", "a", "(ILZa/a;LKa/l;)LZa/g;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class j {
    public static final <E> g<E> a(int i, a aVar, Ka.l<? super E, G> lVar) {
        if (i == -2) {
            return aVar == a.SUSPEND ? new e(g.INSTANCE.a(), lVar) : new p(1, aVar, lVar);
        }
        if (i == -1) {
            if (aVar == a.SUSPEND) {
                return new p(1, a.DROP_OLDEST, lVar);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i == 0) {
            return aVar == a.SUSPEND ? new e(0, lVar) : new p(1, aVar, lVar);
        }
        if (i != Integer.MAX_VALUE) {
            return aVar == a.SUSPEND ? new e(i, lVar) : new p(i, aVar, lVar);
        }
        return new e(Integer.MAX_VALUE, lVar);
    }

    public static /* synthetic */ g b(int i, a aVar, Ka.l lVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            aVar = a.SUSPEND;
        }
        if ((i2 & 4) != 0) {
            lVar = null;
        }
        return a(i, aVar, lVar);
    }
}
