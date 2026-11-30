package j0;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003¨\u0006\u0006"}, d2 = {"Lj0/l0;", "", "b", "(Lj0/l0;)I", "a", "singleAxisViewportSize", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridLayoutInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridLayoutInfo.kt\nandroidx/compose/foundation/lazy/grid/LazyGridLayoutInfoKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,136:1\n59#2:137\n54#2:139\n59#2:141\n54#2:143\n90#3:138\n85#3:140\n90#3:142\n85#3:144\n*S KotlinDebug\n*F\n+ 1 LazyGridLayoutInfo.kt\nandroidx/compose/foundation/lazy/grid/LazyGridLayoutInfoKt\n*L\n117#1:137\n119#1:139\n135#1:141\n135#1:143\n117#1:138\n119#1:140\n135#1:142\n135#1:144\n*E\n"})
public final class m0 {
    public static final int a(@NotNull l0 l0Var) {
        return (int) (l0Var.getOrientation() == p001d0.j1.Vertical ? l0Var.a() & 4294967295L : l0Var.a() >> 32);
    }

    public static final int b(@NotNull l0 l0Var) {
        boolean z5 = l0Var.getOrientation() == p001d0.j1.Vertical;
        List<v> listH = l0Var.h();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < listH.size()) {
            int iC = c(z5, l0Var, i6);
            if (iC == -1) {
                i6++;
            } else {
                int iMax = 0;
                while (i6 < listH.size() && c(z5, l0Var, i6) == iC) {
                    iMax = Math.max(iMax, (int) (z5 ? listH.get(i6).a() & 4294967295L : listH.get(i6).a() >> 32));
                    i6++;
                }
                i7 += iMax;
                i8++;
            }
        }
        return (i7 / i8) + l0Var.g();
    }

    private static final int c(boolean z5, l0 l0Var, int i6) {
        return z5 ? l0Var.h().get(i6).k() : l0Var.h().get(i6).g();
    }
}
