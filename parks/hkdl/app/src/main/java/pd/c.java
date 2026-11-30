package pd;

import androidx.compose.foundation.layout.i;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import od.g;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u0010"}, d2 = {"Lpd/c;", "", "<init>", "()V", "Lod/g$b;", "alignment", "Landroidx/compose/foundation/layout/i$e;", "a", "(Lod/g$b;)Landroidx/compose/foundation/layout/i$e;", "", "b", "Ljava/util/Map;", "horizontalArrangementMap", "Landroidx/compose/foundation/layout/i$m;", "c", "verticalArrangementMap", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c {
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Map<g.b, i.e> horizontalArrangementMap;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Map<g.b, i.m> verticalArrangementMap;

    static {
        g.b bVar = g.b.LEFT;
        i iVar = i.a;
        Pair pair = TuplesKt.to(bVar, iVar.j());
        Pair pair2 = TuplesKt.to(g.b.RIGHT, iVar.f());
        g.b bVar2 = g.b.CENTER;
        horizontalArrangementMap = MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(bVar2, iVar.e())});
        verticalArrangementMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(g.b.TOP, iVar.k()), TuplesKt.to(g.b.BOTTOM, iVar.d()), TuplesKt.to(bVar2, iVar.e())});
    }

    private c() {
    }

    public final i.e a(g.b alignment) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        i.e eVar = horizontalArrangementMap.get(alignment);
        return eVar == null ? i.a.e() : eVar;
    }
}
