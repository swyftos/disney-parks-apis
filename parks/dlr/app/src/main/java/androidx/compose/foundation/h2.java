package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import p002g3.ProgressBarRangeInfo;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a5\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/e;", "", "value", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "", "steps", "d", "(Landroidx/compose/ui/e;FLkotlin/ranges/ClosedFloatingPointRange;I)Landroidx/compose/ui/e;", "c", "(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class h2 {
    @NotNull
    public static final androidx.compose.ui.e c(@NotNull androidx.compose.ui.e eVar) {
        return p002g3.u.e(eVar, true, new Function1() { // from class: androidx.compose.foundation.f2
            public final Object invoke(Object obj) {
                return h2.f((p002g3.g0) obj);
            }
        });
    }

    @NotNull
    public static final androidx.compose.ui.e d(@NotNull androidx.compose.ui.e eVar, final float f6, @NotNull final ClosedFloatingPointRange<Float> closedFloatingPointRange, final int i6) {
        return p002g3.u.e(eVar, true, new Function1() { // from class: androidx.compose.foundation.g2
            public final Object invoke(Object obj) {
                return h2.e(f6, closedFloatingPointRange, i6, (p002g3.g0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(float f6, ClosedFloatingPointRange closedFloatingPointRange, int i6, p002g3.g0 g0Var) {
        p002g3.d0.p0(g0Var, new ProgressBarRangeInfo(((Number) RangesKt.coerceIn(Float.valueOf(f6), closedFloatingPointRange)).floatValue(), closedFloatingPointRange, i6));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(p002g3.g0 g0Var) {
        p002g3.d0.p0(g0Var, ProgressBarRangeInfo.INSTANCE.a());
        return Unit.INSTANCE;
    }
}
