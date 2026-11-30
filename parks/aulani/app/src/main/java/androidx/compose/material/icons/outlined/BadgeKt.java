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

/* JADX INFO: compiled from: Badge.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_badge", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Badge", "Landroidx/compose/material/icons/Icons$Outlined;", "getBadge", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BadgeKt {
    private static ImageVector _badge;

    static {
    }

    public static final ImageVector getBadge(Icons.Outlined r20) {
        ImageVector r0 = _badge;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Badge", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(14.0f, 12.0f);
        r2.horizontalLineToRelative(4.0f);
        r2.verticalLineToRelative(1.5f);
        r2.horizontalLineToRelative(-4.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(14.0f, 15.0f);
        r7.horizontalLineToRelative(4.0f);
        r7.verticalLineToRelative(1.5f);
        r7.horizontalLineToRelative(-4.0f);
        r7.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r8 = VectorKt.getDefaultFillType();
        Brush r9 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r14 = StrokeCap.Companion.getButt-KaPHkGw();
        int r15 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r16 = new PathBuilder();
        r16.moveTo(20.0f, 7.0f);
        r16.horizontalLineToRelative(-5.0f);
        r16.verticalLineTo(4.0f);
        r16.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r16.horizontalLineToRelative(-2.0f);
        r16.curveTo(9.9f, 2.0f, 9.0f, 2.9f, 9.0f, 4.0f);
        r16.verticalLineToRelative(3.0f);
        r16.horizontalLineTo(4.0f);
        r16.curveTo(2.9f, 7.0f, 2.0f, 7.9f, 2.0f, 9.0f);
        r16.verticalLineToRelative(11.0f);
        r16.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r16.horizontalLineToRelative(16.0f);
        r16.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r16.verticalLineTo(9.0f);
        r16.curveTo(22.0f, 7.9f, 21.1f, 7.0f, 20.0f, 7.0f);
        r16.close();
        r16.moveTo(11.0f, 7.0f);
        r16.verticalLineTo(4.0f);
        r16.horizontalLineToRelative(2.0f);
        r16.verticalLineToRelative(3.0f);
        r16.verticalLineToRelative(2.0f);
        r16.horizontalLineToRelative(-2.0f);
        r16.verticalLineTo(7.0f);
        r16.close();
        r16.moveTo(20.0f, 20.0f);
        r16.horizontalLineTo(4.0f);
        r16.verticalLineTo(9.0f);
        r16.horizontalLineToRelative(5.0f);
        r16.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r16.horizontalLineToRelative(2.0f);
        r16.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r16.horizontalLineToRelative(5.0f);
        r16.verticalLineTo(20.0f);
        r16.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r16.getNodes(), r8, "", r9, 1.0f, null, 1.0f, 1.0f, r14, r15, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r17 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r19 = StrokeCap.Companion.getButt-KaPHkGw();
        int r110 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r111 = new PathBuilder();
        r111.moveTo(9.0f, 13.5f);
        r111.moveToRelative(-1.5f, 0.0f);
        r111.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f);
        r111.arcToRelative(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r111.getNodes(), r17, "", r18, 1.0f, null, 1.0f, 1.0f, r19, r110, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r112 = StrokeCap.Companion.getButt-KaPHkGw();
        int r113 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r114 = new PathBuilder();
        r114.moveTo(11.08f, 16.18f);
        r114.curveTo(10.44f, 15.9f, 9.74f, 15.75f, 9.0f, 15.75f);
        r114.reflectiveCurveToRelative(-1.44f, 0.15f, -2.08f, 0.43f);
        r114.curveTo(6.36f, 16.42f, 6.0f, 16.96f, 6.0f, 17.57f);
        r114.verticalLineTo(18.0f);
        r114.horizontalLineToRelative(6.0f);
        r114.verticalLineToRelative(-0.43f);
        r114.curveTo(12.0f, 16.96f, 11.64f, 16.42f, 11.08f, 16.18f);
        r114.close();
        ImageVector r23 = ImageVector.Builder.addPath-oIyEayM$default(r1, r114.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r112, r113, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _badge = r23;
        Intrinsics.checkNotNull(r23);
        return r23;
    }
}
