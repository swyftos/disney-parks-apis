package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/compose/ui/e;", "Landroidx/compose/foundation/lazy/layout/j;", "lazyLayoutPrefetchState", "a", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/lazy/layout/j;)Landroidx/compose/ui/e;", "Lx3/b;", "J", "ZeroConstraints", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutPrefetchState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,982:1\n1#2:983\n*E\n"})
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f4132a = x3.c.b(0, 0, 0, 0, 5, null);

    @NotNull
    public static final androidx.compose.ui.e a(@NotNull androidx.compose.ui.e eVar, @Nullable j jVar) {
        androidx.compose.ui.e eVarThen;
        return (jVar == null || (eVarThen = eVar.then(new TraversablePrefetchStateModifierElement(jVar))) == null) ? eVar : eVarThen;
    }
}
