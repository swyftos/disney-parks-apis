package androidx.compose.foundation.shape;

import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoundedCornerShape.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/shape/RoundedCornerShape;", "Landroidx/compose/foundation/shape/CornerBasedShape;", "topStart", "Landroidx/compose/foundation/shape/CornerSize;", "topEnd", "bottomEnd", "bottomStart", "<init>", "(Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;)V", "createOutline", "Landroidx/compose/ui/graphics/Outline;", "size", "Landroidx/compose/ui/geometry/Size;", "", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "createOutline-LjSzlW0", "(JFFFFLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/graphics/Outline;", "copy", "toString", "", "equals", "", "other", "", "hashCode", "", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RoundedCornerShape extends CornerBasedShape {
    public static final int $stable = 0;

    static {
    }

    @Override // androidx.compose.foundation.shape.CornerBasedShape
    public /* bridge */ /* synthetic */ CornerBasedShape copy(CornerSize r1, CornerSize r2, CornerSize r3, CornerSize r4) {
        return copy(r1, r2, r3, r4);
    }

    public RoundedCornerShape(CornerSize r1, CornerSize r2, CornerSize r3, CornerSize r4) {
        super(r1, r2, r3, r4);
    }

    @Override // androidx.compose.foundation.shape.CornerBasedShape
    /* JADX INFO: renamed from: createOutline-LjSzlW0 */
    public Outline mo1430createOutlineLjSzlW0(long r19, float r21, float r22, float r23, float r24, LayoutDirection r25) {
        if ((((r21 + r22) + r23) + r24) == 0.0f) goto L5;
        Rect r2 = SizeKt.toRect-uvyYCjk(r19);
        if (r25 != LayoutDirection.Ltr) goto L9;
        float r3 = r21;
    L10:
        long r4 = CornerRadius.constructor-impl((Float.floatToRawIntBits(r3) << 32) | (((long) Float.floatToRawIntBits(r3)) & 4294967295L));
        if (r25 != LayoutDirection.Ltr) goto L13;
        float r6 = r22;
    L14:
        long r10 = Float.floatToRawIntBits(r6);
        long r7 = CornerRadius.constructor-impl((((long) Float.floatToRawIntBits(r6)) & 4294967295L) | (r10 << 32));
        if (r25 != LayoutDirection.Ltr) goto L17;
        float r11 = r23;
    L18:
        long r12 = CornerRadius.constructor-impl((Float.floatToRawIntBits(r11) << 32) | (Float.floatToRawIntBits(r11) & 4294967295L));
        if (r25 != LayoutDirection.Ltr) goto L21;
        float r0 = r24;
    L22:
        long r13 = Float.floatToRawIntBits(r0);
        return new Outline.Rounded(RoundRectKt.RoundRect-ZAM2FJo(r2, r4, r7, r12, CornerRadius.constructor-impl((4294967295L & ((long) Float.floatToRawIntBits(r0))) | (r13 << 32))));
    L21:
        r0 = r23;
        goto L22
    L17:
        r11 = r24;
        goto L18
    L13:
        r6 = r21;
        goto L14
    L9:
        r3 = r22;
        goto L10
    L5:
        return new Outline.Rectangle(SizeKt.toRect-uvyYCjk(r19));
    }

    @Override // androidx.compose.foundation.shape.CornerBasedShape
    public RoundedCornerShape copy(CornerSize r1, CornerSize r2, CornerSize r3, CornerSize r4) {
        return new RoundedCornerShape(r1, r2, r3, r4);
    }

    public String toString() {
        return "RoundedCornerShape(topStart = " + getTopStart() + ", topEnd = " + getTopEnd() + ", bottomEnd = " + getBottomEnd() + ", bottomStart = " + getBottomStart() + ')';
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoundedCornerShape) == true) goto L8;
        return false;
    L8:
        RoundedCornerShape r6 = (RoundedCornerShape) r5;
        if (Intrinsics.areEqual(getTopStart(), r6.getTopStart()) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.areEqual(getTopEnd(), r6.getTopEnd()) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.areEqual(getBottomEnd(), r6.getBottomEnd()) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.areEqual(getBottomStart(), r6.getBottomStart()) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((getTopStart().hashCode() * 31) + getTopEnd().hashCode()) * 31) + getBottomEnd().hashCode()) * 31) + getBottomStart().hashCode();
    }
}
