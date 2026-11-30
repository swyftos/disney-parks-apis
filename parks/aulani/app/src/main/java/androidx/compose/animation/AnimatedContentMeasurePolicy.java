package androidx.compose.animation;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntSize;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: AnimatedContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\b\u001a\u00020\t*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0012\u001a\u00020\u0013*\u00020\u00142\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\u0006\u0010\u0016\u001a\u00020\u0013H\u0016J\"\u0010\u0017\u001a\u00020\u0013*\u00020\u00142\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\u0006\u0010\u0018\u001a\u00020\u0013H\u0016J\"\u0010\u0019\u001a\u00020\u0013*\u00020\u00142\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\u0006\u0010\u0016\u001a\u00020\u0013H\u0016J\"\u0010\u001a\u001a\u00020\u0013*\u00020\u00142\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\u0006\u0010\u0018\u001a\u00020\u0013H\u0016R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001b"}, d2 = {"Landroidx/compose/animation/AnimatedContentMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "rootScope", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "<init>", "(Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;)V", "getRootScope", "()Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicWidth", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "height", "minIntrinsicHeight", "width", "maxIntrinsicWidth", "maxIntrinsicHeight", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class AnimatedContentMeasurePolicy implements MeasurePolicy {
    private final AnimatedContentTransitionScopeImpl<?> rootScope;

    public AnimatedContentMeasurePolicy(AnimatedContentTransitionScopeImpl<?> r1) {
        this.rootScope = r1;
    }

    public final AnimatedContentTransitionScopeImpl<?> getRootScope() {
        return this.rootScope;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public MeasureResult m105measure3p2s80s(MeasureScope r28, List<? extends Measurable> r29, long r30) {
        int r4 = r29.size();
        final AnimatedContentTransitionScopeImpl.ChildData[] r5 = new Placeable[r4];
        long r6 = IntSize.Companion.getZero-YbymL2g();
        List<? extends Measurable> r8 = r29;
        int r9 = r8.size();
        int r11 = 0;
    L3:
        AnimatedContentTransitionScopeImpl.ChildData r15 = null;
        int r10 = 1;
        if (r11 >= r9) goto L13;
        Measurable r12 = r29.get(r11);
        Object r13 = r12.getParentData();
        if ((r13 instanceof AnimatedContentTransitionScopeImpl.ChildData) == false) goto L8;
        r15 = (AnimatedContentTransitionScopeImpl.ChildData) r13;
    L8:
        if (r15 == null) goto L12;
        if (r15.isTarget() != true) goto L12;
        Placeable r7 = r12.measure-BRTryo0(r30);
        long r14 = IntSize.constructor-impl((((long) r7.getWidth()) << 32) | (((long) r7.getHeight()) & 4294967295L));
        Unit r16 = Unit.INSTANCE;
        r5[r11] = r7;
        r6 = r14;
    L12:
        r11 = r11 + 1;
        goto L3
    L13:
        int r17 = r8.size();
        int r18 = 0;
    L14:
        if (r18 >= r17) goto L20;
        Measurable r19 = r29.get(r18);
        if (r5[r18] != null) goto L18;
        r5[r18] = r19.measure-BRTryo0(r30);
    L18:
        r18 = r18 + 1;
        goto L14
    L20:
        if (r28.isLookingAhead() == false) goto L22;
        final int r1 = (int) (r6 >> 32);
    L44:
        if (r28.isLookingAhead() == false) goto L46;
        final int r110 = (int) (r6 & 4294967295L);
    L67:
        if (r28.isLookingAhead() == true) goto L70;
        this.rootScope.m130setMeasuredSizeozmzZPI$animation(IntSize.constructor-impl((((long) r1) << 32) | (((long) r110) & 4294967295L)));
    L70:
        return MeasureScope.layout$default(r28, r1, r110, null, new AnimatedContentMeasurePolicy$measure$3(r5, this, r1, r110), 4, null);
    L46:
        if (r4 == 0) goto L63;
        r15 = r5[0];
        int r2 = ArraysKt.getLastIndex(r5);
        if (r2 == 0) goto L63;
        if (r15 == null) goto L53;
        int r3 = r15.getHeight();
    L54:
        if (1 > r2) goto L63;
    L55:
        AnimatedContentTransitionScopeImpl.ChildData r20 = r5[r10];
        if (r20 == null) goto L58;
        int r21 = r20.getHeight();
    L59:
        if (r3 >= r21) goto L61;
        r15 = r20;
        r3 = r21;
    L61:
        if (r10 == r2) goto L63;
        r10 = r10 + 1;
        goto L55
    L58:
        r21 = 0;
        goto L59
    L53:
        r3 = 0;
    L63:
        if (r15 == null) goto L65;
        r110 = r15.getHeight();
        goto L67
    L65:
        r110 = 0;
        goto L67
    L22:
        if (r4 != 0) goto L24;
        AnimatedContentTransitionScopeImpl.ChildData r22 = null;
    L40:
        if (r22 == null) goto L42;
        r1 = r22.getWidth();
        goto L44
    L42:
        r1 = 0;
        goto L44
    L24:
        r22 = r5[0];
        int r23 = ArraysKt.getLastIndex(r5);
        if (r23 == 0) goto L40;
        if (r22 == null) goto L29;
        int r24 = r22.getWidth();
    L30:
        if (1 > r23) goto L40;
        int r25 = 1;
    L32:
        AnimatedContentTransitionScopeImpl.ChildData r26 = r5[r25];
        if (r26 == null) goto L35;
        int r111 = r26.getWidth();
    L36:
        if (r24 >= r111) goto L38;
        r22 = r26;
        r24 = r111;
    L38:
        if (r25 == r23) goto L40;
        r25 = r25 + 1;
        goto L32
    L35:
        r111 = 0;
        goto L36
    L29:
        r24 = 0;
        goto L30
    }

    public int minIntrinsicWidth(IntrinsicMeasureScope r5, List<? extends IntrinsicMeasurable> r6, int r7) {
        if (r6.isEmpty() == false) goto L5;
        Integer r4 = null;
    L12:
        Integer r8 = r4;
        if (r8 != null) goto L15;
        return 0;
    L15:
        return r8.intValue();
    L5:
        r4 = Integer.valueOf(r6.get(0).minIntrinsicWidth(r7));
        int r0 = CollectionsKt.getLastIndex(r6);
        int r1 = 1;
        if (1 > r0) goto L12;
    L7:
        Integer r2 = Integer.valueOf(r6.get(r1).minIntrinsicWidth(r7));
        if (r2.compareTo(r4) <= 0) goto L10;
        r4 = r2;
    L10:
        if (r1 == r0) goto L12;
        r1 = r1 + 1;
        goto L7
    }

    public int minIntrinsicHeight(IntrinsicMeasureScope r5, List<? extends IntrinsicMeasurable> r6, int r7) {
        if (r6.isEmpty() == false) goto L5;
        Integer r4 = null;
    L12:
        Integer r8 = r4;
        if (r8 != null) goto L15;
        return 0;
    L15:
        return r8.intValue();
    L5:
        r4 = Integer.valueOf(r6.get(0).minIntrinsicHeight(r7));
        int r0 = CollectionsKt.getLastIndex(r6);
        int r1 = 1;
        if (1 > r0) goto L12;
    L7:
        Integer r2 = Integer.valueOf(r6.get(r1).minIntrinsicHeight(r7));
        if (r2.compareTo(r4) <= 0) goto L10;
        r4 = r2;
    L10:
        if (r1 == r0) goto L12;
        r1 = r1 + 1;
        goto L7
    }

    public int maxIntrinsicWidth(IntrinsicMeasureScope r5, List<? extends IntrinsicMeasurable> r6, int r7) {
        if (r6.isEmpty() == false) goto L5;
        Integer r4 = null;
    L12:
        Integer r8 = r4;
        if (r8 != null) goto L15;
        return 0;
    L15:
        return r8.intValue();
    L5:
        r4 = Integer.valueOf(r6.get(0).maxIntrinsicWidth(r7));
        int r0 = CollectionsKt.getLastIndex(r6);
        int r1 = 1;
        if (1 > r0) goto L12;
    L7:
        Integer r2 = Integer.valueOf(r6.get(r1).maxIntrinsicWidth(r7));
        if (r2.compareTo(r4) <= 0) goto L10;
        r4 = r2;
    L10:
        if (r1 == r0) goto L12;
        r1 = r1 + 1;
        goto L7
    }

    public int maxIntrinsicHeight(IntrinsicMeasureScope r5, List<? extends IntrinsicMeasurable> r6, int r7) {
        if (r6.isEmpty() == false) goto L5;
        Integer r4 = null;
    L12:
        Integer r8 = r4;
        if (r8 != null) goto L15;
        return 0;
    L15:
        return r8.intValue();
    L5:
        r4 = Integer.valueOf(r6.get(0).maxIntrinsicHeight(r7));
        int r0 = CollectionsKt.getLastIndex(r6);
        int r1 = 1;
        if (1 > r0) goto L12;
    L7:
        Integer r2 = Integer.valueOf(r6.get(r1).maxIntrinsicHeight(r7));
        if (r2.compareTo(r4) <= 0) goto L10;
        r4 = r2;
    L10:
        if (r1 == r0) goto L12;
        r1 = r1 + 1;
        goto L7
    }
}
