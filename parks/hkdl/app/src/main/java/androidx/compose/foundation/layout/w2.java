package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000f\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0006¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/layout/w2;", "Lw2/e0;", "Landroidx/compose/ui/Modifier$c;", "Landroidx/compose/foundation/layout/r2;", "paddingValues", "<init>", "(Landroidx/compose/foundation/layout/r2;)V", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "a", "Landroidx/compose/foundation/layout/r2;", "getPaddingValues", "()Landroidx/compose/foundation/layout/r2;", "O2", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValuesModifier\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,477:1\n113#2:478\n113#2:479\n113#2:480\n113#2:481\n93#3,4:482\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValuesModifier\n*L\n456#1:478\n457#1:479\n458#1:480\n459#1:481\n455#1:482,4\n*E\n"})
final class w2 extends Modifier.c implements w2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private r2 paddingValues;

    public w2(r2 r2Var) {
        this.paddingValues = r2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(androidx.compose.ui.layout.v vVar, int i6, int i7, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.J(aVar, vVar, i6, i7, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public final void O2(r2 r2Var) {
        this.paddingValues = r2Var;
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public u2.e0 mo3measure3p2s80s(androidx.compose.ui.layout.m mVar, u2.c0 c0Var, long j6) {
        float fC = this.paddingValues.c(mVar.getLayoutDirection());
        float top = this.paddingValues.getTop();
        float fB = this.paddingValues.b(mVar.getLayoutDirection());
        float bottom = this.paddingValues.getBottom();
        float f6 = 0;
        if (!((u3.h.g(bottom, u3.h.h(f6)) >= 0) & (u3.h.g(fC, u3.h.h(f6)) >= 0) & (u3.h.g(top, u3.h.h(f6)) >= 0) & (u3.h.g(fB, u3.h.h(f6)) >= 0))) {
            g0.a.a("Padding must be non-negative");
        }
        final int iO1 = mVar.o1(fC);
        int iO2 = mVar.o1(fB) + iO1;
        final int iO3 = mVar.o1(top);
        int iO4 = mVar.o1(bottom) + iO3;
        final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(u3.c.i(j6, -iO2, -iO4));
        return androidx.compose.ui.layout.m.q1(mVar, u3.c.g(j6, vVarN0.getWidth() + iO2), u3.c.f(j6, vVarN0.getHeight() + iO4), null, new Function1() { // from class: androidx.compose.foundation.layout.v2
            public final Object invoke(Object obj) {
                return w2.N2(vVarN0, iO1, iO3, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }
}
