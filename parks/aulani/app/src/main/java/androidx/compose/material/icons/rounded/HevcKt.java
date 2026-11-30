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

/* JADX INFO: compiled from: Hevc.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hevc", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Hevc", "Landroidx/compose/material/icons/Icons$Rounded;", "getHevc", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HevcKt {
    private static ImageVector _hevc;

    static {
    }

    public static final ImageVector getHevc(Icons.Rounded r19) {
        ImageVector r0 = _hevc;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Hevc", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.25f, 9.0f);
        r12.curveTo(5.84f, 9.0f, 5.5f, 9.34f, 5.5f, 9.75f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(9.75f);
        r12.curveTo(4.5f, 9.34f, 4.16f, 9.0f, 3.75f, 9.0f);
        r12.reflectiveCurveTo(3.0f, 9.34f, 3.0f, 9.75f);
        r12.verticalLineToRelative(4.5f);
        r12.curveTo(3.0f, 14.66f, 3.34f, 15.0f, 3.75f, 15.0f);
        r12.reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f);
        r12.verticalLineTo(12.5f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(1.75f);
        r12.curveTo(5.5f, 14.66f, 5.84f, 15.0f, 6.25f, 15.0f);
        r12.reflectiveCurveTo(7.0f, 14.66f, 7.0f, 14.25f);
        r12.verticalLineToRelative(-4.5f);
        r12.curveTo(7.0f, 9.34f, 6.66f, 9.0f, 6.25f, 9.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(10.75f, 10.5f);
        r15.curveToRelative(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        r15.curveTo(11.5f, 9.34f, 11.16f, 9.0f, 10.75f, 9.0f);
        r15.horizontalLineTo(9.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r15.verticalLineToRelative(4.0f);
        r15.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r15.horizontalLineToRelative(1.75f);
        r15.curveToRelative(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        r15.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r15.horizontalLineTo(9.5f);
        r15.verticalLineToRelative(-1.0f);
        r15.horizontalLineToRelative(1.25f);
        r15.curveToRelative(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        r15.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r15.horizontalLineTo(9.5f);
        r15.verticalLineToRelative(-0.5f);
        r15.horizontalLineTo(10.75f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(15.63f, 9.0f);
        r18.curveToRelative(-0.36f, 0.0f, -0.67f, 0.26f, -0.73f, 0.62f);
        r18.lineToRelative(-0.65f, 3.88f);
        r18.lineTo(13.6f, 9.62f);
        r18.curveTo(13.54f, 9.26f, 13.23f, 9.0f, 12.87f, 9.0f);
        r18.curveToRelative(-0.46f, 0.0f, -0.8f, 0.41f, -0.73f, 0.86f);
        r18.lineToRelative(0.65f, 3.91f);
        r18.curveToRelative(0.12f, 0.71f, 0.73f, 1.23f, 1.46f, 1.23f);
        r18.reflectiveCurveToRelative(1.34f, -0.52f, 1.46f, -1.23f);
        r18.lineToRelative(0.65f, -3.91f);
        r18.curveTo(16.43f, 9.41f, 16.08f, 9.0f, 15.63f, 9.0f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(19.5f, 10.5f);
        r112.curveToRelative(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        r112.horizontalLineToRelative(0.5f);
        r112.curveToRelative(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        r112.verticalLineTo(10.0f);
        r112.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r112.horizontalLineToRelative(-2.0f);
        r112.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r112.verticalLineToRelative(4.0f);
        r112.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r112.horizontalLineToRelative(2.0f);
        r112.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r112.verticalLineToRelative(-0.5f);
        r112.curveToRelative(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        r112.horizontalLineTo(20.0f);
        r112.curveToRelative(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        r112.horizontalLineToRelative(-1.0f);
        r112.verticalLineToRelative(-3.0f);
        r112.horizontalLineTo(19.5f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hevc = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
