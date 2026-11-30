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

/* JADX INFO: compiled from: SportsKabaddi.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sportsKabaddi", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SportsKabaddi", "Landroidx/compose/material/icons/Icons$Rounded;", "getSportsKabaddi", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SportsKabaddiKt {
    private static ImageVector _sportsKabaddi;

    static {
    }

    public static final ImageVector getSportsKabaddi(Icons.Rounded r20) {
        ImageVector r0 = _sportsKabaddi;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SportsKabaddi", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.5f, 2.38f);
        r12.moveToRelative(-2.0f, 0.0f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, true, true, 4.0f, 0.0f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, true, true, -4.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(24.0f, 10.88f);
        r15.verticalLineToRelative(-3.7f);
        r15.lineToRelative(-4.99f, -2.11f);
        r15.curveToRelative(-0.98f, -0.41f, -2.12f, -0.07f, -2.71f, 0.81f);
        r15.lineToRelative(0.0f, 0.0f);
        r15.lineToRelative(-1.0f, 1.6f);
        r15.curveToRelative(-0.67f, 1.18f, -1.91f, 2.06f, -3.41f, 2.32f);
        r15.lineToRelative(0.06f, 0.06f);
        r15.curveToRelative(0.69f, 0.69f, 1.52f, 1.07f, 2.46f, 1.17f);
        r15.curveToRelative(0.8f, -0.42f, 1.52f, -0.98f, 2.09f, -1.64f);
        r15.lineToRelative(0.6f, 3.0f);
        r15.lineToRelative(-1.16f, 1.1f);
        r15.lineTo(15.0f, 14.38f);
        r15.verticalLineToRelative(0.76f);
        r15.verticalLineToRelative(5.74f);
        r15.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r15.horizontalLineToRelative(0.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.verticalLineToRelative(-5.0f);
        r15.lineToRelative(2.1f, -2.0f);
        r15.lineToRelative(1.62f, 7.19f);
        r15.curveToRelative(0.11f, 0.47f, 0.53f, 0.81f, 1.02f, 0.81f);
        r15.horizontalLineToRelative(0.0f);
        r15.curveToRelative(0.66f, 0.0f, 1.15f, -0.6f, 1.02f, -1.24f);
        r15.lineToRelative(-1.94f, -9.76f);
        r15.lineToRelative(-0.62f, -3.1f);
        r15.lineToRelative(1.8f, 0.7f);
        r15.verticalLineToRelative(2.4f);
        r15.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r15.horizontalLineToRelative(0.0f);
        r15.curveTo(23.55f, 11.88f, 24.0f, 11.43f, 24.0f, 10.88f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(10.29f, 8.09f);
        r18.curveToRelative(0.22f, 0.15f, 0.47f, 0.24f, 0.72f, 0.29f);
        r18.curveToRelative(0.13f, 0.02f, 0.25f, 0.04f, 0.38f, 0.04f);
        r18.reflectiveCurveToRelative(0.26f, -0.01f, 0.38f, -0.04f);
        r18.curveToRelative(0.13f, -0.02f, 0.25f, -0.06f, 0.37f, -0.11f);
        r18.curveToRelative(0.24f, -0.1f, 0.47f, -0.24f, 0.66f, -0.44f);
        r18.curveToRelative(0.49f, -0.49f, 0.67f, -1.17f, 0.55f, -1.8f);
        r18.curveTo(13.28f, 5.66f, 13.1f, 5.29f, 12.8f, 5.0f);
        r18.curveToRelative(-0.19f, -0.19f, -0.42f, -0.34f, -0.66f, -0.44f);
        r18.curveToRelative(-0.12f, -0.05f, -0.24f, -0.09f, -0.37f, -0.11f);
        r18.reflectiveCurveToRelative(-0.25f, -0.04f, -0.38f, -0.04f);
        r18.curveToRelative(-0.12f, 0.0f, -0.23f, 0.01f, -0.35f, 0.03f);
        r18.curveToRelative(-0.14f, 0.02f, -0.28f, 0.06f, -0.41f, 0.11f);
        r18.curveTo(10.4f, 4.66f, 10.17f, 4.81f, 9.98f, 5.0f);
        r18.curveTo(9.68f, 5.29f, 9.5f, 5.66f, 9.43f, 6.03f);
        r18.curveToRelative(-0.12f, 0.63f, 0.06f, 1.31f, 0.55f, 1.8f);
        r18.curveTo(10.07f, 7.93f, 10.18f, 8.01f, 10.29f, 8.09f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r19 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(11.24f, 10.56f);
        r112.lineToRelative(-2.0f, -2.0f);
        r112.curveToRelative(-0.1f, -0.1f, -0.2f, -0.18f, -0.31f, -0.26f);
        r112.curveTo(8.71f, 8.16f, 8.46f, 8.06f, 8.21f, 8.02f);
        r112.curveTo(8.08f, 7.99f, 7.96f, 7.98f, 7.83f, 7.98f);
        r112.curveToRelative(-0.51f, 0.0f, -1.02f, 0.2f, -1.41f, 0.59f);
        r112.lineToRelative(-3.34f, 3.34f);
        r112.curveToRelative(-0.41f, 0.41f, -0.62f, 0.98f, -0.58f, 1.54f);
        r112.curveTo(2.5f, 13.63f, 2.54f, 13.82f, 2.61f, 14.0f);
        r112.lineToRelative(1.07f, 2.95f);
        r112.lineToRelative(-2.92f, 2.92f);
        r112.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r112.lineToRelative(0.0f, 0.0f);
        r112.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r112.lineToRelative(3.54f, -3.54f);
        r112.verticalLineToRelative(-2.22f);
        r112.lineTo(7.0f, 16.75f);
        r112.verticalLineToRelative(4.13f);
        r112.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r112.horizontalLineToRelative(0.0f);
        r112.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r112.verticalLineToRelative(-5.0f);
        r112.lineToRelative(-2.12f, -2.12f);
        r112.lineToRelative(2.36f, -2.36f);
        r112.lineToRelative(0.71f, 0.71f);
        r112.lineToRelative(0.0f, 0.0f);
        r112.curveToRelative(1.02f, 1.0f, 2.28f, 1.69f, 3.79f, 1.94f);
        r112.curveToRelative(0.64f, 0.11f, 1.21f, -0.45f, 1.16f, -1.1f);
        r112.verticalLineToRelative(0.0f);
        r112.curveToRelative(-0.03f, -0.48f, -0.4f, -0.87f, -0.87f, -0.94f);
        r112.curveTo(12.9f, 11.83f, 11.97f, 11.29f, 11.24f, 10.56f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r19, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sportsKabaddi = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
