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

/* JADX INFO: compiled from: BedroomBaby.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_bedroomBaby", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BedroomBaby", "Landroidx/compose/material/icons/Icons$Rounded;", "getBedroomBaby", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BedroomBabyKt {
    private static ImageVector _bedroomBaby;

    static {
    }

    public static final ImageVector getBedroomBaby(Icons.Rounded r19) {
        ImageVector r0 = _bedroomBaby;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.BedroomBaby", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 2.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.9f, 2.0f, 2.0f, 2.9f, 2.0f, 4.0f);
        r12.verticalLineToRelative(16.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(4.0f);
        r12.curveTo(22.0f, 2.9f, 21.1f, 2.0f, 20.0f, 2.0f);
        r12.close();
        r12.moveTo(12.0f, 17.99f);
        r12.curveToRelative(-2.37f, 0.0f, -4.61f, -0.83f, -6.4f, -2.35f);
        r12.curveToRelative(-0.33f, -0.28f, -0.35f, -0.8f, -0.04f, -1.11f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.27f, -0.27f, 0.71f, -0.29f, 1.01f, -0.04f);
        r12.curveToRelative(0.19f, 0.16f, 0.39f, 0.31f, 0.6f, 0.46f);
        r12.lineTo(8.0f, 13.49f);
        r12.verticalLineTo(9.5f);
        r12.lineToRelative(-1.0f, 0.65f);
        r12.curveToRelative(-0.32f, 0.21f, -0.73f, 0.16f, -0.99f, -0.12f);
        r12.lineTo(6.0f, 10.01f);
        r12.curveToRelative(-0.29f, -0.3f, -0.3f, -0.77f, -0.03f, -1.08f);
        r12.curveTo(6.27f, 8.6f, 6.62f, 8.19f, 6.83f, 7.95f);
        r12.curveTo(6.92f, 7.84f, 6.9f, 7.67f, 6.79f, 7.59f);
        r12.curveToRelative(0.0f, 0.0f, -0.81f, -0.31f, -0.79f, -0.57f);
        r12.curveTo(6.0f, 6.91f, 9.36f, 6.99f, 9.36f, 6.99f);
        r12.curveToRelative(0.18f, 0.0f, 0.34f, 0.1f, 0.43f, 0.25f);
        r12.lineToRelative(1.44f, 2.5f);
        r12.curveToRelative(0.09f, 0.15f, 0.25f, 0.25f, 0.43f, 0.25f);
        r12.horizontalLineToRelative(4.83f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        r12.horizontalLineTo(16.0f);
        r12.verticalLineToRelative(2.5f);
        r12.lineToRelative(0.84f, 1.46f);
        r12.curveToRelative(0.2f, -0.15f, 0.4f, -0.3f, 0.6f, -0.46f);
        r12.curveToRelative(0.3f, -0.25f, 0.73f, -0.23f, 1.01f, 0.04f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.31f, 0.31f, 0.29f, 0.82f, -0.04f, 1.11f);
        r12.curveTo(16.61f, 17.16f, 14.37f, 17.99f, 12.0f, 17.99f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(14.69f, 14.24f);
        r15.curveToRelative(-1.74f, 0.65f, -3.66f, 0.65f, -5.4f, 0.0f);
        r15.lineToRelative(-0.81f, 1.41f);
        r15.lineToRelative(-0.03f, 0.06f);
        r15.curveToRelative(1.1f, 0.52f, 2.28f, 0.79f, 3.53f, 0.79f);
        r15.reflectiveCurveToRelative(2.45f, -0.28f, 3.55f, -0.79f);
        r15.lineToRelative(-0.03f, -0.06f);
        r15.lineTo(14.69f, 14.24f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _bedroomBaby = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
