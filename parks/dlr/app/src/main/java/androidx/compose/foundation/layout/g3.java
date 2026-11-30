package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0004*\u00020\u0004H\u0017¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/layout/g3;", "Landroidx/compose/foundation/layout/f3;", "<init>", "()V", "Landroidx/compose/ui/e;", "", "weight", "", "fill", "a", "(Landroidx/compose/ui/e;FZ)Landroidx/compose/ui/e;", "Lb2/e$c;", "alignment", "b", "(Landroidx/compose/ui/e;Lb2/e$c;)Landroidx/compose/ui/e;", "Lx2/m;", "alignmentLine", "e", "(Landroidx/compose/ui/e;Lx2/m;)Landroidx/compose/ui/e;", "c", "(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowScopeInstance\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,405:1\n93#2,4:406\n*S KotlinDebug\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowScopeInstance\n*L\n382#1:406,4\n*E\n"})
public final class g3 implements f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g3 f3574a = new g3();

    private g3() {
    }

    @Override // androidx.compose.foundation.layout.f3
    @NotNull
    public androidx.compose.ui.e a(@NotNull androidx.compose.ui.e eVar, float f6, boolean z5) {
        if (!(((double) f6) > 0.0d)) {
            h0.a.a("invalid weight; must be greater than zero");
        }
        return eVar.then(new LayoutWeightElement(RangesKt.coerceAtMost(f6, Float.MAX_VALUE), z5));
    }

    @Override // androidx.compose.foundation.layout.f3
    @NotNull
    public androidx.compose.ui.e b(@NotNull androidx.compose.ui.e eVar, @NotNull b2.e.c cVar) {
        return eVar.then(new VerticalAlignElement(cVar));
    }

    @Override // androidx.compose.foundation.layout.f3
    @NotNull
    public androidx.compose.ui.e c(@NotNull androidx.compose.ui.e eVar) {
        return e(eVar, x2.b.a());
    }

    @NotNull
    public androidx.compose.ui.e e(@NotNull androidx.compose.ui.e eVar, @NotNull x2.m mVar) {
        return eVar.then(new WithAlignmentLineElement(mVar));
    }
}
