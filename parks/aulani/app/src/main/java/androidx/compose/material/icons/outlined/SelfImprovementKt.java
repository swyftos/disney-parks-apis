package androidx.compose.material.icons.outlined;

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

/* JADX INFO: compiled from: SelfImprovement.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_selfImprovement", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SelfImprovement", "Landroidx/compose/material/icons/Icons$Outlined;", "getSelfImprovement", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SelfImprovementKt {
    private static ImageVector _selfImprovement;

    static {
    }

    public static final ImageVector getSelfImprovement(Icons.Outlined r20) {
        ImageVector r0 = _selfImprovement;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SelfImprovement", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 6.0f);
        r12.moveToRelative(-2.0f, 0.0f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, true, true, 4.0f, 0.0f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, true, true, -4.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(21.0f, 16.0f);
        r15.verticalLineToRelative(-2.0f);
        r15.curveToRelative(-2.24f, 0.0f, -4.16f, -0.96f, -5.6f, -2.68f);
        r15.lineToRelative(-1.34f, -1.6f);
        r15.curveTo(13.68f, 9.26f, 13.12f, 9.0f, 12.53f, 9.0f);
        r15.horizontalLineToRelative(-1.05f);
        r15.curveToRelative(-0.59f, 0.0f, -1.15f, 0.26f, -1.53f, 0.72f);
        r15.lineToRelative(-1.34f, 1.6f);
        r15.curveTo(7.16f, 13.04f, 5.24f, 14.0f, 3.0f, 14.0f);
        r15.verticalLineToRelative(2.0f);
        r15.curveToRelative(2.77f, 0.0f, 5.19f, -1.17f, 7.0f, -3.25f);
        r15.verticalLineTo(15.0f);
        r15.lineToRelative(-3.88f, 1.55f);
        r15.curveTo(5.45f, 16.82f, 5.0f, 17.48f, 5.0f, 18.21f);
        r15.curveTo(5.0f, 19.2f, 5.8f, 20.0f, 6.79f, 20.0f);
        r15.horizontalLineTo(9.0f);
        r15.verticalLineToRelative(-0.5f);
        r15.curveToRelative(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
        r15.horizontalLineToRelative(3.0f);
        r15.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r15.reflectiveCurveTo(14.78f, 18.0f, 14.5f, 18.0f);
        r15.horizontalLineToRelative(-3.0f);
        r15.curveToRelative(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        r15.verticalLineTo(20.0f);
        r15.horizontalLineToRelative(7.21f);
        r15.curveTo(18.2f, 20.0f, 19.0f, 19.2f, 19.0f, 18.21f);
        r15.curveToRelative(0.0f, -0.73f, -0.45f, -1.39f, -1.12f, -1.66f);
        r15.lineTo(14.0f, 15.0f);
        r15.verticalLineToRelative(-2.25f);
        r15.curveTo(15.81f, 14.83f, 18.23f, 16.0f, 21.0f, 16.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _selfImprovement = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
