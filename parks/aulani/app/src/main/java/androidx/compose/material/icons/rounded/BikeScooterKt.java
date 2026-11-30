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

/* JADX INFO: compiled from: BikeScooter.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_bikeScooter", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BikeScooter", "Landroidx/compose/material/icons/Icons$Rounded;", "getBikeScooter", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BikeScooterKt {
    private static ImageVector _bikeScooter;

    static {
    }

    public static final ImageVector getBikeScooter(Icons.Rounded r19) {
        ImageVector r0 = _bikeScooter;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.BikeScooter", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.0f, 14.0f);
        r12.horizontalLineToRelative(0.74f);
        r12.lineTo(8.82f, 5.56f);
        r12.curveTo(8.61f, 4.65f, 7.8f, 4.0f, 6.87f, 4.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(3.45f, 4.0f, 3.0f, 4.45f, 3.0f, 5.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(2.87f);
        r12.lineToRelative(1.42f, 6.25f);
        r12.curveToRelative(0.0f, 0.0f, -0.01f, 0.0f, -0.01f, 0.0f);
        r12.curveTo(6.12f, 12.9f, 4.47f, 14.73f, 4.09f, 17.0f);
        r12.horizontalLineTo(0.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveTo(6.0f, 15.79f, 7.79f, 14.0f, 10.0f, 14.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(18.75f, 8.0f);
        r15.lineToRelative(-0.56f, 0.0f);
        r15.lineToRelative(-1.35f, -3.69f);
        r15.curveTo(16.55f, 3.52f, 15.8f, 3.0f, 14.96f, 3.0f);
        r15.horizontalLineTo(12.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r15.verticalLineToRelative(0.0f);
        r15.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r15.horizontalLineToRelative(2.96f);
        r15.lineToRelative(1.1f, 3.0f);
        r15.horizontalLineTo(10.4f);
        r15.lineToRelative(0.46f, 2.0f);
        r15.horizontalLineTo(15.0f);
        r15.curveToRelative(-0.43f, 0.58f, -0.75f, 1.25f, -0.9f, 2.0f);
        r15.horizontalLineToRelative(-2.79f);
        r15.lineToRelative(0.46f, 2.0f);
        r15.horizontalLineToRelative(2.33f);
        r15.curveToRelative(0.44f, 2.23f, 2.31f, 3.88f, 4.65f, 3.99f);
        r15.curveToRelative(3.16f, 0.15f, 5.88f, -2.83f, 5.12f, -6.1f);
        r15.curveTo(23.34f, 9.57f, 21.13f, 8.0f, 18.75f, 8.0f);
        r15.close();
        r15.moveTo(18.88f, 16.0f);
        r15.curveToRelative(-1.54f, -0.06f, -2.84f, -1.37f, -2.88f, -2.92f);
        r15.curveToRelative(-0.02f, -0.96f, 0.39f, -1.8f, 1.05f, -2.36f);
        r15.lineToRelative(0.62f, 1.7f);
        r15.curveToRelative(0.19f, 0.52f, 0.76f, 0.79f, 1.28f, 0.6f);
        r15.lineToRelative(0.0f, 0.0f);
        r15.curveToRelative(0.52f, -0.19f, 0.79f, -0.76f, 0.6f, -1.28f);
        r15.lineToRelative(-0.63f, -1.73f);
        r15.curveToRelative(0.0f, 0.0f, 0.0f, 0.0f, 0.01f, -0.01f);
        r15.curveTo(20.64f, 9.96f, 22.0f, 11.29f, 22.0f, 13.0f);
        r15.curveTo(22.0f, 14.72f, 20.62f, 16.06f, 18.88f, 16.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(10.0f, 15.0f);
        r18.curveToRelative(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        r18.reflectiveCurveToRelative(1.34f, 3.0f, 3.0f, 3.0f);
        r18.reflectiveCurveToRelative(3.0f, -1.34f, 3.0f, -3.0f);
        r18.reflectiveCurveTo(11.66f, 15.0f, 10.0f, 15.0f);
        r18.close();
        r18.moveTo(10.0f, 19.0f);
        r18.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r18.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r18.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r18.reflectiveCurveTo(10.55f, 19.0f, 10.0f, 19.0f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _bikeScooter = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
