package androidx.compose.material;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: AlertDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class AlertDialogKt$AlertDialogFlowRow$1$1 implements MeasurePolicy {
    final /* synthetic */ float $crossAxisSpacing;
    final /* synthetic */ float $mainAxisSpacing;

    public static /* synthetic */ Unit $r8$lambda$Fg78qUnCIisF7u_K4Aiq2tvcEHs(List r0, MeasureScope r1, float r2, int r3, List r4, Placeable.PlacementScope r5) {
        return measure_3p2s80s$lambda$4(r0, r1, r2, r3, r4, r5);
    }

    AlertDialogKt$AlertDialogFlowRow$1$1(float r1, float r2) {
        this.$mainAxisSpacing = r1;
        this.$crossAxisSpacing = r2;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult m2162measure3p2s80s(final MeasureScope r28, List<? extends Measurable> r29, long r30) {
        List<? extends Measurable> r1 = r29;
        final ArrayList r3 = new ArrayList();
        ArrayList r8 = new ArrayList();
        final ArrayList r10 = new ArrayList();
        Ref.IntRef r11 = new Ref.IntRef();
        Ref.IntRef r4 = new Ref.IntRef();
        ArrayList r7 = new ArrayList();
        Ref.IntRef r12 = new Ref.IntRef();
        Ref.IntRef r9 = new Ref.IntRef();
        long r5 = ConstraintsKt.Constraints$default(0, Constraints.getMaxWidth-impl(r30), 0, 0, 13, null);
        float r15 = this.$mainAxisSpacing;
        float r2 = this.$crossAxisSpacing;
        int r13 = r1.size();
        int r14 = 0;
    L3:
        if (r14 >= r13) goto L13;
        Placeable r18 = r1.get(r14).measure-BRTryo0(r5);
        int r6 = r13;
        int r19 = r14;
        Ref.IntRef r16 = r12;
        ArrayList r17 = r7;
        long r110 = r5;
        if (measure_3p2s80s$canAddToCurrentSequence(r17, r16, r28, r15, r30, r18) == true) goto L7;
        float r20 = r2;
        measure_3p2s80s$startNewSequence(r3, r4, r28, r20, r17, r8, r9, r10, r11, r16);
        r17 = r17;
    L9:
        if (r17.isEmpty() == true) goto L12;
        r16.element += r28.roundToPx-0680j_4(r15);
    L12:
        r17.add(r18);
        r16.element += r18.getWidth();
        r9.element = Math.max(r9.element, r18.getHeight());
        r14 = r19 + 1;
        r2 = r20;
        r7 = r17;
        r12 = r16;
        r5 = r110;
        r13 = r6;
        r1 = r29;
        goto L3
    L7:
        r20 = r2;
        goto L9
    L13:
        Ref.IntRef r111 = r12;
        ArrayList r112 = r7;
        if (r112.isEmpty() == true) goto L17;
        measure_3p2s80s$startNewSequence(r3, r4, r28, this.$crossAxisSpacing, r112, r8, r9, r10, r11, r111);
    L17:
        if (Constraints.getMaxWidth-impl(r30) == Integer.MAX_VALUE) goto L19;
        int r21 = Constraints.getMaxWidth-impl(r30);
    L20:
        final int r22 = r21;
        int r23 = Math.max(r4.element, Constraints.getMinHeight-impl(r30));
        final float r24 = this.$mainAxisSpacing;
        return MeasureScope.layout$default(r28, r22, r23, null, new AlertDialogKt$AlertDialogFlowRow$1$1$$ExternalSyntheticLambda0(r3, r28, r24, r22, r10), 4, null);
    L19:
        r21 = Math.max(r11.element, Constraints.getMinWidth-impl(r30));
        goto L20
    }

    private static final boolean measure_3p2s80s$canAddToCurrentSequence(List<Placeable> r0, Ref.IntRef r1, MeasureScope r2, float r3, long r4, Placeable r6) {
        if (r0.isEmpty() == false) goto L5;
        return true;
    L5:
        if (((r1.element + r2.roundToPx-0680j_4(r3)) + r6.getWidth()) <= Constraints.getMaxWidth-impl(r4)) goto L11;
        return false;
    L11:
        return true;
    }

    private static final void measure_3p2s80s$startNewSequence(List<List<Placeable>> r1, Ref.IntRef r2, MeasureScope r3, float r4, List<Placeable> r5, List<Integer> r6, Ref.IntRef r7, List<Integer> r8, Ref.IntRef r9, Ref.IntRef r10) {
        if (r1.isEmpty() == true) goto L5;
        r2.element += r3.roundToPx-0680j_4(r4);
    L5:
        r1.add(0, CollectionsKt.toList(r5));
        r6.add(Integer.valueOf(r7.element));
        r8.add(Integer.valueOf(r2.element));
        r2.element += r7.element;
        r9.element = Math.max(r9.element, r10.element);
        r5.clear();
        r10.element = 0;
        r7.element = 0;
    }

    private static final Unit measure_3p2s80s$lambda$4(List r17, MeasureScope r18, float r19, int r20, List r21, Placeable.PlacementScope r22) {
        int r1 = r17.size();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L16;
        List r4 = (List) r17.get(r3);
        int r5 = r4.size();
        int[] r6 = new int[r5];
        int r7 = 0;
    L5:
        if (r7 >= r5) goto L11;
        int r8 = ((Placeable) r4.get(r7)).getWidth();
        if (r7 >= CollectionsKt.getLastIndex(r4)) goto L9;
        int r9 = r18.roundToPx-0680j_4(r19);
    L10:
        r6[r7] = r8 + r9;
        r7 = r7 + 1;
        goto L5
    L9:
        r9 = 0;
        goto L10
    L11:
        int[] r10 = new int[r5];
        Arrangement.INSTANCE.getBottom().arrange((Density) r18, r20, r6, r10);
        int r11 = r4.size();
        int r12 = 0;
    L12:
        if (r12 >= r11) goto L14;
        Placeable.PlacementScope.place$default(r22, (Placeable) r4.get(r12), r10[r12], ((Number) r21.get(r3)).intValue(), 0.0f, 4, null);
        r12 = r12 + 1;
        goto L12
    L14:
        r3 = r3 + 1;
        goto L3
    L16:
        return Unit.INSTANCE;
    }
}
