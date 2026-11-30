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

/* JADX INFO: compiled from: Face3.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_face3", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Face3", "Landroidx/compose/material/icons/Icons$Outlined;", "getFace3", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Face3Kt {
    private static ImageVector _face3;

    static {
    }

    public static final ImageVector getFace3(Icons.Outlined r20) {
        ImageVector r0 = _face3;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Face3", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.0f, 13.0f);
        r12.moveToRelative(-1.25f, 0.0f);
        r12.arcToRelative(1.25f, 1.25f, 0.0f, true, true, 2.5f, 0.0f);
        r12.arcToRelative(1.25f, 1.25f, 0.0f, true, true, -2.5f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(15.0f, 13.0f);
        r15.moveToRelative(-1.25f, 0.0f);
        r15.arcToRelative(1.25f, 1.25f, 0.0f, true, true, 2.5f, 0.0f);
        r15.arcToRelative(1.25f, 1.25f, 0.0f, true, true, -2.5f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(22.91f, 11.96f);
        r18.curveTo(22.39f, 6.32f, 17.66f, 2.0f, 12.0f, 2.0f);
        r18.reflectiveCurveTo(1.61f, 6.32f, 1.09f, 11.96f);
        r18.lineToRelative(-0.9f, 9.86f);
        r18.curveTo(0.09f, 22.99f, 1.01f, 24.0f, 2.19f, 24.0f);
        r18.horizontalLineToRelative(19.62f);
        r18.curveToRelative(1.18f, 0.0f, 2.1f, -1.01f, 1.99f, -2.18f);
        r18.lineTo(22.91f, 11.96f);
        r18.close();
        r18.moveTo(13.0f, 4.07f);
        r18.curveToRelative(2.26f, 0.28f, 4.22f, 1.51f, 5.49f, 3.28f);
        r18.curveTo(17.91f, 7.75f, 17.23f, 8.0f, 16.5f, 8.0f);
        r18.curveTo(14.57f, 8.0f, 13.0f, 6.43f, 13.0f, 4.5f);
        r18.verticalLineTo(4.07f);
        r18.close();
        r18.moveTo(11.0f, 4.07f);
        r18.verticalLineTo(4.5f);
        r18.curveTo(11.0f, 6.43f, 9.43f, 8.0f, 7.5f, 8.0f);
        r18.curveTo(6.77f, 8.0f, 6.09f, 7.75f, 5.51f, 7.35f);
        r18.curveTo(6.78f, 5.58f, 8.74f, 4.35f, 11.0f, 4.07f);
        r18.close();
        r18.moveTo(4.54f, 9.13f);
        r18.curveTo(5.41f, 9.68f, 6.43f, 10.0f, 7.5f, 10.0f);
        r18.curveTo(9.36f, 10.0f, 11.0f, 9.07f, 12.0f, 7.65f);
        r18.curveTo(13.0f, 9.07f, 14.64f, 10.0f, 16.5f, 10.0f);
        r18.curveToRelative(1.07f, 0.0f, 2.09f, -0.32f, 2.96f, -0.87f);
        r18.curveTo(19.8f, 10.02f, 20.0f, 10.99f, 20.0f, 12.0f);
        r18.curveToRelative(0.0f, 4.41f, -3.59f, 8.0f, -8.0f, 8.0f);
        r18.reflectiveCurveToRelative(-8.0f, -3.59f, -8.0f, -8.0f);
        r18.curveTo(4.0f, 10.99f, 4.2f, 10.02f, 4.54f, 9.13f);
        r18.close();
        r18.moveTo(12.0f, 22.0f);
        r18.horizontalLineTo(2.19f);
        r18.lineToRelative(0.56f, -6.2f);
        r18.curveTo(4.25f, 19.44f, 7.82f, 22.0f, 12.0f, 22.0f);
        r18.reflectiveCurveToRelative(7.75f, -2.56f, 9.25f, -6.2f);
        r18.lineToRelative(0.56f, 6.2f);
        r18.horizontalLineTo(12.0f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _face3 = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
