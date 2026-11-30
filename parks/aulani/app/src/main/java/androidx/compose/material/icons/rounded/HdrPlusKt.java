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

/* JADX INFO: compiled from: HdrPlus.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hdrPlus", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HdrPlus", "Landroidx/compose/material/icons/Icons$Rounded;", "getHdrPlus", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HdrPlusKt {
    private static ImageVector _hdrPlus;

    static {
    }

    public static final ImageVector getHdrPlus(Icons.Rounded r19) {
        ImageVector r0 = _hdrPlus;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.HdrPlus", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(8.5f, 14.5f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(1.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(14.5f, 7.5f);
        r7.horizontalLineToRelative(1.5f);
        r7.verticalLineToRelative(3.0f);
        r7.horizontalLineToRelative(-1.5f);
        r7.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r8 = VectorKt.getDefaultFillType();
        Brush r9 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r14 = StrokeCap.Companion.getButt-KaPHkGw();
        int r15 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r16 = new PathBuilder();
        r16.moveTo(12.0f, 2.0f);
        r16.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r16.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
        r16.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r16.reflectiveCurveTo(17.52f, 2.0f, 12.0f, 2.0f);
        r16.close();
        r16.moveTo(12.0f, 15.5f);
        r16.curveToRelative(0.0f, 0.6f, -0.4f, 1.1f, -0.9f, 1.4f);
        r16.lineToRelative(0.49f, 1.13f);
        r16.curveToRelative(0.2f, 0.46f, -0.14f, 0.97f, -0.64f, 0.97f);
        r16.horizontalLineToRelative(0.0f);
        r16.curveToRelative(-0.27f, 0.0f, -0.52f, -0.16f, -0.63f, -0.41f);
        r16.lineTo(9.6f, 17.0f);
        r16.horizontalLineTo(8.5f);
        r16.verticalLineToRelative(1.31f);
        r16.curveTo(8.5f, 18.69f, 8.19f, 19.0f, 7.81f, 19.0f);
        r16.horizontalLineTo(7.69f);
        r16.curveTo(7.31f, 19.0f, 7.0f, 18.69f, 7.0f, 18.31f);
        r16.verticalLineTo(14.0f);
        r16.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r16.horizontalLineToRelative(2.5f);
        r16.curveToRelative(0.82f, 0.0f, 1.5f, 0.68f, 1.5f, 1.5f);
        r16.verticalLineTo(15.5f);
        r16.close();
        r16.moveTo(11.25f, 12.0f);
        r16.lineTo(11.25f, 12.0f);
        r16.curveToRelative(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        r16.verticalLineTo(9.5f);
        r16.horizontalLineToRelative(-2.0f);
        r16.verticalLineToRelative(1.75f);
        r16.curveTo(8.5f, 11.66f, 8.16f, 12.0f, 7.75f, 12.0f);
        r16.horizontalLineToRelative(0.0f);
        r16.curveTo(7.34f, 12.0f, 7.0f, 11.66f, 7.0f, 11.25f);
        r16.verticalLineToRelative(-4.5f);
        r16.curveTo(7.0f, 6.34f, 7.34f, 6.0f, 7.75f, 6.0f);
        r16.horizontalLineToRelative(0.0f);
        r16.curveTo(8.16f, 6.0f, 8.5f, 6.34f, 8.5f, 6.75f);
        r16.verticalLineTo(8.0f);
        r16.horizontalLineToRelative(2.0f);
        r16.verticalLineTo(6.75f);
        r16.curveTo(10.5f, 6.34f, 10.84f, 6.0f, 11.25f, 6.0f);
        r16.horizontalLineToRelative(0.0f);
        r16.curveTo(11.66f, 6.0f, 12.0f, 6.34f, 12.0f, 6.75f);
        r16.verticalLineToRelative(4.5f);
        r16.curveTo(12.0f, 11.66f, 11.66f, 12.0f, 11.25f, 12.0f);
        r16.close();
        r16.moveTo(16.75f, 16.0f);
        r16.horizontalLineTo(16.0f);
        r16.verticalLineToRelative(0.75f);
        r16.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r16.horizontalLineToRelative(0.0f);
        r16.curveToRelative(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        r16.verticalLineTo(16.0f);
        r16.horizontalLineToRelative(-0.75f);
        r16.curveTo(13.34f, 16.0f, 13.0f, 15.66f, 13.0f, 15.25f);
        r16.verticalLineToRelative(0.0f);
        r16.curveToRelative(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        r16.horizontalLineToRelative(0.75f);
        r16.verticalLineToRelative(-0.75f);
        r16.curveToRelative(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        r16.horizontalLineToRelative(0.0f);
        r16.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r16.verticalLineToRelative(0.74f);
        r16.horizontalLineToRelative(0.75f);
        r16.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r16.verticalLineToRelative(0.01f);
        r16.curveTo(17.5f, 15.66f, 17.16f, 16.0f, 16.75f, 16.0f);
        r16.close();
        r16.moveTo(17.5f, 10.5f);
        r16.curveToRelative(0.0f, 0.82f, -0.67f, 1.5f, -1.5f, 1.5f);
        r16.horizontalLineToRelative(-2.5f);
        r16.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r16.verticalLineToRelative(-5.0f);
        r16.curveTo(13.0f, 6.22f, 13.22f, 6.0f, 13.5f, 6.0f);
        r16.horizontalLineTo(16.0f);
        r16.curveToRelative(0.83f, 0.0f, 1.5f, 0.68f, 1.5f, 1.5f);
        r16.verticalLineTo(10.5f);
        r16.close();
        ImageVector r17 = ImageVector.Builder.addPath-oIyEayM$default(r1, r16.getNodes(), r8, "", r9, 1.0f, null, 1.0f, 1.0f, r14, r15, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hdrPlus = r17;
        Intrinsics.checkNotNull(r17);
        return r17;
    }
}
