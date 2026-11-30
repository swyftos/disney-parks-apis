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

/* JADX INFO: compiled from: Synagogue.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_synagogue", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Synagogue", "Landroidx/compose/material/icons/Icons$Rounded;", "getSynagogue", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SynagogueKt {
    private static ImageVector _synagogue;

    static {
    }

    public static final ImageVector getSynagogue(Icons.Rounded r19) {
        ImageVector r0 = _synagogue;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Synagogue", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.0f, 8.94f);
        r12.verticalLineTo(21.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.lineToRelative(0.0f, -4.89f);
        r12.curveToRelative(0.0f, -1.0f, 0.68f, -1.92f, 1.66f, -2.08f);
        r12.curveTo(12.92f, 13.82f, 14.0f, 14.79f, 14.0f, 16.0f);
        r12.verticalLineToRelative(5.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineTo(8.94f);
        r12.curveToRelative(0.0f, -0.59f, -0.26f, -1.16f, -0.72f, -1.54f);
        r12.lineToRelative(-4.0f, -3.33f);
        r12.curveToRelative(-0.74f, -0.62f, -1.82f, -0.62f, -2.56f, 0.0f);
        r12.lineToRelative(-4.0f, 3.33f);
        r12.curveTo(6.26f, 7.78f, 6.0f, 8.34f, 6.0f, 8.94f);
        r12.close();
        r12.moveTo(13.5f, 10.0f);
        r12.curveToRelative(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        r12.reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f);
        r12.reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f);
        r12.reflectiveCurveTo(13.5f, 9.17f, 13.5f, 10.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(3.0f, 5.0f);
        r15.curveTo(1.9f, 5.0f, 1.0f, 5.9f, 1.0f, 7.0f);
        r15.verticalLineToRelative(1.0f);
        r15.horizontalLineToRelative(4.0f);
        r15.verticalLineTo(7.0f);
        r15.curveTo(5.0f, 5.9f, 4.1f, 5.0f, 3.0f, 5.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(3.0f, 21.0f);
        r18.horizontalLineToRelative(2.0f);
        r18.verticalLineTo(9.0f);
        r18.horizontalLineTo(1.0f);
        r18.verticalLineToRelative(10.0f);
        r18.curveTo(1.0f, 20.1f, 1.9f, 21.0f, 3.0f, 21.0f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(21.0f, 5.0f);
        r112.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r112.verticalLineToRelative(1.0f);
        r112.horizontalLineToRelative(4.0f);
        r112.verticalLineTo(7.0f);
        r112.curveTo(23.0f, 5.9f, 22.1f, 5.0f, 21.0f, 5.0f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(19.0f, 21.0f);
        r115.horizontalLineToRelative(2.0f);
        r115.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r115.verticalLineTo(9.0f);
        r115.horizontalLineToRelative(-4.0f);
        r115.verticalLineTo(21.0f);
        r115.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _synagogue = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
