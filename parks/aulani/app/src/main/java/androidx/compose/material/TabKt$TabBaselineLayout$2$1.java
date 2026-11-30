package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.util.ListUtilsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tab.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class TabKt$TabBaselineLayout$2$1 implements MeasurePolicy {
    final /* synthetic */ Function2<Composer, Integer, Unit> $icon;
    final /* synthetic */ Function2<Composer, Integer, Unit> $text;

    public static /* synthetic */ Unit $r8$lambda$KsdAEEstqKoismKg0ss6lHYdXr4(Placeable r0, Placeable r1, MeasureScope r2, int r3, int r4, Integer r5, Integer r6, Placeable.PlacementScope r7) {
        return measure_3p2s80s$lambda$4(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    TabKt$TabBaselineLayout$2$1(Function2<? super Composer, ? super Integer, Unit> r1, Function2<? super Composer, ? super Integer, Unit> r2) {
        this.$text = r1;
        this.$icon = r2;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult m2544measure3p2s80s(final MeasureScope r18, List<? extends Measurable> r19, long r20) {
        int r4 = 0;
        Integer r5 = null;
        if (this.$text == null) goto L12;
        int r2 = r19.size();
        int r6 = 0;
    L5:
        if (r6 >= r2) goto L10;
        Measurable r7 = r19.get(r6);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r7), "text") == true) goto L8;
        r6 = r6 + 1;
        goto L5
    L8:
        final Placeable r3 = r7.measure-BRTryo0(Constraints.copy-Zbe2FdA$default(r20, 0, 0, 0, 0, 11, null));
    L14:
        if (this.$icon == null) goto L23;
        int r0 = r19.size();
        int r8 = 0;
    L16:
        if (r8 >= r0) goto L21;
        Measurable r9 = r19.get(r8);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r9), "icon") == true) goto L19;
        r8 = r8 + 1;
        goto L16
    L19:
        final Placeable r10 = r9.measure-BRTryo0(r20);
    L24:
        if (r3 == null) goto L26;
        int r1 = r3.getWidth();
    L27:
        if (r10 == null) goto L29;
        r4 = r10.getWidth();
    L29:
        final int r11 = Math.max(r1, r4);
        if (r3 == null) goto L33;
        if (r10 == null) goto L33;
        float r12 = TabKt.access$getLargeTabHeight$p();
    L34:
        final int r13 = r18.roundToPx-0680j_4(r12);
        if (r3 == null) goto L37;
        Integer r14 = Integer.valueOf(r3.get(AlignmentLineKt.getFirstBaseline()));
    L38:
        if (r3 == null) goto L40;
        r5 = Integer.valueOf(r3.get(AlignmentLineKt.getLastBaseline()));
    L40:
        final Integer r15 = r5;
        final Integer r16 = r14;
        return MeasureScope.layout$default(r18, r11, r13, null, new TabKt$TabBaselineLayout$2$1$$ExternalSyntheticLambda0(r3, r10, r18, r11, r13, r16, r15), 4, null);
    L37:
        r14 = null;
    L33:
        r12 = TabKt.access$getSmallTabHeight$p();
        goto L34
    L26:
        r1 = 0;
        goto L27
    L21:
        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    L23:
        r10 = null;
        goto L24
    L10:
        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    L12:
        r3 = null;
        goto L14
    }

    private static final Unit measure_3p2s80s$lambda$4(Placeable r1, Placeable r2, MeasureScope r3, int r4, int r5, Integer r6, Integer r7, Placeable.PlacementScope r8) {
        if (r1 == null) goto L6;
        if (r2 == null) goto L6;
        Intrinsics.checkNotNull(r6);
        int r9 = r6.intValue();
        Intrinsics.checkNotNull(r7);
        TabKt.access$placeTextAndIcon(r8, (Density) r3, r1, r2, r4, r5, r9, r7.intValue());
    L11:
        return Unit.INSTANCE;
    L6:
        if (r1 == null) goto L8;
        TabKt.access$placeTextOrIcon(r8, r1, r5);
        goto L11
    L8:
        if (r2 == null) goto L11;
        TabKt.access$placeTextOrIcon(r8, r2, r5);
        goto L11
    }
}
