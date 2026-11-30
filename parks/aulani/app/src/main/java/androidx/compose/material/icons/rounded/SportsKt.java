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

/* JADX INFO: compiled from: Sports.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sports", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Sports", "Landroidx/compose/material/icons/Icons$Rounded;", "getSports", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SportsKt {
    private static ImageVector _sports;

    static {
    }

    public static final ImageVector getSports(Icons.Rounded r20) {
        ImageVector r0 = _sports;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Sports", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 6.0f);
        r12.horizontalLineToRelative(-9.77f);
        r12.curveTo(9.57f, 6.0f, 8.01f, 6.66f, 6.87f, 7.73f);
        r12.curveTo(6.54f, 6.73f, 5.61f, 6.0f, 4.5f, 6.0f);
        r12.curveTo(3.12f, 6.0f, 2.0f, 7.12f, 2.0f, 8.5f);
        r12.curveTo(2.0f, 9.88f, 3.12f, 11.0f, 4.5f, 11.0f);
        r12.curveToRelative(0.21f, 0.0f, 0.41f, -0.03f, 0.61f, -0.08f);
        r12.curveToRelative(-0.05f, 0.25f, -0.09f, 0.51f, -0.1f, 0.78f);
        r12.curveToRelative(-0.18f, 3.68f, 2.95f, 6.68f, 6.68f, 6.27f);
        r12.curveToRelative(2.55f, -0.28f, 4.68f, -2.26f, 5.19f, -4.77f);
        r12.curveToRelative(0.15f, -0.71f, 0.15f, -1.4f, 0.06f, -2.06f);
        r12.curveToRelative(-0.09f, -0.6f, 0.38f, -1.13f, 0.99f, -1.13f);
        r12.lineToRelative(2.76f, 0.0f);
        r12.curveTo(21.56f, 10.0f, 22.0f, 9.55f, 22.0f, 9.0f);
        r12.verticalLineTo(7.0f);
        r12.curveTo(22.0f, 6.45f, 21.55f, 6.0f, 21.0f, 6.0f);
        r12.close();
        r12.moveTo(4.5f, 9.0f);
        r12.curveTo(4.22f, 9.0f, 4.0f, 8.78f, 4.0f, 8.5f);
        r12.curveTo(4.0f, 8.22f, 4.22f, 8.0f, 4.5f, 8.0f);
        r12.reflectiveCurveTo(5.0f, 8.22f, 5.0f, 8.5f);
        r12.curveTo(5.0f, 8.78f, 4.78f, 9.0f, 4.5f, 9.0f);
        r12.close();
        r12.moveTo(11.0f, 15.0f);
        r12.curveToRelative(-1.66f, 0.0f, -3.0f, -1.34f, -3.0f, -3.0f);
        r12.reflectiveCurveToRelative(1.34f, -3.0f, 3.0f, -3.0f);
        r12.reflectiveCurveToRelative(3.0f, 1.34f, 3.0f, 3.0f);
        r12.reflectiveCurveTo(12.66f, 15.0f, 11.0f, 15.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(11.0f, 12.0f);
        r15.moveToRelative(-2.0f, 0.0f);
        r15.arcToRelative(2.0f, 2.0f, 0.0f, true, true, 4.0f, 0.0f);
        r15.arcToRelative(2.0f, 2.0f, 0.0f, true, true, -4.0f, 0.0f);
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sports = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
