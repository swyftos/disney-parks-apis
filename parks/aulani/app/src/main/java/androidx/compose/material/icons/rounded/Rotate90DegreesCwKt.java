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

/* JADX INFO: compiled from: Rotate90DegreesCw.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_rotate90DegreesCw", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Rotate90DegreesCw", "Landroidx/compose/material/icons/Icons$Rounded;", "getRotate90DegreesCw", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Rotate90DegreesCwKt {
    private static ImageVector _rotate90DegreesCw;

    static {
    }

    public static final ImageVector getRotate90DegreesCw(Icons.Rounded r19) {
        ImageVector r0 = _rotate90DegreesCw;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Rotate90DegreesCw", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(3.86f, 18.46f);
        r12.curveToRelative(2.65f, 3.45f, 7.11f, 4.37f, 10.74f, 2.79f);
        r12.curveToRelative(0.61f, -0.27f, 0.74f, -1.09f, 0.27f, -1.56f);
        r12.lineToRelative(-0.05f, -0.05f);
        r12.curveToRelative(-0.29f, -0.29f, -0.72f, -0.35f, -1.1f, -0.19f);
        r12.curveToRelative(-2.96f, 1.24f, -6.59f, 0.37f, -8.58f, -2.62f);
        r12.curveToRelative(-1.58f, -2.37f, -1.55f, -5.37f, 0.05f, -7.73f);
        r12.curveTo(6.6f, 7.03f, 8.8f, 6.03f, 11.0f, 6.03f);
        r12.verticalLineToRelative(1.76f);
        r12.curveToRelative(0.0f, 0.45f, 0.54f, 0.67f, 0.86f, 0.36f);
        r12.lineToRelative(2.79f, -2.79f);
        r12.curveToRelative(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        r12.lineToRelative(-2.8f, -2.79f);
        r12.curveTo(11.54f, 1.54f, 11.0f, 1.76f, 11.0f, 2.21f);
        r12.verticalLineToRelative(1.8f);
        r12.curveToRelative(-2.76f, 0.0f, -5.52f, 1.25f, -7.34f, 3.78f);
        r12.curveTo(1.38f, 10.96f, 1.46f, 15.37f, 3.86f, 18.46f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(17.7f, 7.71f);
        r15.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r15.lineToRelative(-4.59f, 4.58f);
        r15.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r15.lineToRelative(4.59f, 4.59f);
        r15.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r15.lineToRelative(4.59f, -4.59f);
        r15.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r15.lineTo(17.7f, 7.71f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _rotate90DegreesCw = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
