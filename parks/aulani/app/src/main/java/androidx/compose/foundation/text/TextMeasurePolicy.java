package androidx.compose.foundation.text;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: BasicText.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u0003¢\u0006\u0004\b\b\u0010\tJ)\u0010\n\u001a\u00020\u000b*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/text/TextMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "shouldMeasureLinks", "Lkotlin/Function0;", "", "placements", "", "Landroidx/compose/ui/geometry/Rect;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class TextMeasurePolicy implements MeasurePolicy {
    private final Function0<List<Rect>> placements;
    private final Function0<Boolean> shouldMeasureLinks;

    /* JADX INFO: renamed from: $r8$lambda$96bYqGI-DS1n8nFtKZAhJkBGY9k, reason: not valid java name */
    public static /* synthetic */ Unit m1655$r8$lambda$96bYqGIDS1n8nFtKZAhJkBGY9k(List r0, List r1, Placeable.PlacementScope r2) {
        return measure_3p2s80s$lambda$6(r0, r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TextMeasurePolicy(Function0<Boolean> r1, Function0<? extends List<Rect>> r2) {
        this.shouldMeasureLinks = r1;
        this.placements = r2;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public MeasureResult m1656measure3p2s80s(MeasureScope r21, List<? extends Measurable> r22, long r23) {
        ArrayList r2 = new ArrayList(r22.size());
        List<? extends Measurable> r3 = r22;
        int r4 = r3.size();
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L8;
        Measurable r7 = r22.get(r6);
        if ((r7.getParentData() instanceof TextRangeLayoutModifier) == true) goto L7;
        r2.add(r7);
    L7:
        r6 = r6 + 1;
        goto L3
    L8:
        ArrayList r5 = r2;
        List r8 = (List) this.placements.invoke();
        if (r8 == null) goto L20;
        ArrayList r9 = new ArrayList(r8.size());
        int r10 = r8.size();
        int r11 = 0;
    L11:
        if (r11 >= r10) goto L19;
        Rect r12 = (Rect) r8.get(r11);
        if (r12 == null) goto L15;
        Placeable r13 = ((Measurable) r5.get(r11)).measure-BRTryo0(ConstraintsKt.Constraints$default(0, (int) Math.floor(r12.getRight() - r12.getLeft()), 0, (int) Math.floor(r12.getBottom() - r12.getTop()), 5, null));
        int r14 = Math.round(r12.getLeft());
        Pair r15 = new Pair(r13, IntOffset.box-impl(IntOffset.constructor-impl((((long) Math.round(r12.getTop())) & 4294967295L) | (((long) r14) << 32))));
    L16:
        if (r15 == null) goto L18;
        r9.add(r15);
    L18:
        r11 = r11 + 1;
        goto L11
    L15:
        r15 = null;
        goto L16
    L19:
        final ArrayList r16 = r9;
    L21:
        ArrayList r17 = new ArrayList(r22.size());
        int r18 = r3.size();
        int r19 = 0;
    L22:
        if (r19 >= r18) goto L27;
        Measurable r20 = r22.get(r19);
        if ((r20.getParentData() instanceof TextRangeLayoutModifier) == false) goto L26;
        r17.add(r20);
    L26:
        r19 = r19 + 1;
        goto L22
    L27:
        final List r0 = BasicTextKt.access$measureWithTextRangeMeasureConstraints(r17, this.shouldMeasureLinks);
        return MeasureScope.layout$default(r21, Constraints.getMaxWidth-impl(r23), Constraints.getMaxHeight-impl(r23), null, new TextMeasurePolicy$$ExternalSyntheticLambda0(r16, r0), 4, null);
    L20:
        r16 = null;
        goto L21
    }

    private static final Unit measure_3p2s80s$lambda$6(List r21, List r22, Placeable.PlacementScope r23) {
        int r2 = 0;
        if (r21 == null) goto L7;
        int r3 = r21.size();
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L7;
        Pair r5 = (Pair) r21.get(r4);
        Placeable.PlacementScope.place-70tqf50$default(r23, (Placeable) r5.component1(), ((IntOffset) r5.component2()).unbox-impl(), 0.0f, 2, null);
        r4 = r4 + 1;
    L7:
        if (r22 == null) goto L16;
        int r0 = r22.size();
    L9:
        if (r2 >= r0) goto L16;
        Pair r6 = (Pair) r22.get(r2);
        Placeable r15 = (Placeable) r6.component1();
        Function0 r7 = (Function0) r6.component2();
        if (r7 == null) goto L13;
        long r8 = ((IntOffset) r7.invoke()).unbox-impl();
    L14:
        Placeable.PlacementScope.place-70tqf50$default(r23, r15, r8, 0.0f, 2, null);
        r2 = r2 + 1;
        goto L9
    L13:
        r8 = IntOffset.Companion.getZero-nOcc-ac();
    L16:
        return Unit.INSTANCE;
    }
}
