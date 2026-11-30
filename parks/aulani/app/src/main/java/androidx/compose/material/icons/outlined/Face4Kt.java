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

/* JADX INFO: compiled from: Face4.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_face4", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Face4", "Landroidx/compose/material/icons/Icons$Outlined;", "getFace4", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Face4Kt {
    private static ImageVector _face4;

    static {
    }

    public static final ImageVector getFace4(Icons.Outlined r20) {
        ImageVector r0 = _face4;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Face4", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 2.0f);
        r12.curveToRelative(-0.96f, 0.0f, -1.88f, 0.14f, -2.75f, 0.39f);
        r12.curveTo(8.37f, 0.96f, 6.8f, 0.0f, 5.0f, 0.0f);
        r12.curveTo(2.24f, 0.0f, 0.0f, 2.24f, 0.0f, 5.0f);
        r12.curveToRelative(0.0f, 1.8f, 0.96f, 3.37f, 2.39f, 4.25f);
        r12.curveTo(2.14f, 10.12f, 2.0f, 11.04f, 2.0f, 12.0f);
        r12.curveToRelative(0.0f, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
        r12.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r12.reflectiveCurveTo(17.52f, 2.0f, 12.0f, 2.0f);
        r12.close();
        r12.moveTo(12.0f, 4.0f);
        r12.curveToRelative(2.9f, 0.0f, 5.44f, 1.56f, 6.84f, 3.88f);
        r12.curveTo(18.41f, 7.95f, 17.96f, 8.0f, 17.5f, 8.0f);
        r12.curveToRelative(-2.9f, 0.0f, -5.44f, -1.56f, -6.84f, -3.88f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(11.09f, 4.05f, 11.54f, 4.0f, 12.0f, 4.0f);
        r12.close();
        r12.moveTo(4.42f, 9.47f);
        r12.lineTo(4.42f, 9.47f);
        r12.curveTo(5.05f, 7.58f, 6.37f, 6.0f, 8.08f, 5.03f);
        r12.curveTo(7.45f, 6.92f, 6.13f, 8.5f, 4.42f, 9.47f);
        r12.close();
        r12.moveTo(2.0f, 5.0f);
        r12.curveToRelative(0.0f, -1.65f, 1.35f, -3.0f, 3.0f, -3.0f);
        r12.curveToRelative(0.95f, 0.0f, 1.8f, 0.46f, 2.35f, 1.15f);
        r12.curveTo(5.56f, 4.09f, 4.09f, 5.56f, 3.15f, 7.35f);
        r12.curveTo(2.46f, 6.8f, 2.0f, 5.95f, 2.0f, 5.0f);
        r12.close();
        r12.moveTo(12.0f, 20.0f);
        r12.curveToRelative(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        r12.curveToRelative(0.0f, -0.05f, 0.01f, -0.1f, 0.01f, -0.15f);
        r12.curveToRelative(2.6f, -0.98f, 4.68f, -2.99f, 5.74f, -5.55f);
        r12.curveTo(11.58f, 8.56f, 14.37f, 10.0f, 17.5f, 10.0f);
        r12.curveToRelative(0.75f, 0.0f, 1.47f, -0.09f, 2.17f, -0.24f);
        r12.curveTo(19.88f, 10.47f, 20.0f, 11.22f, 20.0f, 12.0f);
        r12.curveTo(20.0f, 16.41f, 16.41f, 20.0f, 12.0f, 20.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(9.0f, 13.0f);
        r15.moveToRelative(-1.25f, 0.0f);
        r15.arcToRelative(1.25f, 1.25f, 0.0f, true, true, 2.5f, 0.0f);
        r15.arcToRelative(1.25f, 1.25f, 0.0f, true, true, -2.5f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(15.0f, 13.0f);
        r18.moveToRelative(-1.25f, 0.0f);
        r18.arcToRelative(1.25f, 1.25f, 0.0f, true, true, 2.5f, 0.0f);
        r18.arcToRelative(1.25f, 1.25f, 0.0f, true, true, -2.5f, 0.0f);
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _face4 = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
