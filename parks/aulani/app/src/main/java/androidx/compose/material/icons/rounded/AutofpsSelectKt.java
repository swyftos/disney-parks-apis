package androidx.compose.material.icons.rounded;

import androidx.compose.material.icons.Icons;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutofpsSelect.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_autofpsSelect", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AutofpsSelect", "Landroidx/compose/material/icons/Icons$Rounded;", "getAutofpsSelect", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AutofpsSelectKt {
    private static ImageVector _autofpsSelect;

    static {
    }

    public static final ImageVector getAutofpsSelect(Icons.Rounded r19) {
        ImageVector r0 = _autofpsSelect;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AutofpsSelect", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(12.03f, 6.3f);
        r2.lineToRelative(-0.06f, 0.0f);
        r2.lineToRelative(-1.02f, 2.89f);
        r2.lineToRelative(2.1f, 0.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(4.0f, 22.0f);
        r14.lineTo(4.0f, 22.0f);
        r14.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r14.verticalLineToRelative(-3.0f);
        r14.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r14.horizontalLineToRelative(0.0f);
        r14.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r14.verticalLineToRelative(3.0f);
        r14.curveTo(3.0f, 21.55f, 3.45f, 22.0f, 4.0f, 22.0f);
        r14.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r17 = new PathBuilder();
        r17.moveTo(12.0f, 15.0f);
        r17.curveToRelative(3.31f, 0.0f, 6.0f, -2.69f, 6.0f, -6.0f);
        r17.reflectiveCurveToRelative(-2.69f, -6.0f, -6.0f, -6.0f);
        r17.reflectiveCurveTo(6.0f, 5.69f, 6.0f, 9.0f);
        r17.reflectiveCurveTo(8.69f, 15.0f, 12.0f, 15.0f);
        r17.close();
        r17.moveTo(12.0f, 5.0f);
        r17.lineTo(12.0f, 5.0f);
        r17.curveToRelative(0.38f, 0.0f, 0.71f, 0.23f, 0.85f, 0.59f);
        r17.lineToRelative(2.12f, 5.65f);
        r17.curveToRelative(0.14f, 0.37f, -0.13f, 0.76f, -0.53f, 0.76f);
        r17.horizontalLineToRelative(0.0f);
        r17.curveToRelative(-0.24f, 0.0f, -0.45f, -0.15f, -0.53f, -0.38f);
        r17.lineToRelative(-0.49f, -1.41f);
        r17.horizontalLineToRelative(-2.83f);
        r17.lineToRelative(-0.5f, 1.41f);
        r17.curveTo(10.01f, 11.85f, 9.8f, 12.0f, 9.56f, 12.0f);
        r17.horizontalLineToRelative(0.0f);
        r17.curveToRelative(-0.39f, 0.0f, -0.67f, -0.39f, -0.53f, -0.76f);
        r17.lineToRelative(2.12f, -5.65f);
        r17.curveTo(11.29f, 5.23f, 11.62f, 5.0f, 12.0f, 5.0f);
        r17.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r17.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(8.0f, 22.0f);
        r112.lineTo(8.0f, 22.0f);
        r112.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r112.verticalLineToRelative(-3.0f);
        r112.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r112.horizontalLineToRelative(0.0f);
        r112.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r112.verticalLineToRelative(3.0f);
        r112.curveTo(7.0f, 21.55f, 7.45f, 22.0f, 8.0f, 22.0f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r20 = VectorKt.getDefaultFillType();
        Brush r21 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(12.0f, 22.0f);
        r115.lineTo(12.0f, 22.0f);
        r115.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r115.verticalLineToRelative(-3.0f);
        r115.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r115.horizontalLineToRelative(0.0f);
        r115.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r115.verticalLineToRelative(3.0f);
        r115.curveTo(11.0f, 21.55f, 11.45f, 22.0f, 12.0f, 22.0f);
        r115.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r20, "", r21, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r22 = VectorKt.getDefaultFillType();
        Brush r23 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r116 = StrokeCap.Companion.getButt-KaPHkGw();
        int r117 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r118 = new PathBuilder();
        r118.moveTo(15.0f, 18.0f);
        r118.verticalLineToRelative(3.0f);
        r118.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r118.horizontalLineToRelative(4.0f);
        r118.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r118.verticalLineToRelative(-3.0f);
        r118.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r118.horizontalLineToRelative(-4.0f);
        r118.curveTo(15.45f, 17.0f, 15.0f, 17.45f, 15.0f, 18.0f);
        r118.close();
        ImageVector r24 = ImageVector.Builder.addPath-oIyEayM$default(r1, r118.getNodes(), r22, "", r23, 1.0f, null, 1.0f, 1.0f, r116, r117, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _autofpsSelect = r24;
        Intrinsics.checkNotNull(r24);
        return r24;
    }
}
