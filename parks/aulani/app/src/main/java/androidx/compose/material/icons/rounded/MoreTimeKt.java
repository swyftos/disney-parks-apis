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

/* JADX INFO: compiled from: MoreTime.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_moreTime", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MoreTime", "Landroidx/compose/material/icons/Icons$Rounded;", "getMoreTime", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MoreTimeKt {
    private static ImageVector _moreTime;

    static {
    }

    public static final ImageVector getMoreTime(Icons.Rounded r19) {
        ImageVector r0 = _moreTime;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.MoreTime", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.75f, 8.0f);
        r12.curveTo(10.34f, 8.0f, 10.0f, 8.34f, 10.0f, 8.75f);
        r12.verticalLineToRelative(4.69f);
        r12.curveToRelative(0.0f, 0.35f, 0.18f, 0.67f, 0.47f, 0.85f);
        r12.lineToRelative(3.64f, 2.24f);
        r12.curveToRelative(0.33f, 0.2f, 0.76f, 0.11f, 0.97f, -0.21f);
        r12.curveToRelative(0.23f, -0.34f, 0.12f, -0.8f, -0.23f, -1.01f);
        r12.lineTo(11.5f, 13.3f);
        r12.verticalLineTo(8.75f);
        r12.curveTo(11.5f, 8.34f, 11.16f, 8.0f, 10.75f, 8.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(17.92f, 12.0f);
        r15.curveToRelative(0.05f, 0.33f, 0.08f, 0.66f, 0.08f, 1.0f);
        r15.curveToRelative(0.0f, 3.9f, -3.1f, 7.0f, -7.0f, 7.0f);
        r15.reflectiveCurveToRelative(-7.0f, -3.1f, -7.0f, -7.0f);
        r15.curveToRelative(0.0f, -3.9f, 3.1f, -7.0f, 7.0f, -7.0f);
        r15.curveToRelative(0.7f, 0.0f, 1.37f, 0.1f, 2.0f, 0.29f);
        r15.verticalLineTo(4.23f);
        r15.curveTo(12.36f, 4.08f, 11.69f, 4.0f, 11.0f, 4.0f);
        r15.curveToRelative(-5.0f, 0.0f, -9.0f, 4.0f, -9.0f, 9.0f);
        r15.reflectiveCurveToRelative(4.0f, 9.0f, 9.0f, 9.0f);
        r15.reflectiveCurveToRelative(9.0f, -4.0f, 9.0f, -9.0f);
        r15.curveToRelative(0.0f, -0.34f, -0.02f, -0.67f, -0.06f, -1.0f);
        r15.horizontalLineTo(17.92f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(22.0f, 5.0f);
        r18.horizontalLineToRelative(-2.0f);
        r18.verticalLineTo(3.0f);
        r18.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r18.reflectiveCurveToRelative(-1.0f, 0.45f, -1.0f, 1.0f);
        r18.verticalLineToRelative(2.0f);
        r18.horizontalLineToRelative(-2.0f);
        r18.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r18.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r18.horizontalLineToRelative(2.0f);
        r18.verticalLineToRelative(2.0f);
        r18.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r18.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        r18.verticalLineTo(7.0f);
        r18.horizontalLineToRelative(2.0f);
        r18.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r18.curveTo(23.0f, 5.45f, 22.55f, 5.0f, 22.0f, 5.0f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _moreTime = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
