package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000f\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0006¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/layout/x2;", "Lz2/e0;", "Landroidx/compose/ui/e$c;", "Landroidx/compose/foundation/layout/s2;", "paddingValues", "<init>", "(Landroidx/compose/foundation/layout/s2;)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "a", "Landroidx/compose/foundation/layout/s2;", "getPaddingValues", "()Landroidx/compose/foundation/layout/s2;", "O2", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValuesModifier\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,477:1\n113#2:478\n113#2:479\n113#2:480\n113#2:481\n93#3,4:482\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValuesModifier\n*L\n456#1:478\n457#1:479\n458#1:480\n459#1:481\n455#1:482,4\n*E\n"})
final class x2 extends androidx.compose.ui.e.c implements z2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private s2 paddingValues;

    public x2(@NotNull s2 s2Var) {
        this.paddingValues = s2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(androidx.compose.ui.layout.v vVar, int i6, int i7, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.K(aVar, vVar, i6, i7, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public final void O2(@NotNull s2 s2Var) {
        this.paddingValues = s2Var;
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull x2.c0 c0Var, long j6) {
        float fC = this.paddingValues.c(mVar.getLayoutDirection());
        float top = this.paddingValues.getTop();
        float fB = this.paddingValues.b(mVar.getLayoutDirection());
        float bottom = this.paddingValues.getBottom();
        float f6 = 0;
        if (!((x3.h.g(bottom, x3.h.h(f6)) >= 0) & (x3.h.g(fC, x3.h.h(f6)) >= 0) & (x3.h.g(top, x3.h.h(f6)) >= 0) & (x3.h.g(fB, x3.h.h(f6)) >= 0))) {
            h0.a.a("Padding must be non-negative");
        }
        final int iR1 = mVar.r1(fC);
        int iR2 = mVar.r1(fB) + iR1;
        final int iR3 = mVar.r1(top);
        int iR4 = mVar.r1(bottom) + iR3;
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(x3.c.i(j6, -iR2, -iR4));
        return androidx.compose.ui.layout.m.s1(mVar, x3.c.g(j6, vVarU0.getWidth() + iR2), x3.c.f(j6, vVarU0.getHeight() + iR4), null, new Function1() { // from class: androidx.compose.foundation.layout.w2
            public final Object invoke(Object obj) {
                return x2.N2(vVarU0, iR1, iR3, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }
}
