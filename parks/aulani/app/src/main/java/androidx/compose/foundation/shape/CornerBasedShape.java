package androidx.compose.foundation.shape;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: compiled from: CornerBasedShape.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0004\b\u0019\u0010\u001aJ0\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H&J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/shape/CornerBasedShape;", "Landroidx/compose/ui/graphics/Shape;", "topStart", "Landroidx/compose/foundation/shape/CornerSize;", "topEnd", "bottomEnd", "bottomStart", "<init>", "(Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;)V", "getTopStart", "()Landroidx/compose/foundation/shape/CornerSize;", "getTopEnd", "getBottomEnd", "getBottomStart", "createOutline", "Landroidx/compose/ui/graphics/Outline;", "size", "Landroidx/compose/ui/geometry/Size;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "density", "Landroidx/compose/ui/unit/Density;", "createOutline-Pq9zytI", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/Outline;", "", "createOutline-LjSzlW0", "(JFFFFLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/graphics/Outline;", "copy", "all", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CornerBasedShape implements Shape {
    public static final int $stable = 0;
    private final CornerSize bottomEnd;
    private final CornerSize bottomStart;
    private final CornerSize topEnd;
    private final CornerSize topStart;

    static {
    }

    public abstract CornerBasedShape copy(CornerSize r1, CornerSize r2, CornerSize r3, CornerSize r4);

    /* JADX INFO: renamed from: createOutline-LjSzlW0 */
    public abstract Outline mo1430createOutlineLjSzlW0(long r1, float r3, float r4, float r5, float r6, LayoutDirection r7);

    public CornerBasedShape(CornerSize r1, CornerSize r2, CornerSize r3, CornerSize r4) {
        this.topStart = r1;
        this.topEnd = r2;
        this.bottomEnd = r3;
        this.bottomStart = r4;
    }

    public final CornerSize getTopStart() {
        return this.topStart;
    }

    public final CornerSize getTopEnd() {
        return this.topEnd;
    }

    public final CornerSize getBottomEnd() {
        return this.bottomEnd;
    }

    public final CornerSize getBottomStart() {
        return this.bottomStart;
    }

    /* JADX INFO: renamed from: createOutline-Pq9zytI, reason: not valid java name */
    public final Outline m1438createOutlinePq9zytI(long r11, LayoutDirection r13, Density r14) {
        float r4 = this.topStart.mo1439toPxTmRCtEA(r11, r14);
        float r5 = this.topEnd.mo1439toPxTmRCtEA(r11, r14);
        float r6 = this.bottomEnd.mo1439toPxTmRCtEA(r11, r14);
        float r3 = this.bottomStart.mo1439toPxTmRCtEA(r11, r14);
        float r7 = Size.getMinDimension-impl(r11);
        float r8 = r4 + r3;
        if (r8 <= r7) goto L5;
        float r9 = r7 / r8;
        r4 = r4 * r9;
        r3 = r3 * r9;
    L5:
        float r10 = r5 + r6;
        if (r10 <= r7) goto L9;
        float r12 = r7 / r10;
        r5 = r5 * r12;
        r6 = r6 * r12;
    L9:
        if (r4 >= 0.0f) goto L11;
    L17:
        boolean r15 = false;
    L18:
        if (r15 == true) goto L21;
        InlineClassHelperKt.throwIllegalArgumentException("Corner size in Px can't be negative(topStart = " + r4 + ", topEnd = " + r5 + ", bottomEnd = " + r6 + ", bottomStart = " + r3 + ")!");
    L21:
        return mo1430createOutlineLjSzlW0(r11, r4, r5, r6, r3, r13);
    L11:
        if (r5 < 0.0f) goto L17;
        if (r6 < 0.0f) goto L17;
        if (r3 < 0.0f) goto L17;
        r15 = true;
        goto L18
    }

    public static /* synthetic */ CornerBasedShape copy$default(CornerBasedShape r0, CornerSize r1, CornerSize r2, CornerSize r3, CornerSize r4, int r5, Object r6) {
        if (r6 != null) goto L18;
        if ((r5 & 1) == 0) goto L7;
        r1 = r0.topStart;
    L7:
        if ((r5 & 2) == 0) goto L10;
        r2 = r0.topEnd;
    L10:
        if ((r5 & 4) == 0) goto L13;
        r3 = r0.bottomEnd;
    L13:
        if ((r5 & 8) == 0) goto L16;
        r4 = r0.bottomStart;
    L16:
        return r0.copy(r1, r2, r3, r4);
    L18:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
    }

    public final CornerBasedShape copy(CornerSize r1) {
        return copy(r1, r1, r1, r1);
    }
}
