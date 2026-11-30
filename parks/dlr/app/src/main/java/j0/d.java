package j0;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState;", "state", "Lk0/n;", "a", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Ln1/m;I)Lk0/n;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridBeyondBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridBeyondBoundsModifier.kt\nandroidx/compose/foundation/lazy/grid/LazyGridBeyondBoundsModifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,52:1\n1282#2,6:53\n*S KotlinDebug\n*F\n+ 1 LazyGridBeyondBoundsModifier.kt\nandroidx/compose/foundation/lazy/grid/LazyGridBeyondBoundsModifierKt\n*L\n26#1:53,6\n*E\n"})
public final class d {
    @NotNull
    public static final p005k0.n a(@NotNull LazyGridState lazyGridState, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(2004349821, i6, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridBeyondBoundsState (LazyGridBeyondBoundsModifier.kt:24)");
        }
        boolean z5 = (((i6 & 14) ^ 6) > 4 && mVar.changed(lazyGridState)) || (i6 & 6) == 4;
        Object objN = mVar.N();
        if (z5 || objN == p008n1.m.INSTANCE.a()) {
            objN = new e(lazyGridState);
            mVar.G(objN);
        }
        e eVar = (e) objN;
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return eVar;
    }
}
