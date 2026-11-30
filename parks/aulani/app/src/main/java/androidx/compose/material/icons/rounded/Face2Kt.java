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

/* JADX INFO: compiled from: Face2.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_face2", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Face2", "Landroidx/compose/material/icons/Icons$Rounded;", "getFace2", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Face2Kt {
    private static ImageVector _face2;

    static {
    }

    public static final ImageVector getFace2(Icons.Rounded r20) {
        ImageVector r0 = _face2;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Face2", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.97f, 13.52f);
        r12.curveToRelative(0.0f, -0.01f, 0.0f, -0.02f, 0.0f, -0.04f);
        r12.curveTo(23.21f, 12.38f, 24.0f, 10.78f, 24.0f, 9.0f);
        r12.curveToRelative(0.0f, -3.31f, -2.69f, -6.0f, -6.0f, -6.0f);
        r12.curveToRelative(-0.26f, 0.0f, -0.52f, 0.02f, -0.78f, 0.06f);
        r12.curveTo(16.19f, 1.23f, 14.24f, 0.0f, 12.0f, 0.0f);
        r12.reflectiveCurveTo(7.81f, 1.23f, 6.78f, 3.06f);
        r12.curveTo(6.52f, 3.02f, 6.26f, 3.0f, 6.0f, 3.0f);
        r12.curveTo(2.69f, 3.0f, 0.0f, 5.69f, 0.0f, 9.0f);
        r12.curveToRelative(0.0f, 1.78f, 0.79f, 3.38f, 2.02f, 4.48f);
        r12.curveToRelative(0.0f, 0.01f, 0.0f, 0.02f, 0.0f, 0.04f);
        r12.curveTo(0.79f, 14.62f, 0.0f, 16.22f, 0.0f, 18.0f);
        r12.curveToRelative(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        r12.curveToRelative(1.39f, 0.0f, 2.67f, -0.48f, 3.69f, -1.28f);
        r12.curveTo(10.43f, 22.9f, 11.2f, 23.0f, 12.0f, 23.0f);
        r12.reflectiveCurveToRelative(1.57f, -0.1f, 2.31f, -0.28f);
        r12.curveTo(15.33f, 23.52f, 16.61f, 24.0f, 18.0f, 24.0f);
        r12.curveToRelative(3.31f, 0.0f, 6.0f, -2.69f, 6.0f, -6.0f);
        r12.curveTo(24.0f, 16.22f, 23.21f, 14.62f, 21.97f, 13.52f);
        r12.close();
        r12.moveTo(12.0f, 21.0f);
        r12.curveToRelative(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        r12.curveToRelative(0.0f, -3.72f, 2.56f, -6.85f, 6.0f, -7.74f);
        r12.curveToRelative(0.0f, 0.02f, 0.0f, 0.03f, 0.0f, 0.05f);
        r12.curveToRelative(0.0f, 3.34f, 2.72f, 6.06f, 6.06f, 6.06f);
        r12.curveToRelative(1.26f, 0.0f, 2.45f, -0.39f, 3.45f, -1.09f);
        r12.curveTo(19.82f, 11.14f, 20.0f, 12.05f, 20.0f, 13.0f);
        r12.curveTo(20.0f, 17.41f, 16.41f, 21.0f, 12.0f, 21.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(9.0f, 14.0f);
        r15.moveToRelative(-1.25f, 0.0f);
        r15.arcToRelative(1.25f, 1.25f, 0.0f, true, true, 2.5f, 0.0f);
        r15.arcToRelative(1.25f, 1.25f, 0.0f, true, true, -2.5f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(15.0f, 14.0f);
        r18.moveToRelative(-1.25f, 0.0f);
        r18.arcToRelative(1.25f, 1.25f, 0.0f, true, true, 2.5f, 0.0f);
        r18.arcToRelative(1.25f, 1.25f, 0.0f, true, true, -2.5f, 0.0f);
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _face2 = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
