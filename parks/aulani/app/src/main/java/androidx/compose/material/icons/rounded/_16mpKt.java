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

/* JADX INFO: compiled from: _16mp.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"__16mp", "Landroidx/compose/ui/graphics/vector/ImageVector;", "_16mp", "Landroidx/compose/material/icons/Icons$Rounded;", "get_16mp", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class _16mpKt {
    private static ImageVector __16mp;

    static {
    }

    public static final ImageVector get_16mp(Icons.Rounded r19) {
        ImageVector r0 = __16mp;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded._16mp", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(13.5f, 9.0f);
        r2.horizontalLineToRelative(1.5f);
        r2.verticalLineToRelative(1.5f);
        r2.horizontalLineToRelative(-1.5f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(15.0f, 14.0f);
        r7.horizontalLineToRelative(1.5f);
        r7.verticalLineToRelative(1.5f);
        r7.horizontalLineToRelative(-1.5f);
        r7.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r8 = VectorKt.getDefaultFillType();
        Brush r9 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r14 = StrokeCap.Companion.getButt-KaPHkGw();
        int r15 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r16 = new PathBuilder();
        r16.moveTo(19.0f, 3.0f);
        r16.horizontalLineTo(5.0f);
        r16.curveTo(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        r16.verticalLineToRelative(14.0f);
        r16.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r16.horizontalLineToRelative(14.0f);
        r16.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r16.verticalLineTo(5.0f);
        r16.curveTo(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        r16.close();
        r16.moveTo(7.75f, 5.5f);
        r16.horizontalLineTo(9.0f);
        r16.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r16.verticalLineToRelative(4.25f);
        r16.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r16.reflectiveCurveTo(8.5f, 11.16f, 8.5f, 10.75f);
        r16.verticalLineTo(7.0f);
        r16.horizontalLineTo(7.75f);
        r16.curveTo(7.34f, 7.0f, 7.0f, 6.66f, 7.0f, 6.25f);
        r16.reflectiveCurveTo(7.34f, 5.5f, 7.75f, 5.5f);
        r16.close();
        r16.moveTo(12.5f, 17.75f);
        r16.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r16.reflectiveCurveTo(11.0f, 18.16f, 11.0f, 17.75f);
        r16.verticalLineTo(14.0f);
        r16.horizontalLineToRelative(-1.0f);
        r16.verticalLineToRelative(2.25f);
        r16.curveTo(10.0f, 16.66f, 9.66f, 17.0f, 9.25f, 17.0f);
        r16.reflectiveCurveTo(8.5f, 16.66f, 8.5f, 16.25f);
        r16.verticalLineTo(14.0f);
        r16.horizontalLineToRelative(-1.0f);
        r16.verticalLineToRelative(3.75f);
        r16.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r16.reflectiveCurveTo(6.0f, 18.16f, 6.0f, 17.75f);
        r16.verticalLineTo(13.5f);
        r16.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r16.horizontalLineToRelative(4.5f);
        r16.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r16.verticalLineTo(17.75f);
        r16.close();
        r16.moveTo(12.0f, 10.5f);
        r16.verticalLineToRelative(-4.0f);
        r16.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r16.horizontalLineToRelative(2.75f);
        r16.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r16.reflectiveCurveTo(16.16f, 7.0f, 15.75f, 7.0f);
        r16.horizontalLineTo(13.5f);
        r16.verticalLineToRelative(1.0f);
        r16.horizontalLineToRelative(2.0f);
        r16.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r16.verticalLineToRelative(1.5f);
        r16.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r16.horizontalLineTo(13.0f);
        r16.curveTo(12.45f, 11.5f, 12.0f, 11.05f, 12.0f, 10.5f);
        r16.close();
        r16.moveTo(18.0f, 16.0f);
        r16.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r16.horizontalLineToRelative(-2.0f);
        r16.verticalLineToRelative(0.75f);
        r16.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r16.reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f);
        r16.verticalLineTo(13.5f);
        r16.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r16.horizontalLineTo(17.0f);
        r16.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r16.verticalLineTo(16.0f);
        r16.close();
        ImageVector r17 = ImageVector.Builder.addPath-oIyEayM$default(r1, r16.getNodes(), r8, "", r9, 1.0f, null, 1.0f, 1.0f, r14, r15, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        __16mp = r17;
        Intrinsics.checkNotNull(r17);
        return r17;
    }
}
