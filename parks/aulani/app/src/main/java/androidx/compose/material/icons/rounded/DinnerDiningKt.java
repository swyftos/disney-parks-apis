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

/* JADX INFO: compiled from: DinnerDining.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_dinnerDining", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DinnerDining", "Landroidx/compose/material/icons/Icons$Rounded;", "getDinnerDining", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DinnerDiningKt {
    private static ImageVector _dinnerDining;

    static {
    }

    public static final ImageVector getDinnerDining(Icons.Rounded r19) {
        ImageVector r0 = _dinnerDining;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.DinnerDining", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(2.85f, 19.85f);
        r12.lineToRelative(1.0f, 1.0f);
        r12.curveTo(3.95f, 20.95f, 4.07f, 21.0f, 4.21f, 21.0f);
        r12.horizontalLineToRelative(15.59f);
        r12.curveToRelative(0.13f, 0.0f, 0.26f, -0.05f, 0.35f, -0.15f);
        r12.lineToRelative(1.0f, -1.0f);
        r12.curveToRelative(0.31f, -0.31f, 0.09f, -0.85f, -0.35f, -0.85f);
        r12.horizontalLineTo(3.21f);
        r12.curveTo(2.76f, 19.0f, 2.54f, 19.54f, 2.85f, 19.85f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(3.0f, 18.0f);
        r15.lineToRelative(16.97f, 0.0f);
        r15.curveToRelative(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        r15.curveToRelative(0.29f, -3.26f, -2.28f, -6.0f, -5.48f, -6.0f);
        r15.curveToRelative(-2.35f, 0.0f, -4.35f, 1.48f, -5.14f, 3.55f);
        r15.curveTo(8.94f, 15.32f, 8.48f, 15.17f, 8.0f, 15.08f);
        r15.verticalLineTo(9.0f);
        r15.horizontalLineToRelative(1.75f);
        r15.curveTo(10.99f, 9.0f, 12.0f, 7.99f, 12.0f, 6.75f);
        r15.verticalLineToRelative(0.0f);
        r15.horizontalLineToRelative(8.25f);
        r15.curveTo(20.66f, 6.75f, 21.0f, 6.41f, 21.0f, 6.0f);
        r15.reflectiveCurveToRelative(-0.34f, -0.75f, -0.75f, -0.75f);
        r15.horizontalLineTo(12.0f);
        r15.verticalLineToRelative(0.0f);
        r15.curveTo(12.0f, 4.01f, 10.99f, 3.0f, 9.75f, 3.0f);
        r15.horizontalLineToRelative(-6.0f);
        r15.curveTo(3.34f, 3.0f, 3.0f, 3.34f, 3.0f, 3.75f);
        r15.reflectiveCurveTo(3.34f, 4.5f, 3.75f, 4.5f);
        r15.horizontalLineTo(4.0f);
        r15.verticalLineToRelative(0.75f);
        r15.horizontalLineTo(3.75f);
        r15.curveTo(3.34f, 5.25f, 3.0f, 5.59f, 3.0f, 6.0f);
        r15.reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f);
        r15.horizontalLineTo(4.0f);
        r15.verticalLineTo(7.5f);
        r15.horizontalLineTo(3.75f);
        r15.curveTo(3.34f, 7.5f, 3.0f, 7.84f, 3.0f, 8.25f);
        r15.reflectiveCurveTo(3.34f, 9.0f, 3.75f, 9.0f);
        r15.horizontalLineTo(4.0f);
        r15.verticalLineToRelative(7.39f);
        r15.curveTo(3.56f, 16.85f, 3.22f, 17.39f, 3.0f, 18.0f);
        r15.close();
        r15.moveTo(8.0f, 4.5f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineToRelative(0.75f);
        r15.horizontalLineTo(8.0f);
        r15.verticalLineTo(4.5f);
        r15.close();
        r15.moveTo(8.0f, 6.75f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineTo(7.5f);
        r15.horizontalLineTo(8.0f);
        r15.verticalLineTo(6.75f);
        r15.close();
        r15.moveTo(5.5f, 4.5f);
        r15.horizontalLineToRelative(1.0f);
        r15.verticalLineToRelative(0.75f);
        r15.horizontalLineToRelative(-1.0f);
        r15.verticalLineTo(4.5f);
        r15.close();
        r15.moveTo(5.5f, 6.75f);
        r15.horizontalLineToRelative(1.0f);
        r15.verticalLineTo(7.5f);
        r15.horizontalLineToRelative(-1.0f);
        r15.verticalLineTo(6.75f);
        r15.close();
        r15.moveTo(5.5f, 9.0f);
        r15.horizontalLineToRelative(1.0f);
        r15.verticalLineToRelative(6.06f);
        r15.curveToRelative(-0.35f, 0.06f, -0.68f, 0.17f, -1.0f, 0.3f);
        r15.verticalLineTo(9.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _dinnerDining = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
