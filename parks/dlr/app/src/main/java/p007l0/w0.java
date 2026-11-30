package p007l0;

import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ll0/d1;", "state", "", "isVertical", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "a", "(Ll0/d1;ZLn1/m;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerSemantics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerSemantics.kt\nandroidx/compose/foundation/pager/PagerSemanticsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,30:1\n1282#2,6:31\n*S KotlinDebug\n*F\n+ 1 PagerSemantics.kt\nandroidx/compose/foundation/pager/PagerSemanticsKt\n*L\n28#1:31,6\n*E\n"})
public final class w0 {
    @NotNull
    public static final LazyLayoutSemanticState a(@NotNull d1 d1Var, boolean z5, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-786344289, i6, -1, "androidx.compose.foundation.pager.rememberPagerSemanticState (PagerSemantics.kt:26)");
        }
        boolean z6 = ((((i6 & 14) ^ 6) > 4 && mVar.changed(d1Var)) || (i6 & 6) == 4) | ((((i6 & 112) ^ 48) > 32 && mVar.t(z5)) || (i6 & 48) == 32);
        Object objN = mVar.N();
        if (z6 || objN == m.INSTANCE.a()) {
            objN = l.a(d1Var, z5);
            mVar.G(objN);
        }
        LazyLayoutSemanticState lazyLayoutSemanticState = (LazyLayoutSemanticState) objN;
        if (w.P()) {
            w.X();
        }
        return lazyLayoutSemanticState;
    }
}
