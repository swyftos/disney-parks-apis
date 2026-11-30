package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0011\u001a\u00020\u000e*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/layout/o0;", "Lz2/e0;", "Landroidx/compose/ui/e$c;", "Landroidx/compose/foundation/layout/l0;", "direction", "", "fraction", "<init>", "(Landroidx/compose/foundation/layout/l0;F)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "a", "Landroidx/compose/foundation/layout/l0;", "getDirection", "()Landroidx/compose/foundation/layout/l0;", "O2", "(Landroidx/compose/foundation/layout/l0;)V", "b", "F", "getFraction", "()F", "P2", "(F)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/FillNode\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,1134:1\n26#2:1135\n26#2:1146\n101#3,10:1136\n101#3,10:1147\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/FillNode\n*L\n700#1:1135\n713#1:1146\n701#1:1136,10\n714#1:1147,10\n*E\n"})
final class o0 extends androidx.compose.ui.e.c implements z2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private l0 direction;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float fraction;

    public o0(@NotNull l0 l0Var, float f6) {
        this.direction = l0Var;
        this.fraction = f6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.Q(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public final void O2(@NotNull l0 l0Var) {
        this.direction = l0Var;
    }

    public final void P2(float f6) {
        this.fraction = f6;
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull x2.c0 c0Var, long j6) {
        int iN;
        int iL;
        int iK;
        int i6;
        if (!x3.b.h(j6) || this.direction == l0.Vertical) {
            iN = x3.b.n(j6);
            iL = x3.b.l(j6);
        } else {
            int iRound = Math.round(x3.b.l(j6) * this.fraction);
            int iN2 = x3.b.n(j6);
            iN = x3.b.l(j6);
            if (iRound < iN2) {
                iRound = iN2;
            }
            if (iRound <= iN) {
                iN = iRound;
            }
            iL = iN;
        }
        if (!x3.b.g(j6) || this.direction == l0.Horizontal) {
            int iM = x3.b.m(j6);
            int iK2 = x3.b.k(j6);
            iK = iM;
            i6 = iK2;
        } else {
            int iRound2 = Math.round(x3.b.k(j6) * this.fraction);
            int iM2 = x3.b.m(j6);
            iK = x3.b.k(j6);
            if (iRound2 < iM2) {
                iRound2 = iM2;
            }
            if (iRound2 <= iK) {
                iK = iRound2;
            }
            i6 = iK;
        }
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(x3.c.a(iN, iL, iK, i6));
        return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new Function1() { // from class: androidx.compose.foundation.layout.n0
            public final Object invoke(Object obj) {
                return o0.N2(vVarU0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }
}
