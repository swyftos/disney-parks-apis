package i0;

import androidx.compose.foundation.lazy.LazyListState;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "state", "", "beyondBoundsItemCount", "Lk0/n;", "a", "(Landroidx/compose/foundation/lazy/LazyListState;ILn1/m;I)Lk0/n;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListBeyondBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListBeyondBoundsModifier.kt\nandroidx/compose/foundation/lazy/LazyListBeyondBoundsModifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,61:1\n1282#2,6:62\n*S KotlinDebug\n*F\n+ 1 LazyListBeyondBoundsModifier.kt\nandroidx/compose/foundation/lazy/LazyListBeyondBoundsModifierKt\n*L\n29#1:62,6\n*E\n"})
public final class j {
    @NotNull
    public static final p005k0.n a(@NotNull LazyListState lazyListState, int i6, @Nullable p008n1.m mVar, int i7) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-1877443446, i7, -1, "androidx.compose.foundation.lazy.rememberLazyListBeyondBoundsState (LazyListBeyondBoundsModifier.kt:27)");
        }
        boolean z5 = ((((i7 & 14) ^ 6) > 4 && mVar.changed(lazyListState)) || (i7 & 6) == 4) | ((((i7 & 112) ^ 48) > 32 && mVar.w(i6)) || (i7 & 48) == 32);
        Object objN = mVar.N();
        if (z5 || objN == p008n1.m.INSTANCE.a()) {
            objN = new k(lazyListState, i6);
            mVar.G(objN);
        }
        k kVar = (k) objN;
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return kVar;
    }
}
