package e0;

import androidx.compose.foundation.lazy.LazyListState;
import i0.c0;
import i0.s;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import p001d0.j1;
import p005k0.j0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Le0/o;", "snapPosition", "Le0/n;", "a", "(Landroidx/compose/foundation/lazy/LazyListState;Le0/o;)Le0/n;", "Lx3/d;", "", "velocity", "Le0/d;", "c", "(Lx3/d;F)I", "Li0/c0;", "", "d", "(Li0/c0;)I", "singleAxisViewportSize", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,145:1\n1282#2,6:146\n59#3:152\n54#3:154\n90#4:153\n85#4:155\n*S KotlinDebug\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt\n*L\n118#1:146,6\n123#1:152\n123#1:154\n123#1:153\n123#1:155\n*E\n"})
public final class f {

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"e0/f$a", "Le0/n;", "", "velocity", "decayOffset", "b", "(FF)F", "a", "(F)F", "Li0/c0;", "d", "()Li0/c0;", "layoutInfo", "", "c", "()I", "averageItemSize", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyListSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,145:1\n1#2:146\n35#3,5:147\n*S KotlinDebug\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n*L\n69#1:147,5\n*E\n"})
    public static final class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LazyListState f11087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f11088b;

        a(LazyListState lazyListState, o oVar) {
            this.f11087a = lazyListState;
            this.f11088b = oVar;
        }

        private final int c() {
            c0 c0VarD = d();
            int size = 0;
            if (c0VarD.h().isEmpty()) {
                return 0;
            }
            int size2 = c0VarD.h().size();
            Iterator<T> it = c0VarD.h().iterator();
            while (it.hasNext()) {
                size += ((s) it.next()).getSize();
            }
            return size / size2;
        }

        private final c0 d() {
            return this.f11087a.getLayoutInfo();
        }

        @Override // e0.n
        public float a(float velocity) {
            List<s> listH = d().h();
            o oVar = this.f11088b;
            int size = listH.size();
            float f6 = Float.NEGATIVE_INFINITY;
            float f7 = Float.POSITIVE_INFINITY;
            for (int i6 = 0; i6 < size; i6++) {
                s sVar = listH.get(i6);
                j0 j0Var = sVar instanceof j0 ? (j0) sVar : null;
                if (j0Var == null || !j0Var.getNonScrollableItem()) {
                    float fA = p.a(f.d(d()), d().f(), d().getAfterContentPadding(), sVar.getSize(), sVar.getOffset(), sVar.getIndex(), oVar, d().getTotalItemsCount());
                    if (fA <= 0.0f && fA > f6) {
                        f6 = fA;
                    }
                    if (fA >= 0.0f && fA < f7) {
                        f7 = fA;
                    }
                }
            }
            return m.l(f.c(this.f11087a.getDensity$foundation_release(), velocity), f6, f7);
        }

        @Override // e0.n
        public float b(float velocity, float decayOffset) {
            return RangesKt.coerceAtLeast(Math.abs(decayOffset) - c(), 0.0f) * Math.signum(decayOffset);
        }
    }

    @NotNull
    public static final n a(@NotNull LazyListState lazyListState, @NotNull o oVar) {
        return new a(lazyListState, oVar);
    }

    public static /* synthetic */ n b(LazyListState lazyListState, o oVar, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            oVar = o.a.f11136a;
        }
        return a(lazyListState, oVar);
    }

    public static final int c(@NotNull x3.d dVar, float f6) {
        if (Math.abs(f6) < dVar.T1(m.o())) {
            return d.INSTANCE.a();
        }
        return f6 > 0.0f ? d.INSTANCE.b() : d.INSTANCE.c();
    }

    public static final int d(@NotNull c0 c0Var) {
        return (int) (c0Var.getOrientation() == j1.Vertical ? c0Var.a() & 4294967295L : c0Var.a() >> 32);
    }
}
