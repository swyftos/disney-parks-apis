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

/* JADX INFO: compiled from: DirtyLens.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_dirtyLens", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DirtyLens", "Landroidx/compose/material/icons/Icons$Outlined;", "getDirtyLens", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DirtyLensKt {
    private static ImageVector _dirtyLens;

    static {
    }

    public static final ImageVector getDirtyLens(Icons.Outlined r19) {
        ImageVector r0 = _dirtyLens;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.DirtyLens", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 5.0f);
        r12.horizontalLineToRelative(-3.17f);
        r12.lineTo(15.0f, 3.0f);
        r12.horizontalLineTo(9.0f);
        r12.lineTo(7.17f, 5.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.9f, 5.0f, 2.0f, 5.9f, 2.0f, 7.0f);
        r12.verticalLineToRelative(12.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(7.0f);
        r12.curveTo(22.0f, 5.9f, 21.1f, 5.0f, 20.0f, 5.0f);
        r12.close();
        r12.moveTo(20.0f, 19.0f);
        r12.horizontalLineToRelative(-7.02f);
        r12.curveToRelative(-0.22f, -0.84f, -0.52f, -1.76f, -0.13f, -2.33f);
        r12.curveToRelative(0.81f, -1.12f, 2.67f, 1.77f, 3.81f, -0.09f);
        r12.curveToRelative(0.77f, -1.57f, -1.58f, -1.29f, -1.64f, -2.12f);
        r12.curveToRelative(-0.05f, -0.84f, 3.68f, 0.17f, 3.04f, -1.66f);
        r12.curveToRelative(-0.61f, -1.73f, -2.42f, 0.48f, -2.76f, -0.53f);
        r12.curveToRelative(-0.58f, -1.74f, 4.7f, -1.68f, 2.85f, -4.01f);
        r12.curveToRelative(-1.76f, -2.22f, -2.47f, 2.85f, -4.41f, 2.33f);
        r12.curveToRelative(-1.34f, -0.36f, -1.01f, -2.88f, -2.65f, -2.44f);
        r12.curveToRelative(-1.88f, 0.51f, 1.03f, 2.2f, 0.0f, 2.86f);
        r12.curveToRelative(-0.96f, 0.63f, -1.72f, -0.92f, -2.51f, -1.19f);
        r12.curveToRelative(-0.2f, -0.07f, -0.69f, -0.05f, -0.91f, 0.19f);
        r12.curveToRelative(-0.78f, 0.86f, 0.28f, 1.16f, 0.25f, 1.91f);
        r12.curveToRelative(-0.02f, 0.75f, -1.59f, 0.49f, -1.51f, 1.49f);
        r12.curveToRelative(0.12f, 1.6f, 2.18f, 0.45f, 2.4f, 1.24f);
        r12.curveToRelative(0.55f, 1.98f, -1.89f, 2.15f, -0.5f, 3.27f);
        r12.curveToRelative(1.53f, 0.71f, 1.91f, -1.94f, 2.8f, -1.35f);
        r12.curveToRelative(0.58f, 0.38f, 0.3f, 1.45f, 0.16f, 2.43f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(4.05f);
        r12.lineToRelative(1.83f, -2.0f);
        r12.horizontalLineToRelative(4.24f);
        r12.lineToRelative(1.83f, 2.0f);
        r12.horizontalLineTo(20.0f);
        r12.verticalLineTo(19.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(17.28f, 17.15f);
        r15.curveToRelative(0.0f, 0.48f, 0.39f, 0.86f, 0.86f, 0.86f);
        r15.curveToRelative(0.48f, 0.0f, 0.86f, -0.38f, 0.86f, -0.86f);
        r15.reflectiveCurveToRelative(-0.39f, -0.86f, -0.86f, -0.86f);
        r15.curveTo(17.66f, 16.29f, 17.28f, 16.67f, 17.28f, 17.15f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _dirtyLens = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
