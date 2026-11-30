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

/* JADX INFO: compiled from: RawOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_rawOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RawOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getRawOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RawOffKt {
    private static ImageVector _rawOff;

    static {
    }

    public static final ImageVector getRawOff(Icons.Rounded r19) {
        ImageVector r0 = _rawOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.RawOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.55f, 9.0f);
        r12.curveToRelative(-0.33f, 0.0f, -0.63f, 0.23f, -0.71f, 0.55f);
        r12.lineTo(19.24f, 12.0f);
        r12.lineToRelative(-0.56f, -2.26f);
        r12.curveTo(18.58f, 9.3f, 18.19f, 9.0f, 17.74f, 9.0f);
        r12.reflectiveCurveTo(16.9f, 9.3f, 16.8f, 9.74f);
        r12.lineTo(16.24f, 12.0f);
        r12.lineToRelative(-0.6f, -2.45f);
        r12.curveTo(15.56f, 9.23f, 15.27f, 9.0f, 14.93f, 9.0f);
        r12.curveToRelative(-0.47f, 0.0f, -0.82f, 0.44f, -0.71f, 0.9f);
        r12.lineToRelative(0.5f, 1.99f);
        r12.lineToRelative(2.42f, 2.42f);
        r12.curveToRelative(0.0f, -0.01f, 0.01f, -0.02f, 0.01f, -0.03f);
        r12.lineToRelative(0.58f, -2.32f);
        r12.lineToRelative(0.58f, 2.32f);
        r12.curveTo(18.43f, 14.7f, 18.81f, 15.0f, 19.24f, 15.0f);
        r12.reflectiveCurveToRelative(0.81f, -0.3f, 0.92f, -0.72f);
        r12.lineToRelative(1.09f, -4.38f);
        r12.curveTo(21.37f, 9.44f, 21.02f, 9.0f, 20.55f, 9.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(3.51f, 3.51f);
        r15.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r15.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r15.lineTo(6.17f, 9.0f);
        r15.horizontalLineTo(4.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r15.verticalLineToRelative(4.31f);
        r15.curveTo(3.0f, 14.69f, 3.31f, 15.0f, 3.69f, 15.0f);
        r15.horizontalLineToRelative(0.11f);
        r15.curveToRelative(0.38f, 0.0f, 0.69f, -0.31f, 0.69f, -0.69f);
        r15.verticalLineTo(13.0f);
        r15.horizontalLineToRelative(1.1f);
        r15.lineToRelative(0.72f, 1.59f);
        r15.curveTo(6.43f, 14.84f, 6.68f, 15.0f, 6.95f, 15.0f);
        r15.curveToRelative(0.5f, 0.0f, 0.83f, -0.51f, 0.64f, -0.97f);
        r15.lineTo(7.1f, 12.9f);
        r15.curveTo(7.6f, 12.6f, 8.0f, 12.1f, 8.0f, 11.5f);
        r15.verticalLineToRelative(-0.67f);
        r15.lineToRelative(1.43f, 1.43f);
        r15.lineTo(8.98f, 14.1f);
        r15.curveTo(8.86f, 14.56f, 9.21f, 15.0f, 9.68f, 15.0f);
        r15.horizontalLineToRelative(0.0f);
        r15.curveToRelative(0.33f, 0.0f, 0.62f, -0.23f, 0.7f, -0.55f);
        r15.lineToRelative(0.24f, -0.95f);
        r15.horizontalLineToRelative(0.04f);
        r15.lineToRelative(8.4f, 8.4f);
        r15.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r15.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r15.lineTo(3.51f, 3.51f);
        r15.close();
        r15.moveTo(6.5f, 11.5f);
        r15.horizontalLineToRelative(-2.0f);
        r15.verticalLineToRelative(-1.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineTo(11.5f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _rawOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
