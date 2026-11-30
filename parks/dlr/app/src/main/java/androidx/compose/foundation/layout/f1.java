package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJi\u0010\u001e\u001a\u00020\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010#\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010$J/\u0010'\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048&X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00106ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00068À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/f1;", "Landroidx/compose/foundation/layout/z2;", "Landroidx/compose/ui/layout/v;", "", "h", "(Landroidx/compose/ui/layout/v;)I", "e", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "", "isPrioritizing", "Lx3/b;", "a", "(IIIIZ)J", "", "placeables", "Landroidx/compose/ui/layout/m;", "measureScope", "beforeCrossAxisAlignmentLine", "", "mainAxisPositions", "mainAxisLayoutSize", "crossAxisLayoutSize", "crossAxisOffset", "currentLineIndex", "startIndex", "endIndex", "Lx2/e0;", "g", "([Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/m;I[III[IIII)Lx2/e0;", "placeable", "Lx3/t;", "layoutDirection", "m", "(Landroidx/compose/ui/layout/v;ILx3/t;I)I", "childrenMainAxisSize", "", "b", "(I[I[ILandroidx/compose/ui/layout/m;)V", "f", "()Z", "isHorizontal", "Landroidx/compose/foundation/layout/j$e;", "q", "()Landroidx/compose/foundation/layout/j$e;", "horizontalArrangement", "Landroidx/compose/foundation/layout/j$m;", "n", "()Landroidx/compose/foundation/layout/j$m;", "verticalArrangement", "Landroidx/compose/foundation/layout/k0;", "l", "()Landroidx/compose/foundation/layout/k0;", "crossAxisAlignment", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface f1 extends z2 {
    /* JADX INFO: Access modifiers changed from: private */
    static Unit r(int[] iArr, int i6, int i7, int i8, androidx.compose.ui.layout.v[] vVarArr, f1 f1Var, int i9, x3.t tVar, int i10, int[] iArr2, androidx.compose.ui.layout.v.a aVar) {
        int i11 = iArr != null ? iArr[i6] : 0;
        for (int i12 = i7; i12 < i8; i12++) {
            androidx.compose.ui.layout.v vVar = vVarArr[i12];
            Intrinsics.checkNotNull(vVar);
            int iM = f1Var.m(vVar, i9, tVar, i10) + i11;
            if (f1Var.f()) {
                androidx.compose.ui.layout.v.a.K(aVar, vVar, iArr2[i12 - i7], iM, 0.0f, 4, null);
            } else {
                androidx.compose.ui.layout.v.a.K(aVar, vVar, iM, iArr2[i12 - i7], 0.0f, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.layout.z2
    default long a(int mainAxisMin, int crossAxisMin, int mainAxisMax, int crossAxisMax, boolean isPrioritizing) {
        return f() ? c3.a(isPrioritizing, mainAxisMin, crossAxisMin, mainAxisMax, crossAxisMax) : c0.b(isPrioritizing, mainAxisMin, crossAxisMin, mainAxisMax, crossAxisMax);
    }

    @Override // androidx.compose.foundation.layout.z2
    default void b(int mainAxisLayoutSize, @NotNull int[] childrenMainAxisSize, @NotNull int[] mainAxisPositions, @NotNull androidx.compose.ui.layout.m measureScope) {
        if (f()) {
            q().c(measureScope, mainAxisLayoutSize, childrenMainAxisSize, measureScope.getLayoutDirection(), mainAxisPositions);
        } else {
            n().b(measureScope, mainAxisLayoutSize, childrenMainAxisSize, mainAxisPositions);
        }
    }

    @Override // androidx.compose.foundation.layout.z2
    default int e(@NotNull androidx.compose.ui.layout.v vVar) {
        return f() ? vVar.M0() : vVar.P0();
    }

    boolean f();

    @Override // androidx.compose.foundation.layout.z2
    @NotNull
    default x2.e0 g(@NotNull final androidx.compose.ui.layout.v[] placeables, @NotNull androidx.compose.ui.layout.m measureScope, final int beforeCrossAxisAlignmentLine, @NotNull final int[] mainAxisPositions, int mainAxisLayoutSize, final int crossAxisLayoutSize, @Nullable final int[] crossAxisOffset, final int currentLineIndex, final int startIndex, final int endIndex) {
        int i6;
        int i7;
        if (f()) {
            i7 = mainAxisLayoutSize;
            i6 = crossAxisLayoutSize;
        } else {
            i6 = mainAxisLayoutSize;
            i7 = crossAxisLayoutSize;
        }
        final x3.t layoutDirection = f() ? x3.t.Ltr : measureScope.getLayoutDirection();
        return androidx.compose.ui.layout.m.s1(measureScope, i7, i6, null, new Function1() { // from class: androidx.compose.foundation.layout.e1
            public final Object invoke(Object obj) {
                return f1.r(crossAxisOffset, currentLineIndex, startIndex, endIndex, placeables, this, crossAxisLayoutSize, layoutDirection, beforeCrossAxisAlignmentLine, mainAxisPositions, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.foundation.layout.z2
    default int h(@NotNull androidx.compose.ui.layout.v vVar) {
        return f() ? vVar.P0() : vVar.M0();
    }

    @NotNull
    k0 l();

    default int m(@NotNull androidx.compose.ui.layout.v placeable, int crossAxisLayoutSize, @NotNull x3.t layoutDirection, int beforeCrossAxisAlignmentLine) {
        k0 k0VarL;
        RowColumnParentData rowColumnParentDataC = y2.c(placeable);
        if (rowColumnParentDataC == null || (k0VarL = rowColumnParentDataC.getCrossAxisAlignment()) == null) {
            k0VarL = l();
        }
        return k0VarL.a(crossAxisLayoutSize - e(placeable), layoutDirection, placeable, beforeCrossAxisAlignmentLine);
    }

    @NotNull
    j.m n();

    @NotNull
    j.e q();
}
