package wd;

import androidx.compose.foundation.layout.j;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vd.g;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u0010"}, d2 = {"Lwd/c;", "", "<init>", "()V", "Lvd/g$b;", "alignment", "Landroidx/compose/foundation/layout/j$e;", "a", "(Lvd/g$b;)Landroidx/compose/foundation/layout/j$e;", "", "b", "Ljava/util/Map;", "horizontalArrangementMap", "Landroidx/compose/foundation/layout/j$m;", "c", "verticalArrangementMap", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c {

    @NotNull
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Map<g.b, j.e> horizontalArrangementMap;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Map<g.b, j.m> verticalArrangementMap;

    static {
        g.b bVar = g.b.LEFT;
        j jVar = j.a;
        Pair pair = TuplesKt.to(bVar, jVar.j());
        Pair pair2 = TuplesKt.to(g.b.RIGHT, jVar.f());
        g.b bVar2 = g.b.CENTER;
        horizontalArrangementMap = MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(bVar2, jVar.e())});
        verticalArrangementMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(g.b.TOP, jVar.k()), TuplesKt.to(g.b.BOTTOM, jVar.d()), TuplesKt.to(bVar2, jVar.e())});
    }

    private c() {
    }

    @NotNull
    public final j.e a(@NotNull g.b alignment) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        j.e eVar = horizontalArrangementMap.get(alignment);
        return eVar == null ? j.a.e() : eVar;
    }
}
