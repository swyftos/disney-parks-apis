package androidx.compose.material;

import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathOperation;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J4\u0010\u0018\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001aH\u0002J\t\u0010\u001f\u001a\u00020\u0001HÆ\u0003J\t\u0010 \u001a\u00020\u0004HÆ\u0003J\u001d\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006*"}, d2 = {"Landroidx/compose/material/BottomAppBarCutoutShape;", "Landroidx/compose/ui/graphics/Shape;", "cutoutShape", "fabPlacement", "Landroidx/compose/material/FabPlacement;", "<init>", "(Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/FabPlacement;)V", "getCutoutShape", "()Landroidx/compose/ui/graphics/Shape;", "getFabPlacement", "()Landroidx/compose/material/FabPlacement;", "createOutline", "Landroidx/compose/ui/graphics/Outline;", "size", "Landroidx/compose/ui/geometry/Size;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "density", "Landroidx/compose/ui/unit/Density;", "createOutline-Pq9zytI", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/Outline;", "addCutoutShape", "", "Landroidx/compose/ui/graphics/Path;", "addRoundedEdges", "cutoutStartPosition", "", "cutoutEndPosition", "cutoutRadius", "roundedEdgeRadius", "verticalOffset", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class BottomAppBarCutoutShape implements Shape {
    private final Shape cutoutShape;
    private final FabPlacement fabPlacement;

    public static /* synthetic */ BottomAppBarCutoutShape copy$default(BottomAppBarCutoutShape r0, Shape r1, FabPlacement r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.cutoutShape;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.fabPlacement;
    L9:
        return r0.copy(r1, r2);
    }

    public final Shape component1() {
        return this.cutoutShape;
    }

    public final FabPlacement component2() {
        return this.fabPlacement;
    }

    public final BottomAppBarCutoutShape copy(Shape r1, FabPlacement r2) {
        return new BottomAppBarCutoutShape(r1, r2);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof BottomAppBarCutoutShape) == true) goto L8;
        return false;
    L8:
        BottomAppBarCutoutShape r6 = (BottomAppBarCutoutShape) r5;
        if (Intrinsics.areEqual(this.cutoutShape, r6.cutoutShape) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.areEqual(this.fabPlacement, r6.fabPlacement) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.cutoutShape.hashCode() * 31) + this.fabPlacement.hashCode();
    }

    public String toString() {
        return "BottomAppBarCutoutShape(cutoutShape=" + this.cutoutShape + ", fabPlacement=" + this.fabPlacement + ')';
    }

    public BottomAppBarCutoutShape(Shape r1, FabPlacement r2) {
        this.cutoutShape = r1;
        this.fabPlacement = r2;
    }

    public final Shape getCutoutShape() {
        return this.cutoutShape;
    }

    public final FabPlacement getFabPlacement() {
        return this.fabPlacement;
    }

    /* JADX INFO: renamed from: createOutline-Pq9zytI, reason: not valid java name */
    public Outline m2208createOutlinePq9zytI(long r6, LayoutDirection r8, Density r9) {
        Path r0 = AndroidPath_androidKt.Path();
        Path.addRect$default(r0, new Rect(0.0f, 0.0f, Float.intBitsToFloat((int) (r6 >> 32)), Float.intBitsToFloat((int) (r6 & 4294967295L))), null, 2, null);
        Path r7 = AndroidPath_androidKt.Path();
        addCutoutShape(r7, r8, r9);
        r7.op-N5in7k0(r0, r7, PathOperation.Companion.getDifference-b3I0S0c());
        return new Outline.Generic(r7);
    }

    private final void addCutoutShape(Path r15, LayoutDirection r16, Density r17) {
        float r3 = r17.toPx-0680j_4(AppBarKt.access$getBottomAppBarCutoutOffset$p());
        float r5 = 2 * r3;
        float r4 = this.fabPlacement.getWidth() + r5;
        float r6 = this.fabPlacement.getHeight() + r5;
        long r7 = Size.constructor-impl((Float.floatToRawIntBits(r4) << 32) | (((long) Float.floatToRawIntBits(r6)) & 4294967295L));
        float r8 = this.fabPlacement.getLeft() - r3;
        float r9 = Float.intBitsToFloat((int) (r7 >> 32)) + r8;
        float r10 = Float.intBitsToFloat((int) (r7 & 4294967295L)) / 2.0f;
        OutlineKt.addOutline(r15, this.cutoutShape.createOutline-Pq9zytI(r7, r16, r17));
        r15.translate-k-4lQ0M(Offset.constructor-impl((Float.floatToRawIntBits(r8) << 32) | (((long) Float.floatToRawIntBits(-r10)) & 4294967295L)));
        if (Intrinsics.areEqual(this.cutoutShape, RoundedCornerShapeKt.getCircleShape()) == false) goto L6;
        addRoundedEdges(r15, r8, r9, r10, r17.toPx-0680j_4(AppBarKt.access$getBottomAppBarRoundedEdgeRadius$p()), 0.0f);
        return;
    }

    private final void addRoundedEdges(Path r5, float r6, float r7, float r8, float r9, float r10) {
        float r4 = -((float) Math.sqrt((r8 * r8) - (r10 * r10)));
        float r0 = r8 + r4;
        float r1 = r6 + r0;
        float r2 = r7 - r0;
        Pair<Float, Float> r11 = AppBarKt.calculateRoundedEdgeIntercept(r4 - 1.0f, r10, r8);
        float r3 = ((Number) r11.component1()).floatValue() + r8;
        float r12 = ((Number) r11.component2()).floatValue() - r10;
        float r13 = r1 - r9;
        r5.moveTo(r13, 0.0f);
        r5.quadraticTo(r1 - 1.0f, 0.0f, r6 + r3, r12);
        r5.lineTo(r7 - r3, r12);
        r5.quadraticTo(r2 + 1.0f, 0.0f, r9 + r2, 0.0f);
        r5.close();
    }
}
