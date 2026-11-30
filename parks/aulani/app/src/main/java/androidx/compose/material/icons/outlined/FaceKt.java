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

/* JADX INFO: compiled from: Face.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_face", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Face", "Landroidx/compose/material/icons/Icons$Outlined;", "getFace", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FaceKt {
    private static ImageVector _face;

    static {
    }

    public static final ImageVector getFace(Icons.Outlined r19) {
        ImageVector r0 = _face;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Face", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.25f, 13.0f);
        r12.curveToRelative(0.0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f);
        r12.reflectiveCurveTo(7.75f, 13.69f, 7.75f, 13.0f);
        r12.reflectiveCurveToRelative(0.56f, -1.25f, 1.25f, -1.25f);
        r12.reflectiveCurveToRelative(1.25f, 0.56f, 1.25f, 1.25f);
        r12.close();
        r12.moveTo(15.0f, 11.75f);
        r12.curveToRelative(-0.69f, 0.0f, -1.25f, 0.56f, -1.25f, 1.25f);
        r12.reflectiveCurveToRelative(0.56f, 1.25f, 1.25f, 1.25f);
        r12.reflectiveCurveToRelative(1.25f, -0.56f, 1.25f, -1.25f);
        r12.reflectiveCurveToRelative(-0.56f, -1.25f, -1.25f, -1.25f);
        r12.close();
        r12.moveTo(22.0f, 12.0f);
        r12.curveToRelative(0.0f, 5.52f, -4.48f, 10.0f, -10.0f, 10.0f);
        r12.reflectiveCurveTo(2.0f, 17.52f, 2.0f, 12.0f);
        r12.reflectiveCurveTo(6.48f, 2.0f, 12.0f, 2.0f);
        r12.reflectiveCurveToRelative(10.0f, 4.48f, 10.0f, 10.0f);
        r12.close();
        r12.moveTo(10.66f, 4.12f);
        r12.curveTo(12.06f, 6.44f, 14.6f, 8.0f, 17.5f, 8.0f);
        r12.curveToRelative(0.46f, 0.0f, 0.91f, -0.05f, 1.34f, -0.12f);
        r12.curveTo(17.44f, 5.56f, 14.9f, 4.0f, 12.0f, 4.0f);
        r12.curveToRelative(-0.46f, 0.0f, -0.91f, 0.05f, -1.34f, 0.12f);
        r12.close();
        r12.moveTo(4.42f, 9.47f);
        r12.curveToRelative(1.71f, -0.97f, 3.03f, -2.55f, 3.66f, -4.44f);
        r12.curveTo(6.37f, 6.0f, 5.05f, 7.58f, 4.42f, 9.47f);
        r12.close();
        r12.moveTo(20.0f, 12.0f);
        r12.curveToRelative(0.0f, -0.78f, -0.12f, -1.53f, -0.33f, -2.24f);
        r12.curveToRelative(-0.7f, 0.15f, -1.42f, 0.24f, -2.17f, 0.24f);
        r12.curveToRelative(-3.13f, 0.0f, -5.92f, -1.44f, -7.76f, -3.69f);
        r12.curveTo(8.69f, 8.87f, 6.6f, 10.88f, 4.0f, 11.86f);
        r12.curveToRelative(0.01f, 0.04f, 0.0f, 0.09f, 0.0f, 0.14f);
        r12.curveToRelative(0.0f, 4.41f, 3.59f, 8.0f, 8.0f, 8.0f);
        r12.reflectiveCurveToRelative(8.0f, -3.59f, 8.0f, -8.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _face = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
