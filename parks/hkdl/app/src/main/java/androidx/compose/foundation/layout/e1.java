package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJi\u0010\u001e\u001a\u00020\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010#\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010$J/\u0010'\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048&X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00106ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00068À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/e1;", "Landroidx/compose/foundation/layout/y2;", "Landroidx/compose/ui/layout/v;", "", "k", "(Landroidx/compose/ui/layout/v;)I", "g", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "", "isPrioritizing", "Lu3/b;", "a", "(IIIIZ)J", "", "placeables", "Landroidx/compose/ui/layout/m;", "measureScope", "beforeCrossAxisAlignmentLine", "", "mainAxisPositions", "mainAxisLayoutSize", "crossAxisLayoutSize", "crossAxisOffset", "currentLineIndex", "startIndex", "endIndex", "Lu2/e0;", "i", "([Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/m;I[III[IIII)Lu2/e0;", "placeable", "Lu3/t;", "layoutDirection", "p", "(Landroidx/compose/ui/layout/v;ILu3/t;I)I", "childrenMainAxisSize", "", "d", "(I[I[ILandroidx/compose/ui/layout/m;)V", "h", "()Z", "isHorizontal", "Landroidx/compose/foundation/layout/i$e;", "r", "()Landroidx/compose/foundation/layout/i$e;", "horizontalArrangement", "Landroidx/compose/foundation/layout/i$m;", "o", "()Landroidx/compose/foundation/layout/i$m;", "verticalArrangement", "Landroidx/compose/foundation/layout/j0;", "l", "()Landroidx/compose/foundation/layout/j0;", "crossAxisAlignment", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface e1 extends y2 {
    /* JADX INFO: Access modifiers changed from: private */
    static Unit m(int[] iArr, int i6, int i7, int i8, androidx.compose.ui.layout.v[] vVarArr, e1 e1Var, int i9, u3.t tVar, int i10, int[] iArr2, androidx.compose.ui.layout.v.a aVar) {
        int i11 = iArr != null ? iArr[i6] : 0;
        for (int i12 = i7; i12 < i8; i12++) {
            androidx.compose.ui.layout.v vVar = vVarArr[i12];
            Intrinsics.checkNotNull(vVar);
            int iP = e1Var.p(vVar, i9, tVar, i10) + i11;
            if (e1Var.h()) {
                androidx.compose.ui.layout.v.a.J(aVar, vVar, iArr2[i12 - i7], iP, 0.0f, 4, null);
            } else {
                androidx.compose.ui.layout.v.a.J(aVar, vVar, iP, iArr2[i12 - i7], 0.0f, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.layout.y2
    default long a(int mainAxisMin, int crossAxisMin, int mainAxisMax, int crossAxisMax, boolean isPrioritizing) {
        return h() ? b3.a(isPrioritizing, mainAxisMin, crossAxisMin, mainAxisMax, crossAxisMax) : b0.b(isPrioritizing, mainAxisMin, crossAxisMin, mainAxisMax, crossAxisMax);
    }

    @Override // androidx.compose.foundation.layout.y2
    default void d(int mainAxisLayoutSize, int[] childrenMainAxisSize, int[] mainAxisPositions, androidx.compose.ui.layout.m measureScope) {
        if (h()) {
            r().c(measureScope, mainAxisLayoutSize, childrenMainAxisSize, measureScope.getLayoutDirection(), mainAxisPositions);
        } else {
            o().b(measureScope, mainAxisLayoutSize, childrenMainAxisSize, mainAxisPositions);
        }
    }

    @Override // androidx.compose.foundation.layout.y2
    default int g(androidx.compose.ui.layout.v vVar) {
        return h() ? vVar.D0() : vVar.K0();
    }

    boolean h();

    @Override // androidx.compose.foundation.layout.y2
    default u2.e0 i(final androidx.compose.ui.layout.v[] placeables, androidx.compose.ui.layout.m measureScope, final int beforeCrossAxisAlignmentLine, final int[] mainAxisPositions, int mainAxisLayoutSize, final int crossAxisLayoutSize, final int[] crossAxisOffset, final int currentLineIndex, final int startIndex, final int endIndex) {
        int i6;
        int i7;
        if (h()) {
            i7 = mainAxisLayoutSize;
            i6 = crossAxisLayoutSize;
        } else {
            i6 = mainAxisLayoutSize;
            i7 = crossAxisLayoutSize;
        }
        final u3.t layoutDirection = h() ? u3.t.Ltr : measureScope.getLayoutDirection();
        return androidx.compose.ui.layout.m.q1(measureScope, i7, i6, null, new Function1() { // from class: androidx.compose.foundation.layout.d1
            public final Object invoke(Object obj) {
                return e1.m(crossAxisOffset, currentLineIndex, startIndex, endIndex, placeables, this, crossAxisLayoutSize, layoutDirection, beforeCrossAxisAlignmentLine, mainAxisPositions, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.foundation.layout.y2
    default int k(androidx.compose.ui.layout.v vVar) {
        return h() ? vVar.K0() : vVar.D0();
    }

    j0 l();

    i.m o();

    default int p(androidx.compose.ui.layout.v placeable, int crossAxisLayoutSize, u3.t layoutDirection, int beforeCrossAxisAlignmentLine) {
        j0 j0VarL;
        RowColumnParentData rowColumnParentDataC = x2.c(placeable);
        if (rowColumnParentDataC == null || (j0VarL = rowColumnParentDataC.getCrossAxisAlignment()) == null) {
            j0VarL = l();
        }
        return j0VarL.a(crossAxisLayoutSize - g(placeable), layoutDirection, placeable, beforeCrossAxisAlignmentLine);
    }

    i.e r();
}
